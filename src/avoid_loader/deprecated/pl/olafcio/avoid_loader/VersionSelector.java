package pl.olafcio.avoid_loader;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import pl.olafcio.avoid_loader.versioning.VersionParser;

/**
 * @deprecated Use {@link pl.olafcio.avoid_loader.versioning.VersionSelector versioning.VersionSelector} instead.
 */
@Deprecated(since = "v2.2", forRemoval = true)
public class VersionSelector {
    private final VersionParser versionParser
            = new VersionParser();

    protected IntArrayList parseVersion(String text) {
        // Lovely stuff
        return new IntArrayList(
                new LongArrayList(versionParser.parseVersion(text))

                        .stream()
                        .mapToInt(Long::intValue)
                        .toArray()
        );
    }

    public enum VersionSide {
        A, B
    }

    public VersionSide pickVersion(String a, String b) {
        var parsedA = parseVersion(a);
        var parsedB = parseVersion(b);

        int i = 0;

        for (var el : parsedB) {
            if (parsedA.size() < i+1 || parsedA.getInt(i) < el)
                return VersionSide.B;

            i++;
        }

        return VersionSide.A;
    }
}
