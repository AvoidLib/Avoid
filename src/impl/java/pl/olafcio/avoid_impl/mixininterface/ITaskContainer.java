package pl.olafcio.avoid_impl.mixininterface;

import pl.olafcio.avoid.net.entity.EntityTask;

import java.util.Collection;
import java.util.function.Supplier;

public interface ITaskContainer {
    void avoid$addTask(Supplier<EntityTask.Status> task, EntityTask.Time executionTime);
    void avoid$removeAllTasks();

    Collection<EntityTask> avoid$getPreTasks();
    Collection<EntityTask> avoid$getPostTasks();
}
