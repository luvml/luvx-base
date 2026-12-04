package luvx;

import luvx.ftype.*;

/**
 * An attribute with no markup: it exists only once the tree runs as a live UI. Three kinds: {@link Listener_I},
 * {@link Ref_I}, {@link Prop_I}, told apart through {@link #behaviorType()}.
 * <p>
 * It is an attribute so that it goes wherever attributes go, element functions that take only attributes
 * included: {@code input(id("q"), oninput(e -> ...))}. {@code fragType()} gives {@link Attr_T} for it as for any
 * attribute; {@code attrType()} then tells it from a markup attribute ({@link Behavior_T} or {@link MarkupAttr_T}).
 * Elements keep behaviors apart from their name -> value attributes ({@link Element_I#behaviors()}), so every
 * renderer that writes markup (HTML, XHTML, docx, Vue templates) leaves them out without knowing they exist.
 * <p>
 * Unsealed to enable extensibility while maintaining type discrimination through behaviorType().
 */
public interface Behavior_I<I extends Behavior_I<I>> extends Attr_I<I> {

    BehaviorType_I<I> behaviorType();

    @Override
    default Behavior_T<I> attrType() {
        return new Behavior_T(self());
    }

    /** There is no markup, so there is no value to write. */
    @Override
    default String value() {
        return "";
    }
}
