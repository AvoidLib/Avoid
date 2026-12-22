package pl.olafcio.avoid.net.sound;

import pl.olafcio.avoid.net.id.Identification;

import java.util.Objects;

public class SoundEvent {
    private final Identification id;
    private final Float fixedRange;

    public SoundEvent(Identification id, Float fixedRange) {
        this.id = id;
        this.fixedRange = fixedRange;
    }

    public Identification id() {
        return id;
    }

    public Float fixedRange() {
        return fixedRange;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (SoundEvent) obj;
        return Objects.equals(this.id, that.id) &&
               Objects.equals(this.fixedRange, that.fixedRange);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fixedRange);
    }

    @Override
    public String toString() {
        return "SoundEvent[" +
                "id=" + id + ", " +
                "fixedRange=" + fixedRange + ']';
    }
}
