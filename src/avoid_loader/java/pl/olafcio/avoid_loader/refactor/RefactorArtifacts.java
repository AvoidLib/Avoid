package pl.olafcio.avoid_loader.refactor;

import org.jetbrains.annotations.ApiStatus;
import pl.olafcio.avoid_loader.refactor.impl.OldAvoidPackages;
import pl.olafcio.avoid_loader.refactor.impl.ShadowArtifacts;
import pl.olafcio.avoid_loader.refactor.impl.TheRefactor;

// Public if yo ass does unclever classloader shit like me

/**
 * If you need to use classloaders yourself, and you encounter errors related to Avoid's JIJ-ed libraries,<br/>
 * <b>don't hardcode the ifs.</b> <b><u>Use this namespace instead.</u></b>
 * <br/><br/>
 * This class contains the {@link #convert} method, used to runtimize classnames.
 * <br/><br/>
 * <b>Note:</b> You cannot implement a {@link IRefactor} yourself, because it is used even before the PreModLoader instance is initialized.<br/><br/>
 * &emsp;&emsp;&emsp;Aside, yes it would probably be possible, but it's just not worth it.<br/>
 * &emsp;&emsp;&emsp;How many Avoid mods would use this?
 * <br/><br/>
 */
@ApiStatus.Internal
public enum RefactorArtifacts {
    ;

    private static final IRefactor[] refactors
                   = new IRefactor[]{
                            new ShadowArtifacts(),
                            new OldAvoidPackages(),
                            new TheRefactor()
                   };

    public static String convert(String name) {
        for (var refactor : refactors)
            name = refactor.convert(name);

        return name;
    }

    public static String convertBytecode(String name) {
        for (var refactor : refactors)
            name = refactor.convertBytecode(name);

        return name;
    }

}
