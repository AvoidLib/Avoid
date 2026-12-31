package pl.olafcio.avoid.net.services;

import org.jetbrains.annotations.NotNull;
import pl.olafcio.avoid.net.services.list.PlayerQueryService;
import pl.olafcio.avoid.net.services.list.PlayerSessionService;

/**
 * A service container.
 * <br/><br/>
 * One should be present for both the client and the server.
 */
public abstract class Services {
    /**
     * Returns the {@linkplain PlayerQueryService player query} service.
     */
    @NotNull
    public abstract PlayerQueryService playerQuery();

    /**
     * Returns the {@linkplain PlayerSessionService player session} service.
     */
    @NotNull
    public abstract PlayerSessionService playerSession();
}
