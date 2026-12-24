package pl.olafcio.avoid.net.scoreboard.edit;

import org.apache.commons.lang3.function.BooleanConsumer;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.scoreboard.NumberFormat;

import java.util.function.Consumer;
import java.util.function.IntConsumer;

public interface Column extends Columns {
    int get();
    Column get(IntConsumer consumer);

    Column add(int number);
    Column set(int number);

    default Column reset() {
        return set(0);
    }

    Column format(NumberFormat numberFormat);

    BaseComponent<?> display();
    Column display(Consumer<BaseComponent<?>> consumer);
    Column display(BaseComponent<?> component);

    Column lock();
    Column unlock();

    boolean isLocked();
    Column isLocked(BooleanConsumer consumer);
}
