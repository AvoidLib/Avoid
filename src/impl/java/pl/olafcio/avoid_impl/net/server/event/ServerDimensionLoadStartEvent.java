package pl.olafcio.avoid_impl.net.server.event;

import pl.olafcio.avoid.net.id.Identification;

import java.nio.file.Path;

public final class ServerDimensionLoadStartEvent {
    private final Identification level;
    private final Path basePath;
    private       Path path;

    public ServerDimensionLoadStartEvent(Identification level, Path basePath, Path path) {
        this.level = level;
        this.basePath = basePath;
        this.path = path;
    }

    public Identification getLevel() {
        return level;
    }

    public Path getBasePath() {
        return basePath;
    }

    public Path getPath() {
        return path;
    }

    public void setPath(Path path) {
        this.path = path;
    }

    @Override
    public String toString() {
        return "ServerDimensionLoadStartEvent[" +
                "level=" + level + ", " +
                "basePath=" + basePath + ", " +
                "path=" + path + ']';
    }
}
