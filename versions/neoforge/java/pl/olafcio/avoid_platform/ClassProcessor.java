package pl.olafcio.avoid_service;

import com.google.gson.Gson;
import net.neoforged.fml.loading.FMLLoader;
import net.neoforged.neoforgespi.transformation.ProcessorName;
import org.objectweb.asm.tree.ClassNode;
import pl.olafcio.avoid_platform.*;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipFile;

public class ClassProcessor implements net.neoforged.neoforgespi.transformation.ClassProcessor {
    static {
        new Magician().onPreLaunch();
    }

    @Override
    public net.neoforged.neoforgespi.transformation.ClassProcessor.ComputeFlags processClass(net.neoforged.neoforgespi.transformation.ClassProcessor.TransformationContext context) {
        var val = false;

        for (var transformer : PMLImpl.transformers) {
            var name = context.node().name.replace("/", ".");
            if (transformer.shouldTransform(name)) {
                transformer.transform(name, context.node());
                val = true;
            }
        }

        return val ? ComputeFlags.SIMPLE_REWRITE : ComputeFlags.NO_REWRITE;
    }

    @Override
    public boolean handlesClass(net.neoforged.neoforgespi.transformation.ClassProcessor.SelectionContext selection) {
        return true;
    }

    @Override
    public ProcessorName name() {
        return new ProcessorName("avoidlib", "sub-tweaker");
    }
}