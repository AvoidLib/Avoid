package pl.olafcio.avoid_loader.versioning;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public class VersionSelector {
    private final VersionParser versionparser;

    public VersionSelector() {
        this.versionparser = new VersionParser();
    }

    public VersionSelector(VersionParser versionparser) {
        this.versionparser = versionparser;
    }

    public enum VersionSide {
        A, B
    }

    public final VersionSide pickVersion(String a, String b) {
        var parsedA = versionparser.parseVersion(a);
        var parsedB = versionparser.parseVersion(b);

        return pickVersion(parsedA, parsedB);
    }

    protected VersionSide pickVersion(long[] parsedA, long[] parsedB) {
        int i = 0;

        for (var el : parsedA) {
            if (parsedB.length < i+1 || parsedB[i] < el)
                return VersionSide.A;

            i++;
        }

        return VersionSide.B;
    }

    public record VersionComparement(VersionSide versionSide, int wonOver) {}

    public final VersionComparement compareVersion(String a, String b) {
        var parsedA = versionparser.parseVersion(a);
        var parsedB = versionparser.parseVersion(b);

        return compareVersion(parsedA, parsedB);
    }

    protected VersionComparement compareVersion(long[] parsedA, long[] parsedB) {
        int i = 0;

        for (var el : parsedA) {
            if (parsedB.length < i+1 || parsedB[i] < el)
                return new VersionComparement(VersionSide.A, i);
            else if (parsedB[i] > el)
                return new VersionComparement(VersionSide.B, i);

            i++;
        }

        return new VersionComparement(VersionSide.B, i);
    }
}
