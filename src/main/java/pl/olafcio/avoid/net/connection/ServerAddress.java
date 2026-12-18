package pl.olafcio.avoid.net.connection;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public record ServerAddress(String host, int port) {
}
