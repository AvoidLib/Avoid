package pl.olafcio.avoid.net.scoreboard.edit;

import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.entity.Entity;

import java.util.UUID;

public interface Columns {
    default Column add(int line, BaseComponent<?> text) {
        return add(new UUID(0, line), text);
    }

    Column add(UUID uuid, BaseComponent<?> text);
    Column add(Entity entity);
}
