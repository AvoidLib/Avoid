package pl.olafcio.avoid.net.services.list;

import java.util.UUID;

/**
 * A service for resolving
 * <ol>
 *     <li>UUIDs by nicks,</li>
 *     <li>nicks by UUIDs.</li>
 * </ol>
 */
public abstract class PlayerQueryService {
    /**
     * Returns the username for the account with the given UUID.
     */
    public abstract String resolve(UUID uuid);

    /**
     * Returns the UUID for the account with the given username.
     */
    public abstract UUID resolve(String nick);
}
