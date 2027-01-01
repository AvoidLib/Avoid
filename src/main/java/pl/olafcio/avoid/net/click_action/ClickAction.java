package pl.olafcio.avoid.net.click_action;

import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.nbt.NbtElement;

/**
 * Extend this if you're using the {@link pl.olafcio.avoid_impl.net.click_action.ClickActions ClickActions} API.
 */
public abstract class ClickAction {
    public void acceptClient(
            @Nullable NbtElement payload
    ) {}

    public void acceptServer(
            @Nullable NbtElement payload
    ) {}
}
