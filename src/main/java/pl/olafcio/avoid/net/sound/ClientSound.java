package pl.olafcio.avoid.net.sound;

import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.sound.category.SoundCategory;

public abstract class ClientSound extends Sound {
    public abstract boolean isLooping();
    public abstract boolean isRelative();

    public abstract int getDelay();

    public abstract SoundAttenuation getAttenuation();

    public boolean canStartSilent() {
        return false;
    }
    public boolean canPlaySound() {
        return true;
    }

    public static final class Builder {
        private Identification id;
        private boolean loop = false;
        private boolean relative = false;
        private int delay = 0;
        private SoundAttenuation attenuation = SoundAttenuation.NONE;
        private SoundCategory category = SoundCategory.MASTER;
        private float volume = 1;
        private float pitch = 1;
        private double x = 0;
        private double y = 0;
        private double z = 0;

        public Builder id(Identification id) {
            this.id = id;
            return this;
        }

        public Builder looping(boolean looping) {
            this.loop = looping;
            return this;
        }

        public Builder relative(boolean relative) {
            this.relative = relative;
            return this;
        }

        public Builder setDelay(int delay) {
            this.delay = delay;
            return this;
        }

        public Builder setAttenuation(SoundAttenuation attenuation) {
            this.attenuation = attenuation;
            return this;
        }

        public Builder setCategory(SoundCategory category) {
            this.category = category;
            return this;
        }

        public Builder setVolume(float volume) {
            this.volume = volume;
            return this;
        }

        public Builder setPitch(float pitch) {
            this.pitch = pitch;
            return this;
        }

        public Builder setX(double x) {
            this.x = x;
            return this;
        }

        public Builder setY(double y) {
            this.y = y;
            return this;
        }

        public Builder setZ(double z) {
            this.z = z;
            return this;
        }

        public Builder setPosition(double x,double y,double z) {
            this.x=x;
            this.y=y;
            this.z=z;
            return this;
        }

        public ClientSound build() {
            return new ClientSound() {
                @Override
                public boolean isLooping() {
                    return loop;
                }

                @Override
                public boolean isRelative() {
                    return relative;
                }

                @Override
                public int getDelay() {
                    return delay;
                }

                @Override
                public SoundAttenuation getAttenuation() {
                    return attenuation;
                }

                @Override
                public Identification getID() {
                    return id;
                }

                @Override
                public SoundCategory getCategory() {
                    return category;
                }

                @Override
                public float getVolume() {
                    return volume;
                }

                @Override
                public float getPitch() {
                    return pitch;
                }

                @Override
                public double getX() {
                    return x;
                }

                @Override
                public double getY() {
                    return y;
                }

                @Override
                public double getZ() {
                    return z;
                }
            };
        }
    }
}
