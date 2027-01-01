package pl.olafcio.avoid_impl.net.click_action;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.click_action.ClickAction;
import pl.olafcio.avoid.net.nbt.NbtElement;
import pl.olafcio.avoid.net.nbt.NbtNative;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;
import pl.olafcio.avoid.platform.RunningEnv;
import pl.olafcio.avoid_impl.AvoidInternal;
import pl.olafcio.avoid_impl.mixininterface.IClickHandler;
import pl.olafcio.backported.BackportedClickEvents;

import java.util.Optional;

class NativeClickAction extends ClickAction {
    private final Identifier idnt;

    public NativeClickAction(Identifier idnt) {
        this.idnt = idnt;
    }

    @Override
    public void acceptClient(@Nullable NbtElement payload) {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            throw new UnsupportedOperationException("Not running a client; cannot use native ClickAction#acceptClient");

        new Screen(Component.empty()) {}.handleComponentClicked(Style.EMPTY.withClickEvent(new BackportedClickEvents.Custom(idnt, payload != null
                                                                                                ? Optional.of(NbtNative.convert(payload))
                                                                                                : Optional.empty())));
    }

    @Override
    public void acceptServer(@Nullable NbtElement payload) {
        var server = AvoidInternal.getServer();
        if (server == null)
            throw new UnsupportedOperationException("Not running a server; cannot use native ClickAction#acceptServer");

        ((IClickHandler) server).avoid$customClickActionPerformed(idnt, payload != null
                                                                            ? Optional.of(NbtNative.convert(payload))
                                                                            : Optional.empty());
    }
}
