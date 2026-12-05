package pl.olafcio.avoid_loader.refactor;

import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import pl.olafcio.avoid_loader.ClassPatcher;

import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.util.HashMap;

@ApiStatus.Internal
public enum Refactor {
    ;

    private static final HashMap<String, URL> patchedMap
                   = new HashMap<>();

    @NotNull
    public static URL shadowify(URL url) {
        var urlstr = url.toString();

        if (patchedMap.containsKey(urlstr)) {
            return patchedMap.get(urlstr);
        } else {
            try {
                if (Path.of(url.toURI()).startsWith(ClassPatcher.getDirectory().toAbsolutePath())) {
                    return url;
                }
            } catch (URISyntaxException ignored) {
                // I hope it's not already patched, I guess
            }

            var output = shadowify0(url);

            patchedMap.put(urlstr, output);

            return output;
        }
    }

    @NotNull
    private static URL shadowify0(URL url) {
        try (var patcher = ClassPatcher.create(url)) {
            patcher.patch(is -> {
                var reader = new ClassReader(is) {
                    @Override
                    public String readUTF8(int offset, char[] charBuffer) {
                        var val = super.readUTF8(offset, charBuffer);
                        if (val == null)
                            return null;

                        return RefactorArtifacts.convertBytecode(val);
                    }
                };

                var writer = new ClassWriter(0);

                reader.accept(writer, 0);

                return writer.toByteArray();
            });

            return patcher.getPath().toUri().toURL();
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException("Failed to modify bytecode of Avoid mod '%s' for Shadow library fixes".formatted(url.toString()), e);
        }
    }
}
