package oOOO0O0O.oOo00Oo0;

import java.util.Iterator;

/* renamed from: oOOO0O0O.oOo00Oo0.Oooooo  reason: case insensitive filesystem */
public final class C9810Oooooo extends C9852o000OooO {
    public int o0000OO;
    public Object o0000OO0;
    public final /* synthetic */ Iterator o0000OOO;

    public C9810Oooooo(C9852o000OooO o000oooo) {
        this.o0000OOO = o000oooo;
    }

    public final boolean hasNext() {
        return this.o0000OO > 0 || this.o0000OOO.hasNext();
    }

    public final Object next() {
        if (this.o0000OO <= 0) {
            C9836o0000ooO o0000ooo = (C9836o0000ooO) this.o0000OOO.next();
            this.o0000OO0 = o0000ooo.getElement();
            this.o0000OO = o0000ooo.getCount();
        }
        this.o0000OO--;
        return this.o0000OO0;
    }
}
