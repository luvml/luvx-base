package luvx;

import luvx.ftype.Listener_T;

/** Runs code when an event happens on the element. {@link #name()} is the attribute's name, "onclick". */
public interface Listener_I<I extends Listener_I<I>> extends Behavior_I<I> {

    /** The DOM event type: "click", "input". */
    String event();

    /** Called by the live renderer with its own event object. */
    void handle(Object event);

    @Override
    default Listener_T<I> behaviorType() {
        return new Listener_T(self());
    }
}
