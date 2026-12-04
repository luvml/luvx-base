package luvx;

import luvx.ftype.Ref_T;

/** Receives the element created (or kept) for this tree node, after every render. */
public interface Ref_I<I extends Ref_I<I>> extends Behavior_I<I> {

    void attach(Object liveNode);

    @Override
    default Ref_T<I> behaviorType() {
        return new Ref_T(self());
    }
}
