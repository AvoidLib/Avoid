package re.avoidmc.mcannotations;

import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import pl.olafcio.avoid.annotations.dist.MCEnvironment;
import pl.olafcio.avoid.annotations.dist.MinecraftVersions;
import pl.olafcio.avoid.mods.AvoidMod;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;
import pl.olafcio.avoid_loader.PreModLoader;
import pl.olafcio.avoid_loader.subloaders.ITransformer;

import java.util.List;

public class MCAnnotationsAddon extends AvoidMod {
    @Override
    public void onEnable() {
        getLogger().info("Enabling AvoidMCAnnotations [builtin]");

        try {
            PreModLoader.addTransformer(new ITransformer() {

                private static final String MCEnvironment = MCEnvironment.class.getName().replace(".", "/");
                private static final String sideOn = AvoidWrappedLoader.getRunningEnvironment().name().toLowerCase();

                private static final String MinecraftVersions = MinecraftVersions.class.getName().replace(".", "/");
                private static final String mcver = AvoidWrappedLoader.getMinecraftVersion();

                @Override
                public boolean shouldTransform(String className) {
                    return true;
                }

                @Override
                public boolean transform(String className, ClassNode node) {
                    if (isMismatchEnv(node.invisibleAnnotations)) {
                        throw new UnsupportedOperationException("Tried to load class '%s' at %s-side".formatted(className, sideOn));
                    } else if (isMismatchVer(node.invisibleAnnotations)) {
                        throw new UnsupportedOperationException("Tried to load class '%s' on MC %s".formatted(className, mcver));
                    }

                    var b = new boolean[]{ false };

                    node.methods = node.methods.stream()
                                               .filter(m -> {
                                                   if (isMismatch(m.invisibleAnnotations)) {
                                                       b[0] = true;
                                                       return false;
                                                   } else {
                                                       return true;
                                                   }
                                               })
                                               .toList();

                    node.fields = node.fields.stream()
                                             .filter(m -> {
                                                 if (isMismatch(m.invisibleAnnotations)) {
                                                     b[0] = true;
                                                     return false;
                                                 } else {
                                                     return true;
                                                 }
                                             })
                                             .toList();

                    return b[0];
                }

                private boolean isMismatch(List<AnnotationNode> invisibleAnnotations) {
                    return isMismatchEnv(invisibleAnnotations) ||
                           isMismatchVer(invisibleAnnotations);
                }

                private boolean isMismatchEnv(List<AnnotationNode> invisibleAnnotations) {
                    return invisibleAnnotations != null &&
                           invisibleAnnotations.stream().anyMatch(ann -> ann.desc.equals(MCEnvironment) &&
                                                                                       !ann.values.get(1).equals(sideOn));
                }

                private boolean isMismatchVer(List<AnnotationNode> invisibleAnnotations) {
                    return invisibleAnnotations != null &&
                           invisibleAnnotations.stream().anyMatch(ann -> ann.desc.equals(MinecraftVersions) &&
                                                                                       !ann.values.get(1).equals(sideOn));
                }

            });
        } catch (Exception e) {
            getLogger().warn("@MCEnvironment unsupported");
            getLogger().warn("@MinecraftVersion unsupported");
        }
    }
}
