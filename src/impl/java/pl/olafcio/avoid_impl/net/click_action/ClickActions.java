package pl.olafcio.avoid_impl.net.click_action;

import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pl.olafcio.avoid.net.click_action.ClickAction;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.HashMap;
import java.util.function.Supplier;

public class ClickActions {
    public static final HashMap<Identifier, ClickAction> MAP
                  = new HashMap<>();

    private static final Logger LOGGER
                       = LoggerFactory.getLogger("ClickActions");

    public static void register(Identification id, Supplier<ClickAction> supplier) {
        var idnt = IdentificationNative.convert(id);
        if (MAP.containsKey(idnt))
            LOGGER.warn("Click Action already registered, overriding: '{}'", id);

        MAP.put(idnt, supplier.get());
    }

    public static @Nullable ClickAction getRegistered(Identification id) {
        return MAP.get(IdentificationNative.convert(id));
    }

    public static @NotNull ClickAction get(Identification id) {
        var idnt = IdentificationNative.convert(id);
        var val = MAP.get(idnt);

        if (val == null) {
            return new NativeClickAction(idnt);
        }

        return val;
    }
}
