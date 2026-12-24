package pl.olafcio.avoid_impl.net.config.controller;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.net.block.pos.BlockPos;
import pl.olafcio.avoid.net.config.annotations.YAML;
import pl.olafcio.avoid.net.id.Identification;
import pl.olafcio.avoid.net.world.block_location.BlockLocation;
import pl.olafcio.avoid.net.world.location.Location;
import pl.olafcio.avoid_impl.net.config.controller.abst.list.CCBlockLocation;
import pl.olafcio.avoid_impl.net.config.controller.abst.list.CCBlockPos;
import pl.olafcio.avoid_impl.net.config.controller.abst.list.CCLocation;
import pl.olafcio.avoid_impl.net.id.IdentificationNative;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

public final class ConfigControllers {
    @ApiStatus.Internal
    private ConfigControllers() {}

    @SuppressWarnings("unchecked")
    private static <A, R> R callCasted(Function<A, R> func, Object value) {
        return func.apply((A) value);
    }

    public static ConfigController<?, ?, ?> convert(Field field) {
        ConfigController<?, ?, ?> ret;

        var klass = field.getType();
        if (klass == ArrayList.class) {
            var elementType = ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[0];
            var elementController = convert((Class<?>) elementType);  // TODO Is such casting correct? Probably not..

            ret = new ArrayListConfigController(elementController);
        } else {
            ret = convert(klass);
        }

        ret.field = field;
        ret.fieldYAML = field.getDeclaredAnnotation(YAML.class);

        try {
            ret.varHandle = MethodHandles.privateLookupIn(field.getDeclaringClass(), MethodHandles.lookup())
                                         .unreflectVarHandle(field);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to get varhandle of configuration field '%s' on config class '%s'".formatted(field.getName(), field.getDeclaringClass().getName()), e);
        }

        ret.name = field.getName();

        return ret;
    }

    public static ConfigController<?, ?, ?> convert(Class<?> klass) {
        Function<?, String> x;

             if (klass == String.class)                            x = Function.identity();
        else if (klass == int.class     || klass == Integer.class) return ConfigController.createUnquoted((Integer i) -> i.toString());
        else if (klass == float.class   || klass == Float.class)   return ConfigController.createUnquoted((Float f) -> f.toString());
        else if (klass == long.class    || klass == Long.class)    return ConfigController.createUnquoted((Long l) -> l.toString());
        else if (klass == short.class   || klass == Short.class)   return ConfigController.createUnquoted((Short s) -> s.toString());
        else if (klass == double.class  || klass == Double.class)  return ConfigController.createUnquoted((Double d) -> d.toString());
        else if (klass == boolean.class || klass == Boolean.class) return ConfigController.createUnquoted((Boolean bl) -> bl == true ? "true" : "false");
        else if (klass == UUID.class)                              return new ConfigController<>(UUID::fromString, Object::toString);
        else if (klass == BlockPos.class)                          return new CCBlockPos().controller;
        else if (klass == BlockLocation.class)                     return new CCBlockLocation().controller;
        else if (klass == Location.class)                          return new CCLocation().controller;
        else if (klass == Identification.class)                    return new ConfigController<>((Identification z) -> IdentificationNative.convert(z), Object::toString);
        else                                                       throw new RuntimeException("Unserializable type '%s'".formatted(klass.getName()));

        return ConfigController.create(x);
    }

    public static final class ArrayListConfigController extends ConfigController<ArrayList<?>, Collection<?>, List<?>> {
        public final ConfigController<?, ?, ?> elementController;

        public ArrayListConfigController(ConfigController<?, ?, ?> elementController) {
            super(
                    val -> convertFrom(elementController, val),
                    ArrayListConfigController::convertTo
            );

            this.elementController = elementController;
        }

        private static ArrayList<?> convertFrom(ConfigController<?, ?, ?> elementController, Collection<?> value) {
            var out = new ArrayList<>();

            value.parallelStream()
                 .map(nativ -> callCasted(elementController.converterFrom, nativ))
                 .forEachOrdered(out::add);

            return out;
        }

        private static List<?> convertTo(ArrayList<?> value) {
            return value;
        }
    }
}
