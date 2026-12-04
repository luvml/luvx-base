package luvx.ftype;

import luvx.Prop_I;

/**
 * Type discriminator for a prop behavior. Terminal.
 */
public final class Prop_T<I extends Prop_I<I>> implements BehaviorType_I<I> {
    final I obj;

    public Prop_T(I obj) {
        this.obj = obj;
    }

    public I prop() {
        return obj;
    }

    @Override
    public I obj() {
        return obj;
    }
}
