package pl.olafcio.avoid_impl.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.net.screen.ScreenMarker;
import pl.olafcio.avoid.net.screen.eventvalue.ScreenValue;
import pl.olafcio.avoid_impl.mixininterface.IMinecraft;
import pl.olafcio.avoid_impl.mixininterface.IScreen;
import pl.olafcio.avoid.mods.event.EventManager;
import pl.olafcio.avoid_impl.net.fog.delta.TickTrackerNative;
import pl.olafcio.avoid.net.gui.event.RenderHudEvent;
import pl.olafcio.avoid.net.screen.event.ScreenOpenEvent;
import pl.olafcio.avoid_impl.net.screen.AvoidScreen;
import pl.olafcio.avoid_impl.net.screen.DrawerNative;
import pl.olafcio.avoid_impl.net.screen.NativeScreen;
import pl.olafcio.avoid_impl.net.screen.NativeScreenNative;

import java.util.HashMap;
import java.util.function.Supplier;

@Mixin(Gui.class)
public class GuiMixin implements IMinecraft {
    @SuppressWarnings("MixinExtrasOperationParameters")
    @WrapMethod(method = "setScreen")
    public void setScreen(Screen screen, Operation<Void> original) {
        if (screen != null) {
            if (OVERWRITES.containsKey(screen.getClass()))
                screen = OVERWRITES.get(screen.getClass()).get();

            final var scr = screen;
            final var value = new ScreenValue() {
                private Screen mc = scr;
                private pl.olafcio.avoid.net.screen.Screen avoid;

                @Override
                public pl.olafcio.avoid.net.screen.Screen getScreen() {
                    if (avoid == null)
                        avoid = NativeScreenNative.create((IScreen) mc);

                    return avoid;
                }

                @Override
                public void setScreen(pl.olafcio.avoid.net.screen.Screen screen) {
                    avoid = screen;
                    mc = new AvoidScreen(screen);
                }

                @Override
                public void setScreen(ScreenMarker screen) {
                    var in = (NativeScreen) screen.create();

                    avoid = in;
                    mc = in.realScreen;
                }
            };

            ScreenOpenEvent event = new ScreenOpenEvent(value);

            EventManager.fire(event);

            if (event.isCancelled())
                return;

            original.call(value.mc);
        } else {
            original.call(screen);
        }
    }

    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(at = @At("TAIL"), method = "extractRenderState")
    public void render(DeltaTracker deltaTracker, boolean shouldRenderLevel, boolean resourcesLoaded, CallbackInfo ci, @Local GuiGraphicsExtractor graphics) {
        if (shouldRenderLevel) {
            var event = new RenderHudEvent(
                    DrawerNative.create(graphics),
                    TickTrackerNative.create(deltaTracker)
            );

            EventManager.fire(event);
        }
    }

    @Unique
    private final HashMap<Class<? extends Screen>, Supplier<Screen>> OVERWRITES
            = new HashMap<>();

    @Override
    public HashMap<Class<? extends Screen>, Supplier<Screen>> avoidlib$overwrites() {
        return OVERWRITES;
    }
}
