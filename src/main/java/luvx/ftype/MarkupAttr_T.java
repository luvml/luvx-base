package luvx.ftype;

import luvx.Attr_I;

/**
 * Type discriminator for an attribute that is written into markup ({@code name="value"}). Terminal.
 */
public final class MarkupAttr_T<I extends Attr_I<I>> implements AttrType_I<I> {
    final I obj;

    public MarkupAttr_T(I obj) {
        this.obj = obj;
    }

    public I markupAttr() {
        return obj;
    }

    @Override
    public I obj() {
        return obj;
    }
}
