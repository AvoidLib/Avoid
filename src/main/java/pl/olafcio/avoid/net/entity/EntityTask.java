package pl.olafcio.avoid.net.entity;

import org.jetbrains.annotations.ApiStatus;

import java.util.function.Supplier;

@ApiStatus.Experimental
public class EntityTask {
    private final Supplier<EntityTask.Status> function;
    private final EntityTask.Time time;

    public EntityTask(Supplier<EntityTask.Status> function, EntityTask.Time time) {
        this.function = function;
        this.time = time;
    }

    public Supplier<EntityTask.Status> getFunction() {
        return function;
    }

    public EntityTask.Time getTime() {
        return time;
    }

    public enum Status {
        CONTINUE,
        FINISH
    }

    public enum Time {
        PRE_TICK,
        TICK
    }
}
