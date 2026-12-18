package pl.olafcio.avoid_loader.subloaders;

import java.util.Arrays;

/**
 * Optimized class transformer, only when you want to transform a fixed set of classes.
 * <br/><br/>
 * Please keep in mind that if you wish good performance, {@linkplain pl.olafcio.avoid_loader.subloaders.annotations transformer annotations} should still be applied.
 * @since v2.3
 */
public abstract class SpecificTransformer implements ITransformer {
    /**
     * Returns a list of classnames to transform.
     */
    protected abstract String[] classesToTransform();

    private final String[] transforms = classesToTransform();
             { Arrays.sort(transforms); }

    // This should not be called by optimization aware implementations
    @Override
    public final boolean shouldTransform(String className) {
        return Arrays.binarySearch(transforms, className) != -1;
    }
}
