package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.resources.language.LanguageManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid.net.client.event.ClientLanguageChangeEvent;

@Mixin(LanguageManager.class)
public class LanguageManagerMixin {
    @Shadow
    private String currentCode;

    @WrapMethod(method = "setSelected")
    public void setSelected(String string, Operation<Void> original) {
        var event = new ClientLanguageChangeEvent(this.currentCode, string);

        EventManager.fire(event);

        if (!event.isCancelled())
            original.call(event.getNewLanguge());
    }
}
