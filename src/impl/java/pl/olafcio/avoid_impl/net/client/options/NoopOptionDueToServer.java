package pl.olafcio.avoid_impl.net.client.options;

import org.jetbrains.annotations.NotNull;
import pl.olafcio.avoid.errors.ImproperEnvironment;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.client.options.Option;

public final class NoopOptionDueToServer<T> extends Option<T> {
    @Override
    public @NotNull T get() {
        throw new ImproperEnvironment("[Option#get] Cannot get option on the server");
    }

    @Override
    public @NotNull T getDefault() {
        throw new ImproperEnvironment("[Option#get] Cannot getDefault option on the server");
    }

    @Override
    public BaseComponent<?> getName() {
        throw new ImproperEnvironment("[Option#get] Cannot getName option on the server");
    }

    @Override
    public void set(T value) {
        throw new ImproperEnvironment("[Option#get] Cannot set option on the server");
    }

    @Override
    public boolean isLegalValue(T value) {
        throw new ImproperEnvironment("[Option#get] Cannot isLegalValue option on the server");
    }

    @Override
    public boolean isAvailable() {
        return false;
    }
}
