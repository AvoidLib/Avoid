package pl.olafcio.avoid.net.config;

/**
 * Implement this interface when you want to make an {@linkplain pl.olafcio.avoid.mods.annotation_processor.AutoConfig auto configuration}.
 * <br/><br/>
 * <b>Note:</b> Final fields are currently not allowed.
 */
public interface AutoConfiguration {
    /**
     * Reloads the auto configuration from its file.
     */
    default void reload() {
        Configurations.getState(this.getClass()).reload();
    }

    /**
     * Saves the auto configuration to its file.
     */
    default void save() {
        Configurations.getState(this.getClass()).save();
    }
}
