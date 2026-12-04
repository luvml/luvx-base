package luvx;

import luvx.ftype.Prop_T;

/** A DOM property set on the live element, for state that has no attribute (indeterminate, muted). */
public interface Prop_I<I extends Prop_I<I>> extends Behavior_I<I> {

    String property();

    /** A String, Boolean or Number. */
    Object propertyValue();

    @Override
    default Prop_T<I> behaviorType() {
        return new Prop_T(self());
    }
}
