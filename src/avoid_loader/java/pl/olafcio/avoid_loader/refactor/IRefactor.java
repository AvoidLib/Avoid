package pl.olafcio.avoid_loader.refactor;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid.annotations.refactor.Discouraged;

/**
 * Performs refactorings for {@link pl.olafcio.avoid_loader.refactor.RefactorAwareClassLoader RefactorAwareClassLoader}.<br/><br/>
 * <b>Note:</b> This is not a service, and cannot be used by mods.<br/>&emsp;&emsp;&emsp;This is because it is used even before the {@linkplain pl.olafcio.avoid_loader.PreModLoader#INSTANCE PreModLoader instance} is initialized.
 */
@ApiStatus.Internal
@Discouraged(reason = "This is very unstable stuff")
public interface IRefactor {
    /**
     * Fixes a classname for reflection.
     * @param name The original classname.
     * @return The fixed classname. May have no changes.
     */
    String convert(String name);

    /**
     * Fixes a bytecode UTF8 constant.
     * @param name The original constant.
     * @return The fixed constant. May have no changes.
     */
    String convertBytecode(String name);

//    /**
//     * Provides bytecode refactorings.
//     * @param ctx A context that you configure to setup bytecode refactorings.
//     */
//    void provideBytecodeChanges(RefactorContext ctx);
//
//    @ApiStatus.Experimental
//    interface RefactorContext {
//        void replaceAll(String find, String replace);
//    }
}
