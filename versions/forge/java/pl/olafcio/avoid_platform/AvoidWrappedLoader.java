package pl.olafcio.avoid_platform;

import cpw.mods.modlauncher.ArgumentHandler;
import cpw.mods.modlauncher.Launcher;
import joptsimple.OptionParser;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLLoader;
import net.minecraftforge.fml.loading.moddiscovery.ModFile;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;
import net.minecraftforge.fml.loading.targets.CommonLaunchHandler;
import net.minecraftforge.forgespi.language.IModInfo;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.platform.RunningEnv;
import pl.olafcio.avoid.util.ModEnvironment;
import pl.olafcio.avoid.platform.mod.PlatformContact;
import pl.olafcio.avoid.platform.mod.PlatformContributor;
import pl.olafcio.avoid.platform.mod.PlatformDependency;
import pl.olafcio.avoid.platform.mod.PlatformMod;
import pl.olafcio.reflectstorm.ReflectStorm;

import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

@ApiStatus.Experimental
public final class AvoidWrappedLoader {
    @ApiStatus.Internal
    private AvoidWrappedLoader() {}

    public static boolean isFabric() { return false; }
    public static boolean isForge() { return true; }
    public static boolean isNeoForge() { return false; }
    public static boolean isSponge() { return false; }
    public static boolean isPaper() { return false; }

    public static Path getGameDir() {
        return FMLLoader.getGamePath();
    }

    public static boolean isModPresent(String id) {
        return FMLLoader.getLoadingModList().getModFileById(id) != null;
    }

    public static List<PlatformMod> getMods() {
        return FMLLoader.getLoadingModList().getModFiles().stream().flatMap(mod -> mod.getMods().stream().map(meta -> {
            var dependencies = new ArrayList<PlatformDependency>();

            for (var dependency : meta.getDependencies())
                dependencies.add(new PlatformDependency(
                        dependency.getModId(),
                        dependency.isMandatory() ? PlatformDependency.Hard.REQUIRES : PlatformDependency.Hard.RECOMMENDS,
                        dependency.getOrdering() == IModInfo.Ordering.BEFORE ? PlatformDependency.LoadOrder.BEFORE_MOD :
                        dependency.getOrdering() == IModInfo.Ordering.AFTER  ? PlatformDependency.LoadOrder.AFTER_MOD  :
                                                                               PlatformDependency.LoadOrder.UNDEFINED
                ));

            return new PlatformMod(
                    meta.getModId(),
                    meta.getDisplayName(),
                    meta.getDescription(),
                    meta.getConfig().<String>getConfigElement("authors")
                                    .map(authors -> Arrays.stream(authors.replace("&", ",")
                                                                               .replace(";", ",")
                                                                               .replaceAll("( -)|--", ",")
                                                                               .replaceAll("[, ]a*n+'*d*[: ]", ",")
                                                                               .split(","))  //TODO what am i chatgpt? it's impossible to do this right
                                                                .map(str -> new PlatformContributor(str, new PlatformContact(Map.of())))
                                                                .toArray(PlatformContributor[]::new))
                                    .orElseGet(() -> new PlatformContributor[0]),
                    null,
                    new PlatformContact(new HashMap<>() {{
                        if (mod.getIssueURL() != null)
                            put("issues", mod.getIssueURL().toString());

                        if (meta.getModURL().isPresent())
                            put("download", meta.getModURL().orElseThrow().toString());

                        if (meta.getModProperties().containsKey("displayURL"))
                            put("homepage", (String) meta.getModProperties().get("displayURL"));
                    }}),
                    mod.getLicense() == null ? Set.of() : Set.of(mod.getLicense()),
                    meta.getVersion().getQualifier(),
                    ModEnvironment.ALL,
                    dependencies,
                    PlatformMod.Type.FORGE
            );
        })).collect(Collectors.toList());
    }

    public static Set<Path> getModsPaths() {
        return FMLLoader.getLoadingModList().getModFiles()
                                            .stream().map(ModFileInfo::getFile)
                                                     .map(ModFile::getFilePath)
                                            .collect(Collectors.toSet());
    }

    private static final ReflectStorm.Field Launcher_argumentHandler
                       = ReflectStorm.builder()
                                     .klass(Launcher.class)
                                     .field("argumentHandler", ArgumentHandler.class);

    private static final ReflectStorm.Field ArgumentHandler_args
                       = ReflectStorm.builder()
                                     .klass(ArgumentHandler.class)
                                     .field("args", String[].class);

    public static RunningEnv getRunningEnvironment() {
        if (FMLLoader.getDist() == null) {
            // This is very early, get the launch target manually
            var parser = new OptionParser();
            parser.allowsUnrecognizedOptions();

            var launchTarget = parser.accepts("launchTarget", "LauncherService target to launch").withRequiredArg();
            var optionSet = parser.parse(ArgumentHandler_args.get(Launcher_argumentHandler.get(Launcher.INSTANCE)));

            var launchHandlerRaw = optionSet.valueOf(launchTarget);
            var launchHandler = (CommonLaunchHandler) Launcher.INSTANCE.environment().findLaunchHandler(launchHandlerRaw).orElseThrow();

            return launchHandler.getDist().isClient() ? RunningEnv.CLIENT : RunningEnv.SERVER;
        } else {
            return FMLEnvironment.dist.isClient()
                        ? RunningEnv.CLIENT
                        : RunningEnv.SERVER;
        }
    }

    /**
     * Returns the running Minecraft version.
     */    public static String getMinecraftVersion() {
        return EarlyMinecraft.getVersion();
    }
}
