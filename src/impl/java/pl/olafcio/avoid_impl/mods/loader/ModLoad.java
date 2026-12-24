package pl.olafcio.avoid_impl.mods.loader;

import com.google.common.base.CaseFormat;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import pl.olafcio.avoid.api.Avoid;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;
import pl.olafcio.avoid.platform.RunningEnv;
import pl.olafcio.avoid.mods.AvoidMod;
import pl.olafcio.avoid.mods.AvoidModBase;
import pl.olafcio.avoid.mods.AvoidModMeta;
import pl.olafcio.avoid.util.ModEnvironment;
import pl.olafcio.avoid.mods.annotation_processor.*;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.mods.events_loader.ModBeforeLoadEvent;
import pl.olafcio.avoid.mods.events_loader.ModEnablingEvent;
import pl.olafcio.avoid.mods.events_loader.ModLoadedEvent;
import pl.olafcio.avoid.mods.events_loader.error.ModErrorEvent;
import pl.olafcio.avoid.mods.events_loader.error.ModFatalEvent;
import pl.olafcio.avoid.mods.events_loader.scanning.ModClassAnalyzingEvent;
import pl.olafcio.avoid.mods.events_loader.scanning.ModClassCollectingEvent;
import pl.olafcio.avoid_impl.mods.loader.mod.*;
import pl.olafcio.avoid_impl.mods.loader.mod_method.LXKeyHandler;
import pl.olafcio.avoid.net.block.Block;
import pl.olafcio.avoid.net.block.Blocks;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_loader.AvoidLoader;
import pl.olafcio.avoid_loader.AvoidModContainer;
import pl.olafcio.avoid_loader.interfaces.IMod;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLClassLoader;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.jar.JarFile;

@ApiStatus.Internal
public final class ModLoad
             implements LXItem, LXScreenOverwrite, LXScreenModifier, LXCommand, LXSelector, LXEntity, LXFluid, LXFog, LXEffect,
                        LXKeyHandler, LXCustomPayload, LXAdvancement, LXConfig
{
    @ApiStatus.Internal
    private static final Gson GSON
                   = new Gson();

    private final IMod mod;
    private final Set<String> loadedMods;
    private final AvoidModContainer container;

    public ModLoad(AvoidModContainer container, Set<String> loadedMods) {
        this.mod = container;
        this.loadedMods = loadedMods;
        this.container = container;
    }

    public void load() {
        container.classLoader().startup = false;

        var jar = mod.getModFile().getJar();

        try {
            var metadata = container.metadata();

            String id = metadata.id();
            String version = metadata.version();
            String versionSystem = metadata.versionSystem();

            String name = metadata.name();
            String author = metadata.author();
            String description = metadata.description();

            ModEnvironment env = metadata.env();

            List<String> libraries = metadata.libraries();

            if (env == ModEnvironment.CLIENT) {
                if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT) {
                    Avoid.LOGGER.warn("Skipping client-only mod: {} [{}]", name, id);
                    return;
                }
            } else if (env == ModEnvironment.SERVER) {
                if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.SERVER) {
                    Avoid.LOGGER.warn("Skipping server-only mod: {} [{}]", name, id);
                    return;
                }
            }

            final var mirror = "https://maven-central-eu.storage-download.googleapis.com/maven2/";
            final var http = HttpClient.newHttpClient();

            try {
                for (var lib : libraries) {
                    var parts = lib.split(":", 3);
                    var slash = parts[0].replace(".", "/")
                            + "/" + parts[1]
                            + "/" + parts[2].replace(":", "/")
                            + "/" + parts[1] + "-" + parts[2].replace(":", "/") + ".jar";

                    var libpath = Path.of("libraries/" + slash);

                    container.classLoader().addURL(libpath.toUri().toURL());

                    if (!Files.isRegularFile(libpath)) {
                        Files.createDirectories(libpath.getParent());

                        var url = mirror + slash;

                        Avoid.LOGGER.info("[Library Downloader] Using '{}' (mod = '{}')", lib, id);

                        http.send(HttpRequest.newBuilder()
                                .uri(URI.create(url))
                                .build(), HttpResponse.BodyHandlers.ofFile(libpath));
                    }
                }
            } catch (InterruptedException | IOException e) {
                throw new RuntimeException("AvoidLib failed to download maven dependencies (from mirror) for mod: '%s' (%s)".formatted(id, mod.toString()), e);
            } finally {
                http.close();
            }

            List<String> skipClasses = metadata.skipClasses();

            var classLoader = container.classLoader();

            var simpleJSON = new JsonObject();

            simpleJSON.addProperty("id", metadata.id());
            simpleJSON.addProperty("name", metadata.name());
            simpleJSON.addProperty("version", metadata.version());

            try {
                EventManager.fire(new ModBeforeLoadEvent(id, metadata, simpleJSON, jar));
            } catch (Exception e) {
                throw new RuntimeException("Failed to fire ModBeforeLoadEvent for mod: %s".formatted(mod.getModFile().getPath().toAbsolutePath()), e);
            }

            if (!mod.getModFile().isLowcode()) {
                String klassName = metadata.mainClass();
                Class<? extends AvoidMod> klass = null;

                if (klassName != null) {
                    if (skipClasses.contains(klassName))
                        Avoid.LOGGER.warn("Main class of mod cannot be skipped; loading anyways");

                    Class<?> klassUnc = classLoader.loadClass(klassName);

                    if (!AvoidMod.class.isAssignableFrom(klassUnc)) {
                        Avoid.LOGGER.error("Main class of mod must extend AvoidMod: {}", mod.getModFile().getPath().toAbsolutePath());
                        return;
                    }

                    //noinspection unchecked
                    klass = (Class<? extends AvoidMod>)
                            klassUnc;
                }

                var meta = new AvoidModMeta(id, version, versionSystem,
                                            name, author, description,
                                            env, libraries, klass);

                scanAllClasses(id, meta, jar == null
                        ? getClassesForFolder(mod.getModFile().getPath(), classLoader, skipClasses, meta)
                        : getClassesForJAR(jar, classLoader, skipClasses, meta));

                ///TIP: Access mod metadata by using {@link AvoidModLoader#getLoadedAddons()}
                AvoidModLoader.metadatas.put(id, meta);
                AvoidModLoader.files.put(meta, mod);

                AvoidMod instance;

                if (klass != null) {
                    var constructor = klass.getDeclaredConstructor();
                    constructor.setAccessible(true);

                    instance = constructor.newInstance();

                    var metaField = AvoidModBase.class.getDeclaredField("meta");
                    metaField.setAccessible(true);
                    metaField.set(instance, meta);

                    AvoidModLoader.instances.put(meta, instance);

                    try {
                        instance.onLoad();
                    } catch (Exception e) {
                        throw new RuntimeException("Failed to load Avoid mod: %s".formatted(mod.getModFile().getPath().toAbsolutePath()), e);
                    }
                } else {
                    instance = null;
                }

                Avoid.INSTANCE.Schedule(() -> {
                    EventManager.fire(new ModEnablingEvent(meta, mod));

                    if (instance != null) {
                        instance.onEnable();
                    }
                });

                try {
                    EventManager.fire(new ModLoadedEvent(meta));
                } catch (Exception e) {
                    throw new RuntimeException("Failed to fire ModLoadedEvent for mod: %s".formatted(mod.getModFile().getPath().toAbsolutePath()), e);
                }
            }
//        } catch (FileNotFoundException e) {
//            Avoid.LOGGER.warn("Failed to resolve mod .jar file symbolic link target: {}", mod.getModFile().getPath().toAbsolutePath());
//            EventManager.fire(new ModErrorEvent(mod, e));
//        } catch (IOException e) {
//            Avoid.LOGGER.error("Failed to read mod .jar file [IOException]: {}", mod.getModFile().getPath().toAbsolutePath(), e);
//            EventManager.fire(new ModErrorEvent(mod, e));
        } catch (NullPointerException e) {
            Avoid.LOGGER.error("Failed to read mod .jar avoid-manifest [NullPE]: {}", mod.getModFile().getPath().toAbsolutePath(), e);
            EventManager.fire(new ModErrorEvent(mod, e));
        } catch (ClassNotFoundException | NoSuchMethodException | InvocationTargetException |
                 InstantiationException | IllegalAccessException e) {
            Avoid.LOGGER.error("Failed to enable Avoid mod: {}", mod.getModFile().getPath().toAbsolutePath(), e);
            EventManager.fire(new ModErrorEvent(mod, e));
        } catch (NoSuchFieldException e) {
            try {
                EventManager.fire(new ModFatalEvent(mod, e));
            } catch (Exception ex) {
                Avoid.LOGGER.warn("Failed to fire ModFatalEvent for '%s': ".formatted(mod.getModFile().getPath().toAbsolutePath()), ex);
            }

            throw new RuntimeException("Failed to set Avoid mod metadata: %s".formatted(mod.getModFile().getPath().toAbsolutePath()), e);
        }
    }

    public class ClassStatus {
        public Class<?> klass;
        public boolean autoID = false;
        public boolean autoFilename = false;
        public boolean autoChar = false;
        public boolean errored = true;

        public ClassStatus(Class<?> klass) {
            this.klass = klass;
        }
    }

    private void scanAllClasses(String id, AvoidModMeta meta, TreeMap<String, ClassStatus> classes)
            throws InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException
    {
        EventManager.fire(new ModClassAnalyzingEvent(meta));

        for (var entry : classes.entrySet()) {
            var klass = entry.getValue().klass;
            var className = klass.getName();

            var status = entry.getValue();

            if (registerAutoFluid(id, klass, className, status)) continue;
            if (registerAutoConfig(id, klass, className, status)) continue;

            status.errored = false;
        }

        for (var entry : classes.entrySet()) {
            var status = entry.getValue();
            if (status.errored)
                continue;

            var klass = entry.getValue().klass;
            var className = klass.getName();

            if (registerScreenOverwrite(klass, className)) continue;
            if (registerScreenModifier(klass, className)) continue;
            if (registerAutoCommand(klass)) continue;

            if (registerAutoBlock(id, klass, className, status)) continue;
            if (registerAutoItem(id, klass, className, status)) continue;
            if (registerAutoEntity(id, klass, className, status)) continue;
            if (registerAutoCustomPayload(id, klass, className, status)) continue;
            if (registerAutoEffect(id, klass, className, status)) continue;
            if (registerAutoFog(id, klass, className)) continue;

            status.errored = false;
        }

        for (var entry : classes.entrySet()) {
            var klass = entry.getValue().klass;
            var className = klass.getName();

            var status = entry.getValue();

            if (status.errored)
                continue;

            if (!status.autoFilename && klass.isAnnotationPresent(AutoFilename.class))
                Avoid.LOGGER.warn("@AutoFilename not applicable ({})", className);

            if (registerAutoAdvancement(id, klass, className, status))
                continue;

            if (!status.autoID && klass.isAnnotationPresent(AutoID.class))
                Avoid.LOGGER.warn("@AutoID not applicable ({})", className);

            if (registerAutoSelector(id, klass, className, status))
                continue;

            if (!status.autoChar && klass.isAnnotationPresent(AutoChar.class))
                Avoid.LOGGER.warn("@AutoChar not applicable ({})", className);

            Method[] methods;

            try {
                methods = klass.getDeclaredMethods();
            } catch (Throwable e) {
                LOGGER.warn("Failed to collect methods from {}", klass.getName());
                return;
            }

            EventManager.collect(klass, methods);

            if (AvoidWrappedLoader.getRunningEnvironment() == RunningEnv.CLIENT) {
                for (var m : methods) {
                    if (m.isAnnotationPresent(KeyHandler.class)) {
                        registerKeyHandler(klass, m);
                    }
                }
            }
        }
    }

    @NotNull
    private TreeMap<String, ClassStatus> getClassesForJAR(JarFile jar, URLClassLoader classLoader, List<String> skipClasses, AvoidModMeta meta) {
        var classes = new TreeMap<String, ClassStatus>();
        var entries = jar.entries();

        EventManager.fire(new ModClassCollectingEvent(meta));

        do {
            var el = entries.nextElement();
            var fn = el.getRealName();

            if (!el.isDirectory() && fn.endsWith(".class") && container.packages.stream().noneMatch(fn::startsWith)) {
                var className = fn.substring(0, fn.length() - 6)
                                  .replace("/", ".");

                if (skipClasses.contains(className)) {
                    Avoid.LOGGER.debug("Skipping class: {}", className);
                    continue;
                }

                Class<?> klass;

                try {
                    klass = classLoader.loadClass(className);
                } catch (Throwable e) {
                    Avoid.LOGGER.error("Failed to load class {} ({})", className, mod.getModFile().getPath().getFileName().toString());
                    continue;
                }

                var status = new ClassStatus(klass);

                classes.put(klass.getName(), status);
            }
        } while (entries.hasMoreElements());

        return classes;
    }

    @NotNull
    private TreeMap<String, ClassStatus> getClassesForFolder(Path folder, URLClassLoader classLoader, List<String> skipClasses, AvoidModMeta meta) {
        var classes = new TreeMap<String, ClassStatus>();

        EventManager.fire(new ModClassCollectingEvent(meta));

        try {
            Files.walk(folder).forEach(file -> {
                var fn = folder.relativize(file).toString();

                if (!Files.isDirectory(file) && fn.endsWith(".class") && container.packages.stream().noneMatch(fn::startsWith)) {
                    var className = fn.substring(0, fn.length() - 6)
                                      .replace("\\", ".")
                                      .replace("/", ".");

                    if (skipClasses.contains(className)) {
                        Avoid.LOGGER.debug("Skipping class: {}", className);
                        return;
                    }

                    Class<?> klass;

                    try {
                        klass = classLoader.loadClass(className);
                    } catch (Throwable e) {
                        Avoid.LOGGER.error("Failed to load class {} ({})", className, mod.getModFile().getPath().getFileName().toString());
                        return;
                    }

                    var status = new ClassStatus(klass);

                    classes.put(klass.getName(), status);
                }
            });
        } catch (IOException e) {
            throw new RuntimeException("Failed to iterate through classes of a directory mod", e);
        }

        return classes;
    }

    private static final Logger LOGGER
                       = LogUtils.getLogger();

    private boolean registerAutoBlock(String id, Class<?> klass, String className, ModLoad.ClassStatus status)
            throws NoSuchMethodException
    {
        if (klass.isAnnotationPresent(AutoBlock.class)) {
            if (!Block.class.isAssignableFrom(klass)) {
                Avoid.LOGGER.error("@AutoBlock requires the annotated type to extend Block (avoid.net.block)");
                return true;
            }

            if (!klass.isAnnotationPresent(AutoID.class)) {
                Avoid.LOGGER.error("@AutoBlock requires the annotated type to be also annotated with @AutoID");
                return true;
            }

            status.autoID = true;

            var simpleName = klass.getSimpleName();

            suffixRemover:
            {
                if (!simpleName.endsWith("Block")) {
                    Avoid.LOGGER.warn("All block classes should end with 'Block', found non-matching: {} ({})", simpleName, className);
                    break suffixRemover;
                }

                simpleName = simpleName.substring(0, simpleName.length() - 5);
            }

            var constructor = klass.getDeclaredConstructor();
            var idstr = id + ":" + CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, simpleName);

            Avoid.LOGGER.debug("Registering block '{}'", idstr);

            var interceptor = new AvoidPackageOnly<net.minecraft.world.level.block.Block>();

            Blocks.register(Identification.of(idstr), () -> {
                try {
                    return (Block) constructor.newInstance();
                } catch (InstantiationException | IllegalAccessException e) {
                    throw new RuntimeException("Failed to construct block (%s)".formatted(idstr), e);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e);
                }
            }, interceptor);

            if (klass.isAnnotationPresent(AutoBlockItem.class)) {
                Avoid.LOGGER.debug("Registering block item '{}'", idstr);
                Items.registerBlock(interceptor.value);
            }
        }

        return false;
    }

    @Override
    public Path mod() {
        return mod.getModFile().getPath();
    }
}
