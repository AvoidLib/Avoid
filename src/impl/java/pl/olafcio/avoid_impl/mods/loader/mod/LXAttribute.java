package pl.olafcio.avoid_impl.mods.loader.mod;

import com.google.common.base.CaseFormat;
import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.api.Avoid;
import pl.olafcio.avoid.mods.annotation_processor.AutoAttribute;
import pl.olafcio.avoid.mods.annotation_processor.AutoID;
import pl.olafcio.avoid.net.attribute.Attribute;
import pl.olafcio.avoid.net.attribute.Attributes;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid_impl.mods.loader.ModLoad;

@ApiStatus.Internal
public interface LXAttribute {
    default boolean registerAutoAttribute(String id, Class<?> klass, String className, ModLoad.ClassStatus usedAutoID)
            throws NoSuchMethodException
    {
        if (klass.isAnnotationPresent(AutoAttribute.class)) {
            if (!Attribute.class.isAssignableFrom(klass)) {
                Avoid.LOGGER.error("@AutoAttribute requires the annotated type to extend Attribute (avoid.net.attribute)");
                return true;
            }

            if (!klass.isAnnotationPresent(AutoID.class)) {
                Avoid.LOGGER.error("@AutoAttribute requires the annotated type to be also annotated with @AutoID");
                return true;
            }

            usedAutoID.autoID = true;

            var simpleName = klass.getSimpleName();

            suffixRemover:
            {
                if (!simpleName.endsWith("Attribute")) {
                    Avoid.LOGGER.warn("All attribute classes should end with 'Attribute', found non-matching: {} ({})", simpleName, className);
                    break suffixRemover;
                }

                simpleName = simpleName.substring(0, simpleName.length() - 9);
            }

            var idstr = id + ":" + CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_UNDERSCORE, simpleName);

            Avoid.LOGGER.debug("Registering attribute '{}'", idstr);

            Attributes.register(Identification.of(idstr), (Class<? extends Attribute>) klass);
        }

        return false;
    }
}
