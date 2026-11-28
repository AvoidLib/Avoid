package pl.olafcio.avoid_loader.versioning;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public class VersionMatcher {
    private final VersionParser versionparser;
    private final VersionSelector versionselector;

    public VersionMatcher() {
        this.versionparser = new VersionParser();
        this.versionselector = new VersionSelector(versionparser);
    }

    public VersionMatcher(VersionParser versionparser) {
        this.versionparser = versionparser;
        this.versionselector = new VersionSelector(versionparser);
    }

    public VersionMatcher(VersionParser versionparser, VersionSelector versionselector) {
        this.versionparser = versionparser;
        this.versionselector = versionselector;
    }

    public VersionMatcher(VersionSelector versionselector) {
        this.versionparser = new VersionParser();
        this.versionselector = versionselector;
    }

    /**
     * Returns whether the given Fabric version notation matches the given version.
     * @param notation The Fabric version notation to test on. <br/>&emsp;&emsp;&emsp;&emsp;&emsp;&nbsp;&nbsp;&nbsp;
     *                 Examples:
     *                 <ul style="margin-left: 75px">
     *                      <li>{@code 26.1, 26.1.1, 26.1.2}</li>
     *                      <li>{@code >=26.1 <=26.1.2}</li>
     *                      <li>{@code >1.21.11 <26.2}</li>
     *                      <li>{@code ~26.1}</li>
     *                      <li>{@code 26.1, >=26.1.1 <=26.1.2}</li>
     *                      <li>{@code *}</li>
     *                 </ul>
     * @param version The version to test with.
     */
    public boolean matches(String notation, String version) {
        if (notation.equals("*"))
            return true;

        var have = versionparser.parseVersion(version);
        var either = notation.split(", ");

        mainloop:
        for (var both : either) {
            var tries = both.split(" ");

            for (var not : tries) {
                Operation op;

                if (not.startsWith(">=")) {
                    not = not.substring(2);
                    op = Operation.LARGEQ;
                } else if (not.startsWith("<=")) {
                    not = not.substring(2);
                    op = Operation.SMALLEQ;
                } else if (not.startsWith(">")) {
                    not = not.substring(1);
                    op = Operation.LARGER;
                } else if (not.startsWith("<")) {
                    not = not.substring(1);
                    op = Operation.SMALLER;
                } else if (not.startsWith("~")) {
                    not = not.substring(1);
                    op = Operation.SIMILAR;
                } else if (not.equals("*")) {
                    throw new UnsupportedOperationException("'*' cannot be included as an option");
                } else {
                    op = Operation.EQUAL;
                }

                if (op == Operation.EQUAL) {
                    if (version.equals(not)) {
                        return true;
                    }
                }

                var wish = versionparser.parseVersion(not);
                var match = versionselector.compareVersion(have, wish);

                if (!singleMatch(version, not, op, match, have))
                    continue mainloop;
            }

            return true;
        }

        return false;
    }

    private static boolean singleMatch(String version, String not, Operation op, VersionSelector.VersionComparement match, LongArrayList have) {
        if (op == Operation.SMALLER) {
            if (match.versionSide() == VersionSelector.VersionSide.B) {
                return true;
            }
        } else if (op == Operation.LARGER) {
            if (match.versionSide() == VersionSelector.VersionSide.A) {
                return true;
            }
        } else if (op == Operation.SMALLEQ) {
            if (version.equals(not) || match.versionSide() == VersionSelector.VersionSide.B) {
                return true;
            }
        } else if (op == Operation.LARGEQ) {
            if (version.equals(not) || match.versionSide() == VersionSelector.VersionSide.A) {
                return true;
            }
        } else if (op == Operation.SIMILAR) {
            if (match.wonOver() >= have.size()) {
                return true;
            }
        }

        return false;
    }

    protected enum Operation {
        /** {@code 1.20.1} on {@code 1.20.1} */ EQUAL,
        /** {@code <1.20.2} on {@code 1.20.1} */ SMALLER,
        /** {@code >1.20} on {@code 1.20.1} */ LARGER,
        /** {@code <=1.20.1} on {@code 1.20.1} */ SMALLEQ,
        /** {@code >=1.20.1} on {@code 1.20.1} */ LARGEQ,
        /** {@code ~1.20.1} on {@code 1.20.1} */ SIMILAR
    }
}
