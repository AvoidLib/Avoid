package pl.olafcio.avoid_impl.mixin;

import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pl.olafcio.avoid.net.entity.EntityTask;
import pl.olafcio.avoid_impl.mixininterface.ITaskContainer;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;

@Mixin(Entity.class)
public class EntityMixin2 implements ITaskContainer {
    @Unique private ArrayList<EntityTask> pre  = null;
    @Unique private ArrayList<EntityTask> post = null;
    @Unique private ArrayList<EntityTask> toRemove = null;

    @Inject(at = @At("HEAD"), method = "baseTick")
    public void preTick(CallbackInfo ci) {
        if (pre != null) {
            toRemove.clear();

            for (var task : pre)
                if (task.getFunction().get() == EntityTask.Status.FINISH)
                    toRemove.add(task);

            synchronized (pre) {
                pre.removeAll(toRemove);
            }
        }
    }

    @Inject(at = @At("TAIL"), method = "baseTick")
    public void tick(CallbackInfo ci) {
        if (post != null) {
            toRemove.clear();

            for (var task : post)
                if (task.getFunction().get() == EntityTask.Status.FINISH)
                    toRemove.add(task);

            synchronized (post) {
                post.removeAll(toRemove);
            }
        }
    }

    @Override
    public void avoid$addTask(Supplier<EntityTask.Status> task, EntityTask.Time executionTime) {
        if (executionTime == EntityTask.Time.PRE_TICK) {
            if (toRemove == null)
                toRemove = new ArrayList<>();

            if (pre == null)
                pre = new ArrayList<>();

            synchronized (pre) {
                pre.add(new EntityTask(task, executionTime));
            }
        } else {
            if (toRemove == null)
                toRemove = new ArrayList<>();

            if (post == null)
                post = new ArrayList<>();

            synchronized (post) {
                post.add(new EntityTask(task, executionTime));
            }
        }
    }

    @Override
    public void avoid$removeAllTasks() {
        if (pre != null)
            synchronized (pre) {
                pre.clear();
            }

        if (post != null)
            synchronized (post) {
                post.clear();
            }
    }

    @Override
    public Collection<EntityTask> avoid$getPreTasks() {
        if (pre == null)
            return List.of();

        synchronized (pre) {
            return new ArrayList<>(pre);
        }
    }

    @Override
    public Collection<EntityTask> avoid$getPostTasks() {
        if (post == null)
            return List.of();

        synchronized (post) {
            return new ArrayList<>(post);
        }
    }
}
