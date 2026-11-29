package pl.olafcio.avoid.net.client.options;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.errors.ImproperEnvironment;
import pl.olafcio.avoid.net.chat.component.BaseComponent;

/**
 * A Minecraft option/setting.
 * @param <T> The type of the option's value.
 */
public abstract class Option<T> {
    /**
     * Returns the current value of the option.
     * @throws ImproperEnvironment When Avoid is running on a server environment.
     * @throws UnsupportedOperationException When the option isn't available for other reasons <i>(see {@link #isAvailable()})</i>.
     */
    @NotNull
    public abstract T get() throws ImproperEnvironment, UnsupportedOperationException;

    /**
     * Returns the default value of the option.
     * @throws ImproperEnvironment When Avoid is running on a server environment.
     * @throws UnsupportedOperationException When the option isn't available for other reasons <i>(see {@link #isAvailable()})</i>.
     */
    @NotNull
    public abstract T getDefault() throws ImproperEnvironment, UnsupportedOperationException;

    /**
     * Returns the name of the option.
     * @throws ImproperEnvironment When Avoid is running on a server environment.
     * @throws UnsupportedOperationException When the option isn't available for other reasons <i>(see {@link #isAvailable()})</i>.
     */
    @Nullable
    public abstract BaseComponent<?> getName() throws ImproperEnvironment, UnsupportedOperationException;

    /**
     * Sets the current value of the option.
     * @throws ImproperEnvironment When Avoid is running on a server environment.
     * @throws UnsupportedOperationException When the option isn't available for other reasons <i>(see {@link #isAvailable()})</i>.
     */
    public abstract void set(T value) throws ImproperEnvironment, UnsupportedOperationException;

    /**
     * Returns whether the given value would be accepted.
     * @throws ImproperEnvironment When Avoid is running on a server environment.
     * @throws UnsupportedOperationException When the option isn't available for other reasons <i>(see {@link #isAvailable()})</i>.
     */
    public abstract boolean isLegalValue(T value) throws ImproperEnvironment, UnsupportedOperationException;

    /**
     * Returns whether this option is available.
     * <br/><br/>
     * This may return {@code false} in the following scenarios:
     * <ol>
     *     <li>the user is playing on an older Minecraft version, which does not have this setting;</li>
     *     <li>the user is playing on an older Minecraft version, where the option could be added with a mod like <a href="https://modrinth.com/mod/backported-attr">Backported</a>, but such mod isn't installed;</li>
     *     <li>Avoid is running in a server environment.</li>
     * </ol>
     */
    public abstract boolean isAvailable();
}
