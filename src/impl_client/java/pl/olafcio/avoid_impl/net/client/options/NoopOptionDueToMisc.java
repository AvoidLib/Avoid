package pl.olafcio.avoid_impl.net.client.options;

import org.jetbrains.annotations.NotNull;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.client.options.Option;

public final class NoopOptionDueToMisc<T> extends Option<T> {
    @Override
    public @NotNull T get() {
        throw new UnsupportedOperationException("[Option#get] This option is not available; did you check #isAvailable()?");
    }

    @Override
    public @NotNull T getDefault() {
        throw new UnsupportedOperationException("[Option#getDefault] This option is not available; did you check #isAvailable()?");
    }

    @Override
    public BaseComponent<?> getName() {
        throw new UnsupportedOperationException("[Option#getName] This option is not available; did you check #isAvailable()?");
    }

    @Override
    public void set(T value) {
        throw new UnsupportedOperationException("[Option#set] This option is not available; did you check #isAvailable()?");
    }

    @Override
    public boolean isLegalValue(T value) {
        throw new UnsupportedOperationException("[Option#isLegalValue] This option is not available; did you check #isAvailable()?");
    }

    @Override
    public boolean isAvailable() {
        return false;
    }
}
