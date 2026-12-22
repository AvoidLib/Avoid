package pl.olafcio.avoid.net.client.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.chat.component.BaseComponent;

/**
 * Fired when the game decides what splash text to use.<br/>
 * The value it decided <u>can</u> be changed.
 */
@ApiStatus.Experimental
public final class ClientSplashTextEvent {
    private BaseComponent<?> splash;

    public ClientSplashTextEvent(BaseComponent<?> splash) {
        this.splash = splash;
    }

    /**
     * Returns the splash text the game will show on the titlescreen.
     */
    public BaseComponent<?> getSplash() {
        return splash;
    }

    /**
     * Sets the splash text the game will show on the titlescreen.
     */
    public void setSplash(BaseComponent<?> splash) {
        this.splash = splash;
    }
}
