package pl.olafcio.avoid.net.client.event;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.mods.event.Cancellable;

/**
 * Fired when the game's language is being changed.
 * <br/><br/>
 * Please note that even if you cancel this, the {@link pl.olafcio.avoid.net.client.options.Options#language languageCode} option will still be set.
 */
@ApiStatus.Experimental
public final class ClientLanguageChangeEvent extends Cancellable {
    private final String oldlang;
    private       String newlang;

    public ClientLanguageChangeEvent(String oldlang, String newlang) {
        this.oldlang = oldlang;
        this.newlang = newlang;
    }

    /**
     * Returns the previous language the game tried to change from.
     */
    public String getOldLanguage() {
        return oldlang;
    }

    /**
     * Returns the language the game tried to change to.
     */
    public String getNewLanguge() {
        return newlang;
    }

    /**
     * Sets the language the game will change to.
     */
    public void setNewLanguage(String newlang) {
        this.newlang = newlang;
    }
}
