package pl.olafcio.avoid_impl.net.attribute;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import pl.olafcio.avoid.net.attribute.Attribute;
import pl.olafcio.avoid.net.attribute.properties._category;
import pl.olafcio.avoid.net.attribute.properties._defaultValue;
import pl.olafcio.avoid.net.attribute.properties._ranged;
import pl.olafcio.avoid.net.attribute.properties._sync;
import pl.olafcio.avoid.net.attribute.values.Category;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.lang.reflect.AnnotatedElement;
import java.util.Objects;

public class Attributes {
    public static void register(Identification id, Class<? extends Attribute> attribute, AnnotatedElement config) {
        double defaultValue = Objects.requireNonNull(config.getDeclaredAnnotation(_defaultValue.class), "@_defaultValue(...) missing on attribute: " + attribute.getName())
                                                           .value();

        var descriptionId = "attribute.name." + id.path();
        var category = Objects.requireNonNull(config.getDeclaredAnnotation(_category.class), "@_category(...) missing on attribute: " + attribute.getName())
                                                    .value();

        Registry.register(
                BuiltInRegistries.ATTRIBUTE, IdentificationNative.convert(id),
                (
                        config.isAnnotationPresent(_ranged.class)
                                ? new RangedAttribute(descriptionId, defaultValue, config.getDeclaredAnnotation(_ranged.class).min(), config.getDeclaredAnnotation(_ranged.class).max())
                                : new net.minecraft.world.entity.ai.attributes.Attribute(descriptionId, defaultValue) {}
                ).setSyncable(config.isAnnotationPresent(_sync.class))
                 .setSentiment(convertSentiment(category))
        );
    }

    private static net.minecraft.world.entity.ai.attributes.Attribute.Sentiment convertSentiment(Category value) {
        return value == Category.NEGATIVE ? net.minecraft.world.entity.ai.attributes.Attribute.Sentiment.NEGATIVE :
               value == Category.POSITIVE ? net.minecraft.world.entity.ai.attributes.Attribute.Sentiment.POSITIVE :
                                            net.minecraft.world.entity.ai.attributes.Attribute.Sentiment.NEUTRAL;
    }
}
