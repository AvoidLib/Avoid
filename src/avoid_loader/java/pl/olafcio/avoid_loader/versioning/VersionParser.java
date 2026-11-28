package pl.olafcio.avoid_loader.versioning;

import it.unimi.dsi.fastutil.longs.LongArrayList;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public class VersionParser {
    public LongArrayList parseVersion(String text) {
        var parts = new LongArrayList();
        var value = new StringBuilder();

        text.codePoints().forEachOrdered(cp -> {
            var ch = Character.toChars(cp)[0];
            if ((ch >= '0' && ch <= '9') || (ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                value.appendCodePoint(cp);
            } else {
                if (!value.isEmpty()) {
                    parts.add(Long.parseLong(value.toString(), 36));
                    value.setLength(0);
                }
            }
        });

        if (!value.isEmpty())
            parts.add(Integer.parseInt(value.toString(), 36));

        return parts;
    }
}
