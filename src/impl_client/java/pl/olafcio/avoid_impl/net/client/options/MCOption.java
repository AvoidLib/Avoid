package pl.olafcio.avoid_impl.net.client.options;

import net.minecraft.client.OptionInstance;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NullMarked;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.client.options.Option;
import pl.olafcio.avoid_impl.net.chat.converter.COFromNative;

@NullMarked
public final class MCOption<T> extends Option<T> {
    private final OptionInstance<T> mc;

    public MCOption(OptionInstance<T> mc) {
        this.mc = mc;
    }

    @Override
    public @NotNull T get() {
        return mc.get();
    }

    @Override
    public @NotNull T getDefault() {
        return mc.initialValue;
    }

    @Override
    public BaseComponent<?> getName() {
        return COFromNative.from(mc.caption);
    }

    @Override
    public void set(T value) {
        mc.set(value);
    }

    @Override
    public boolean isLegalValue(T value) {
        return mc.values().validateValue(value).isPresent();
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
