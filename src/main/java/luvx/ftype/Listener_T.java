package luvx.ftype;

import luvx.Listener_I;

/**
 * Type discriminator for a listener behavior. Terminal.
 */
public final class Listener_T<I extends Listener_I<I>> implements BehaviorType_I<I> {
    final I obj;

    public Listener_T(I obj) {
        this.obj = obj;
    }

    public I listener() {
        return obj;
    }

    @Override
    public I obj() {
        return obj;
    }
}
