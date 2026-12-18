package pl.olafcio.avoid.net.debug_f3.panel;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.id.Identification;

/**
 * A group of elements.
 * <p>
 * Minecraft may name this <i><b>F3 Entry</b></i>.
 * <br/>
 * <h2>Entry customization*</h2>
 * It then allows the user to customize visible entries - which are these element groups.<p>
 * I think the keybind was F3+F6. I'm not sure.
 * <br/><br/>
 * <span color=#333733>*If the Minecraft version is high enough or the feature is backported</span>
 * <br/><br/><br/>
 * <h2>Reduced info</h2>
 * You can override the behaviour of whether the element group is shown during reduced info by
 * <ol>
 *     <li>extending this class,</li>
 *     <li>overriding the {@link #shouldShow(boolean) shouldShow([boolean] reducedInfo)} method.</li>
 * </ol>
 * @since v2.3
 */
@ApiStatus.Experimental
public abstract class ElementGroup {
    private final Identification id;

    protected ElementGroup(Identification id) {
        this.id = id;
    }

    public final Identification id() {
        return id;
    }

    /**
     * Returns the elements to render.
     * <br/><br/>
     * This is called every frame.
     */
    public abstract Element[] display();

    /**
     * Returns whether the element group should be shown.
     * @param reducedInfo Whether the user's F3 panel is in reduced-info mode.<br/>
     *                    &emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&emsp;&nbsp;&nbsp;<i color="#304b3b">(see: <a color="#30484b" href="https://minecraft.wiki/w/Game_rule#reduced_debug_info">/gamerule reducedDebugInfo</a>)</i>
     */
    public boolean shouldShow(boolean reducedInfo) {
        return !reducedInfo;
    }
}
