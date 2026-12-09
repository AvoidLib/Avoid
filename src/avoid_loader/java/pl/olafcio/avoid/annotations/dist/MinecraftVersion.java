package pl.olafcio.avoid.annotations.dist;

import org.intellij.lang.annotations.Pattern;
import org.jetbrains.annotations.ApiStatus;

import java.lang.annotation.*;

/**
 * Indicates the annotated element is only for the specified minecraft version selector
 * <i>(Fabric-like dependency version notation)</i>.
 * <br/><br/>
 * When the element is used on a mismatching Minecraft version:
 * <ul>
 *     <li><b>If the element refers to Minecraft in its signature:</b> removes the element;</li>
 *     <li><b>Otherwise,</b> may warn when used.</li>
 * </ul>
 */
@ApiStatus.Experimental
@Target({ ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD })
@Retention(RetentionPolicy.CLASS)
@Documented
@Repeatable(MinecraftVersions.class)
public @interface MinecraftVersion {
    // _ used in 'craftmine' snapshot

    @Pattern("((^| )((~|([><]=?)?)[0-9A-Za-z-._]+?))+")
    String value();
}
