package pl.olafcio.avoid_loader.subloaders.annotations;

import java.lang.annotation.*;

/**
 * Annotates a {@link pl.olafcio.avoid_loader.subloaders.ITransformer ITransformer}, marking it as affecting all mods - both Avoid and the platform.
 * <br/><br/>
 * If this annotation is applied, the transformer is marked as optimized.<br/>
 * If all transformers are marked as optimized, optimizations for the transformation system are effective.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Inherited
public @interface TransformsAllMods {}
