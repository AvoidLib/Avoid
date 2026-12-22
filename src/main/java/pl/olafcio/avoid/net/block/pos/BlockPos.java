package pl.olafcio.avoid.net.block.pos;

import pl.olafcio.avoid.annotations.refactor.NeverRemoval;
import pl.olafcio.avoid.net.world.vect3.IVect3;
import pl.olafcio.avoid.net.world.vect3.Vect3;

/**
 * A block position.
 * <br/><br/>
 * This, compared to the other position objects, is made of XYZ integers.<br/>
 * Pretty much a 3-integer struct.
 */
@NeverRemoval
public record BlockPos(int x, int y, int z) {
    public IVect3 toVect3() {
        return new Vect3(x, y, z);
    }
}
