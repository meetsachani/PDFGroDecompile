package oOOO0O0O.oO00O;

import java.util.AbstractSet;
import java.util.Iterator;

/* renamed from: oOOO0O0O.oO00O.OooO0OO  reason: case insensitive filesystem */
public final class C7262OooO0OO extends AbstractSet {
    private final C7272SJowARcXwM dataEntrySet;
    public final /* synthetic */ C7263OooO0Oo o0000OO0;

    public C7262OooO0OO(C7263OooO0Oo oooO0Oo) {
        this.o0000OO0 = oooO0Oo;
        this.dataEntrySet = new C7272SJowARcXwM(new C7270OyIbF7L6XB(oooO0Oo, oooO0Oo.o0000OO0.Wja3o2vx62()));
    }

    public final void clear() {
        this.o0000OO0.o0000OO.clear();
        this.dataEntrySet.clear();
    }

    public final Iterator iterator() {
        return new C7261OooO0O0(this.o0000OO0, this.dataEntrySet);
    }

    public final int size() {
        return this.dataEntrySet.size() + this.o0000OO0.o0000OO.size();
    }
}
