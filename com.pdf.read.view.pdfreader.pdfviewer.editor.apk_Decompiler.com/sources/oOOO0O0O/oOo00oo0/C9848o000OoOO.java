package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.TreeMultiset;
import com.ping.comed.collect.o0Oo0oo;

/* renamed from: oOOO0O0O.oOo00Oo0.o000OoOO  reason: case insensitive filesystem */
public final class C9848o000OoOO extends C9847o000OoO {
    public final /* synthetic */ o0Oo0oo o0000OO;
    public final /* synthetic */ TreeMultiset o0000OO0;

    public C9848o000OoOO(TreeMultiset treeMultiset, o0Oo0oo o0oo0oo) {
        this.o0000OO0 = treeMultiset;
        this.o0000OO = o0oo0oo;
    }

    public final int getCount() {
        o0Oo0oo o0oo0oo = this.o0000OO;
        int count = o0oo0oo.getCount();
        if (count != 0) {
            return count;
        }
        return this.o0000OO0.count(o0oo0oo.getElement());
    }

    public final Object getElement() {
        return this.o0000OO.getElement();
    }
}
