package pl.olafcio.avoid.net.debug_f3;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.errors.ImproperEnvironment;
import pl.olafcio.avoid.net.debug_f3.panel.Panel;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.platform.AvoidWrappedLoader;
import pl.olafcio.avoid.platform.RunningEnv;

/**
 * A namespace letting you add panels on the debug HUD.
 * @see Panel
 * @since v2.3
 */
@ApiStatus.Experimental
public final class DebugHUD {
    @ApiStatus.Internal
    private DebugHUD() {}

    /**
     * Registers a panel for the debug HUD.
     * <br/><br/>
     * If invoked from the server, nothing happens.
     * @param id A unique ID. If a panel under the same ID was already registered, it is overwritten.
     * @param panel The panel to add.
     * @see Panel
     */
    public static void addPanel(Identification id, Panel panel)
           throws ProfileNotFoundException
    {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            return;

        pl.olafcio.avoid_impl.net.debug_f3.DebugHUD.addPanel(id, panel);
    }

    /**
     * Registers a category for debug HUD customization <i>(F3+F6)</i>.
     * @param id A unique ID. If a category under the same ID was already registered, it is overwritten.
     * @param category The category to add.
     * @see DebugCategory
     */
    public static void addCategory(Identification id, DebugCategory category) {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            return;

        pl.olafcio.avoid_impl.net.debug_f3.DebugHUD.addCategory(id, category);
    }

    /**
     * Returns an array of panels for the debug HUD.
     * <br/><br/>
     * If invoked from the server, {@link ImproperEnvironment} is thrown.
     * @see Panel
     */
    public static Panel[] getPanels()
           throws ImproperEnvironment
    {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            throw new ImproperEnvironment("[DebugHUD#getPanels] This cannot be done from the server");

        return pl.olafcio.avoid_impl.net.debug_f3.DebugHUD.getPanels();
    }

    /**
     * Returns an array of categories for the debug HUD.
     * <br/><br/>
     * If invoked from the server, {@link ImproperEnvironment} is thrown.
     * @see DebugCategory
     */
    public static DebugCategory[] getCategories()
            throws ImproperEnvironment
    {
        if (AvoidWrappedLoader.getRunningEnvironment() != RunningEnv.CLIENT)
            throw new ImproperEnvironment("[DebugHUD#getCategories] This cannot be done from the server");

        return pl.olafcio.avoid_impl.net.debug_f3.DebugHUD.getCategories();
    }
}
