package pl.olafcio.avoid.mods.event;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Experimental
public abstract class NullForceable extends Cancellable {
    private Boolean force = null;

    public final void naturalize() {
        setForce(null);
    }

    public final void succeed() {
        setForce(true);
    }

    public final void fail() {
        setForce(false);
    }

    public Boolean getForce() {
        return force;
    }

    public void setForce(Boolean value) {
        this.force = value;
        this.setCancelled(isForced());
    }

    public boolean isForced() {
        return getForce() != null;
    }

    public boolean willSucceed() {
        return getForce() == true;
    }

    public boolean willFail() {
        return getForce() == false;
    }
}
