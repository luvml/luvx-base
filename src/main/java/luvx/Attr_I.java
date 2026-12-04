package luvx;

import luvx.ftype.AttrType_I;
import luvx.ftype.Attr_T;
import luvx.ftype.MarkupAttr_T;

/**
 * Interface for document attributes.
 * Unsealed to enable extensibility while maintaining type discrimination through attrType().
 */
public interface Attr_I<I extends Attr_I<I>> extends Frag_I<I> {
    
    @Override
    default Attr_T<I> fragType() { 
        return new Attr_T(self()); 
    }
    
    String name();
    String value();

    /** A markup attribute ({@link MarkupAttr_T}), unless this is a {@link Behavior_I}, which overrides it. */
    default AttrType_I<I> attrType() {
        return new MarkupAttr_T(self());
    }
}
