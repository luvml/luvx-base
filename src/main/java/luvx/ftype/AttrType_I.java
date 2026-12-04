package luvx.ftype;

import luvx.Attr_I;

/**
 * Discriminates attributes by whether they reach markup: an ordinary name = value attribute, or a behavior
 * (listener, ref, DOM property) that exists only in a live UI. Optional, like every level below {@code fragType()}:
 * a switch on {@code fragType()} can stop at {@link Attr_T}.
 */
public sealed interface AttrType_I<I extends Attr_I<I>>
        extends TypeDiscriminator_I<I>
        permits MarkupAttr_T, Behavior_T {
}
