package pl.olafcio.avoid_loader.refactor.impl;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid_loader.refactor.IRefactor;

/**
 * {@code pl.olafcio.avoid_loader.shadow} -> {@code pl.olafcio.avoid_loader.refactor}
 */
@ApiStatus.Internal
public final class TheRefactor implements IRefactor {
    @Override
    public String convert(String name) {
        if (name.startsWith("pl.olafcio.avoid_loader.shadow.Shadow"))
            name = "pl.olafcio.avoid_loader.refactor.Refactor" + name.substring(37);

        return name;
    }

    @Override
    public String convertBytecode(String name) {
        name = name.replace("pl.olafcio.avoid_loader.shadow.Shadow", "pl.olafcio.avoid_loader.refactor.Refactor.");
        name = name.replace("pl/olafcio/avoid_loader/shadow/Shadow", "pl/olafcio/avoid_loader/refactor/Refactor/");

        return name;
    }
}
