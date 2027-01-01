package pl.olafcio.avoid.net.click_action.annotations;

import pl.olafcio.avoid.net.click_action.ClickAction;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Specifies the {@linkplain ClickAction click action} is client-only.<br/>
 * This causes the {@link net.minecraft.network.protocol.common.ServerboundCustomClickActionPacket ServerboundCustomClickActionPacket} to not be sent.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ClientOnly {}
