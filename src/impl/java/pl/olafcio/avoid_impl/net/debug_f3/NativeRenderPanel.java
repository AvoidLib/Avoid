package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.resources.Identifier;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.debug_f3.event.DebugHUDPanelFilterEvent;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.util.List;

public final class NativeRenderPanel extends DebugHUDPanelFilterEvent.RenderPanel {
    public final Identifier id;

    public NativeRenderPanel(Identifier id, List<BaseComponent<?>> lines) {
        super(IdentificationNative.convertFrom(id), lines);
        this.id = id;
    }
}
