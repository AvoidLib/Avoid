package pl.olafcio.avoid_service;

import net.minecraftforge.fml.loading.FMLLoader;
import cpw.mods.modlauncher.api.*;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.ClassNode;
import pl.olafcio.avoid_loader.PreModLoader;
import pl.olafcio.avoid_loader.subloaders.SpecificTransformer;
import pl.olafcio.avoid_loader.subloaders.annotations.*;
import pl.olafcio.avoid_platform.*;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipFile;

public class ClassProcessor implements ITransformer<ClassNode> {
    @Override
    @NotNull
    public ClassNode transform(ClassNode classNode, ITransformerVotingContext simpleTransformationContext) {
        for (var transformer : PMLImpl.transformers) {
            var name = classNode.name.replace("/", ".");
            if (transformer.shouldTransform(name))
                transformer.transform(name, classNode);
        }

        return classNode;
    }

    @Override
    @NotNull
    public TransformerVoteResult castVote(ITransformerVotingContext iTransformerVotingContext) {
        return TransformerVoteResult.YES;
    }

    @Override
    public Set<Target> targets() {
        PMLImpl.late = true;

        var targets = new HashSet<Target>();

        var lookThroughMC = false;
        var lookThroughMods = false;

        for (var transformer : PMLImpl.latetransformers) {
            if (transformer.getClass().getAnnotation(TransformsMinecraft.class) != null) {
                lookThroughMC = true;

                if (transformer.getClass().getAnnotation(TransformsMods.class) != null || transformer.getClass().getAnnotation(TransformsAllMods.class) != null) {
                    lookThroughMods = true;
                    break;
                }
            } else if (transformer.getClass().getAnnotation(TransformsMods.class) != null || transformer.getClass().getAnnotation(TransformsAllMods.class) != null) {
                lookThroughMods = true;
            } else if (transformer instanceof SpecificTransformer spec) {
                for (var kln : spec.classesToTransform())
                    targets.add(Target.targetClass(kln));
            } else {
                lookThroughMC = true;
                lookThroughMods = true;

                break;
            }
        }

        if (lookThroughMC) {
            var minecraft_jar = FMLLoader.getLoadingModList().getModFileById("minecraft").getFile().getFilePath().toFile();

            try (var zip = new ZipFile(minecraft_jar)) {
                var entries = zip.entries();

                while (entries.hasMoreElements()) {
                    var entry = entries.nextElement();

                    if (entry.getName().endsWith(".class")) {
                        targets.add(Target.targetClass(entry.getName().substring(0, entry.getName().length() - 6).replace("/", ".")));
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException("Failed to iterate Minecraft classes for ClassProcessor", e);
            }
        }

        if (lookThroughMods) {
            var modfiles = PreModLoader.getInstance().getModFiles();
            for (var mf : modfiles) {
                try {
                    mf.collectResources(file -> {
                        if (file.endsWith(".class"))
                            targets.add(Target.targetClass(file.substring(0, file.length() - 6).replace("/", ".")));
                    });
                } catch (IOException e) {
                    throw new RuntimeException("Failed to iterate through classes of mod '%s' for ClassProcessor".formatted(mf.getPath()), e);
                } catch (UnsupportedOperationException ignored) {
                }
            }
        }

        return targets;
    }
}
