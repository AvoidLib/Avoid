package pl.olafcio.avoid.net.id;

import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import pl.olafcio.avoid.annotations.refactor.NeverRemoval;
import pl.olafcio.avoid.annotations.refactor.WillRefactor;

@NullMarked
@NeverRemoval
public record Identification(String namespace, String path) {
    @NeverRemoval
    public Identification(String path) {
        this("minecraft", path);
    }

    @NeverRemoval
    public static Identification of(String value) {
        int sep = value.indexOf(':');
        if (sep == -1)
            return new Identification(value);

        String namespace = value.substring(0, sep);
        String path = value.substring(sep + 1);

        return new Identification(namespace, path);
    }

    @ApiStatus.Experimental
    public static Identification of(String value, char separator) {
        int sepindex = value.indexOf(separator);
        if (sepindex == -1)
            return new Identification(value);

        String namespace = value.substring(0, sepindex);
        String path = value.substring(sepindex + 1);

        return new Identification(namespace, path);
    }

    @Override
    @WillRefactor(aspect = "name")
    public String toString() {
        return namespace + ":" + path;
    }

    @ApiStatus.Experimental
    public String toString(String separator) {
        return namespace + separator + path;
    }

    public String toString(char separator) {
        return namespace + separator + path;
    }

    @ApiStatus.Experimental
    public int hashCode() {
        return 31 * this.namespace.hashCode() + this.path.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Identification id))
            return false;

        return id.namespace.equals(namespace) && id.path.equals(path);
    }

    @ApiStatus.Experimental
    public boolean is(String id) {
        return Identification.of(id).equals(this);
    }

    @ApiStatus.Experimental
    public boolean is(String namespace, String path) {
        return this.namespace.equals(namespace) && this.path.equals(path);
    }
}
