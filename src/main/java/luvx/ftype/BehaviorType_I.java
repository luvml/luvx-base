package luvx.ftype;

import luvx.Behavior_I;

public sealed interface BehaviorType_I<I extends Behavior_I<I>>
        extends TypeDiscriminator_I<I>
        permits Listener_T, Ref_T, Prop_T {
}
