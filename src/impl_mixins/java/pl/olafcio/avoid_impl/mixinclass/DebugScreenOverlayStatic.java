package pl.olafcio.avoid_impl.mixinclass;

import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public enum DebugScreenOverlayStatic {
    ;

    public static Map<Identifier, Collection<?>> groups;

    public static final HashMap<Identifier, ArrayList<DebugScreenEntry>> owners
                  = new HashMap<>();

    public static DebugScreenEntry debugEntry;
}
