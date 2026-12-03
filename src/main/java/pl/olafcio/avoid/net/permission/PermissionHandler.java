package pl.olafcio.avoid.net.permission;

import pl.olafcio.avoid.net.command.annotation.PermissionLevel;

/**
 * An object controlling permission node values.<br/>
 * To register this, see: {@link PermissionHandlers#register(PermissionHandler) PermissionHandlers#register(...)}
 */
public interface PermissionHandler {
    PermissionStatus hasPermission(PermissionHolder executor, String node);
    PermissionStatus hasPermissionLevel(PermissionHolder executor, PermissionLevel.Enum permissionLevel);
}
