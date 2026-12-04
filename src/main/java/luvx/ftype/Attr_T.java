package luvx.ftype;

import luvx.Attr_I;
import luvx.Node_I;

/**
 * Type discriminator for attributes. Discriminates further through {@link #attrType()}: a markup attribute or a behavior.
 */
public final class Attr_T<I extends Attr_I<I>> implements FragType_I<I>{
    final I obj;

    public Attr_T(I obj) {
        this.obj = obj;
    }
    
    // XML has no kinds of attribute. attrType() is luvx's own split, like Frags_T: whether the attribute reaches markup.
    
    public AttrType_I<I> attrType() {
        return obj.attrType();
    }

    public I attr(){
        return obj;
    }
    
    public I obj(){
        return obj;
    }
    

}
