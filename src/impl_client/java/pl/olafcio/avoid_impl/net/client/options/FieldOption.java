package pl.olafcio.avoid_impl.net.client.options;

import net.minecraft.client.Options;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NullMarked;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.client.options.Option;
import pl.olafcio.avoid_impl.client.AvoidLibClient;

import java.io.File;
import java.util.function.Consumer;
import java.util.function.Function;

@NullMarked
public final class FieldOption<T> extends Option<T> {
    private final Function<Options, T> getter;
    private final Consumer<T> setter;
    private final T initialValue;

    private static final Options HIDDEN_OPTIONS
                   = new Options(AvoidLibClient.mc, new File("non-existent-folder/non-existent-folder/non-existent-folder"));

    public FieldOption(Function<Options, T> getter, Consumer<T> setter) {
        this.getter = getter;
        this.setter = setter;
        this.initialValue = getter.apply(HIDDEN_OPTIONS);
    }

    @Override
    public @NotNull T get() {
        return getter.apply(AvoidLibClient.mc.options);
    }

    @Override
    public @NotNull T getDefault() {
        return initialValue;
    }

    @Override
    public BaseComponent<?> getName() {
        return null;
    }

    @Override
    public void set(T value) {
        setter.accept(value);
    }

    @Override
    public boolean isLegalValue(T value) {
        return true;
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
