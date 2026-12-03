package pl.olafcio.avoid.net.permission;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.command.annotation.PermissionLevel;

public interface PermissionHolder {
    @Nullable
    default BaseComponent<?> getDisplayName() {
        return null;
    }

    /**
     * Returns the name representing this object.<br/>
     * This value should not contain the {@code §} character.
     */
    @NotNull
    String getName();

    /**
     * Returns whether this permission holder has the given permission.
     * @param text The permission node to check for.
     */
    boolean hasPermission(String text);

    /**
     * Returns whether this permission holder has the given permission, or if it's {@code null}, the given permission level.
     * @param text The permission node to check for.
     * @param level If the permission node is {@code null}, the permission level to check for.
     */
    boolean hasPermission(String text, PermissionLevel.Enum level);
}
