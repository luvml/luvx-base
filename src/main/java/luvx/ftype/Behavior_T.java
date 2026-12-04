package luvx.ftype;

import luvx.Behavior_I;

/**
 * Type discriminator for a behavior: an attribute with no markup. Discriminates further through {@link #behaviorType()}.
 */
public final class Behavior_T<I extends Behavior_I<I>> implements AttrType_I<I> {
    final I obj;

    public Behavior_T(I obj) {
        this.obj = obj;
    }

    public BehaviorType_I<I> behaviorType() {
        return obj.behaviorType();
    }

    public I behavior() {
        return obj;
    }

    @Override
    public I obj() {
        return obj;
    }
}
