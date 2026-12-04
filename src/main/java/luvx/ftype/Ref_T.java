package luvx.ftype;

import luvx.Ref_I;

/**
 * Type discriminator for a ref behavior. Terminal.
 */
public final class Ref_T<I extends Ref_I<I>> implements BehaviorType_I<I> {
    final I obj;

    public Ref_T(I obj) {
        this.obj = obj;
    }

    public I ref() {
        return obj;
    }

    @Override
    public I obj() {
        return obj;
    }
}
