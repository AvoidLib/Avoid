package pl.olafcio.avoid_impl.net.narrator;

import net.minecraft.client.Minecraft;

public final class Narrator {
    private Narrator() {}

    public static void say(String text, boolean interrupt) {
        Minecraft.getInstance().getNarrator().narrateMessage(text, interrupt);
    }
}
