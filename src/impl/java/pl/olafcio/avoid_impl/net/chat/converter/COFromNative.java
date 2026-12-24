package pl.olafcio.avoid_impl.net.chat.converter;

import net.minecraft.core.Holder;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.*;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.KeybindContents;
import net.minecraft.network.chat.contents.ObjectContents;
import net.minecraft.network.chat.contents.PlainTextContents;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.network.chat.contents.objects.AtlasSprite;
import net.minecraft.network.chat.contents.objects.PlayerSprite;
import net.minecraft.resources.Identifier;
import net.minecraft.server.dialog.Dialog;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.ApiStatus;
import org.jspecify.annotations.NullMarked;
import pl.olafcio.avoid.net.chat.component.ChatStyle;
import pl.olafcio.avoid_impl.internal.VResourceKey;
import pl.olafcio.avoid.net.chat.component.BaseComponent;
import pl.olafcio.avoid.net.chat.component.event.Click;
import pl.olafcio.avoid.net.chat.component.event.Hover;
import pl.olafcio.avoid.net.chat.component.type.*;
import pl.olafcio.avoid.net.chat.component.type.TextComponent;
import pl.olafcio.avoid_impl.mixininterface.IStyle;
import pl.olafcio.avoid_impl.net.entity_type.EntityTypeNative;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;
import pl.olafcio.avoid_impl.net.item.stack.ItemStackNative;
import pl.olafcio.avoid.net.nbt.NbtNative;

import java.awt.*;
import java.net.URI;
import java.util.Optional;

@NullMarked
@ApiStatus.Internal
public final class COFromNative {
    @ApiStatus.Internal
    private COFromNative() {}

    public static BaseComponent<?> from(Component input) {
        BaseComponent<?> comp;

        if (input.getContents() instanceof PlainTextContents content)
            comp = TextComponent.of(content.text());
        else if (input.getContents() instanceof TranslatableContents content)
            comp = TranslateComponent.of(content.getKey(), content.getFallback());
        else if (input.getContents() instanceof KeybindContents content)
            comp = KeymapComponent.of(content.getName());
        else if (input.getContents() instanceof ObjectContents content)
            if (content.contents() instanceof PlayerSprite sprite)
                comp = HeadComponent.of(sprite.player().partialProfile().id(), sprite.hat());
            else if (content.contents() instanceof AtlasSprite sprite)
                comp = AtlasComponent.of(
                        IdentificationNative.convertFrom(sprite.atlas()),
                        IdentificationNative.convertFrom(sprite.sprite())
                );
            else
                throw new RuntimeException("Unknown minecraft object component type '" + content.contents() + "'");
        else throw new RuntimeException("Unknown minecraft component type '" + input + "'");

        fromStyle(comp.style().fun(), input.getStyle());

        for (var ch : input.getSiblings())
            comp.append(from(ch));

        return comp;
    }

    public static void fromStyle(ChatStyle.fun comp, Style style) {
        if (style.getColor() != null) comp.withColor(new Color(style.getColor().getValue()));
        if (style.getShadowColor() != null) comp.withShadow(new Color(style.getShadowColor()));
        if (((IStyle) (Object) style).avoid$shadowoffset() != null) comp.withShadowOffset(((IStyle) (Object) style).avoid$shadowoffset());

        if (style.isBold()) comp.withBold(style.isBold());
        if (style.isItalic()) comp.withItalic(style.isItalic());
        if (style.isUnderlined()) comp.withUnderlined(style.isUnderlined());
        if (style.isStrikethrough()) comp.withStrikethrough(style.isStrikethrough());
        if (style.isObfuscated()) comp.withObfuscated(style.isObfuscated());

        if (style.getFont() instanceof FontDescription.Resource(Identifier id)) comp.withFont(IdentificationNative.convertFrom(id));

        if (style.getClickEvent() != null) comp.withClick(style.getClickEvent() instanceof ClickEvent.OpenFile(String path) ? new Click.StartFile(path) :
                                                          style.getClickEvent() instanceof ClickEvent.OpenUrl(URI url) ? new Click.StartURL(url) :
                                                          style.getClickEvent() instanceof ClickEvent.CopyToClipboard(String text) ? new Click.Copy(text) :
                                                          style.getClickEvent() instanceof ClickEvent.ChangePage(int page) ? new Click.SwitchPage(page) :
                                                          style.getClickEvent() instanceof ClickEvent.RunCommand(String cmd) ? new Click.ChatCommand(cmd) :
                                                          style.getClickEvent() instanceof ClickEvent.SuggestCommand(String msg) ? new Click.ChatSuggest(msg) :
                                                          style.getClickEvent() instanceof ClickEvent.ShowDialog(Holder<Dialog> dialog) ? new Click.OpenDialog(IdentificationNative.convertFrom(VResourceKey.identifier(dialog.unwrapKey().orElseThrow()))) :
                                                          style.getClickEvent() instanceof ClickEvent.Custom(Identifier id, Optional<Tag> payload) ? new Click.Misc(IdentificationNative.convertFrom(id), payload.map(NbtNative::convertFrom).orElse(null)) :
                                                          null);

        if (style.getHoverEvent() != null) comp.withHover(style.getHoverEvent() instanceof HoverEvent.ShowText(Component text) ? new Hover.ViewText(from(text)) :
                                                          style.getHoverEvent() instanceof HoverEvent.ShowEntity(HoverEvent.EntityTooltipInfo info) ? new Hover.ViewEntity(new Hover.EntityTooltip(EntityTypeNative.convertFrom(info.type), info.uuid, info.name.map(COFromNative::from).orElse(null))) :
                                                          style.getHoverEvent() instanceof HoverEvent.ShowItem(ItemStack stack) ? new Hover.ViewItem(ItemStackNative.convertFrom(stack)) :
                                                          null);
    }
}
