package pl.olafcio.avoid_impl.net.debug_f3;

import net.minecraft.resources.Identifier;
import pl.olafcio.avoid.net.chat.component.BaseComponent;

import java.util.Collection;

public interface IRichDebugScreen {
    void avoid$addToGroup(Identifier identifier, Collection<BaseComponent<?>> components);
}
