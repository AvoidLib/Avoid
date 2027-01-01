package pl.olafcio.avoid.net.click_action;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.id.Identification;

import java.util.function.Supplier;

/**
 * A namespace for managing custom click actions.
 */
public final class ClickActions {
    private ClickActions() {}

    /**
     * Registers a custom click action.
     */
    public static void register(Identification id, Supplier<ClickAction> supplier) {
        pl.olafcio.avoid_impl.net.click_action.ClickActions.register(id, supplier);
    }

    /**
     * Queries a custom Avoid click action by ID.
     */
    @Nullable
    public static ClickAction get(Identification id) {
        return pl.olafcio.avoid_impl.net.click_action.ClickActions.getRegistered(id);
    }

    /**
     * Queries a custom Avoid click action by ID first.<br/>
     * If that returns {@code null}, returns a native wrapper for the click action invokers of the given ID.
     */
    @NotNull
    public static ClickAction getProxy(Identification id) {
        return pl.olafcio.avoid_impl.net.click_action.ClickActions.get(id);
    }
}
