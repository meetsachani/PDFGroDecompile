package oOOO0O0O.OooOo0;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.OooOo0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C0447OyIbF7L6XB implements Iterator {
    public int o0000OO;
    public boolean o0000OO0 = false;
    public final int o0000OOO;
    public int o0000OOo;
    public final /* synthetic */ C0442OooO0Oo o0000Oo0;

    public C0447OyIbF7L6XB(C0442OooO0Oo oooO0Oo, int i) {
        this.o0000Oo0 = oooO0Oo;
        this.o0000OOO = i;
        this.o0000OOo = oooO0Oo.DxDJysLV5r();
    }

    public final boolean hasNext() {
        return this.o0000OO < this.o0000OOo;
    }

    public final Object next() {
        if (hasNext()) {
            Object Wja3o2vx62 = this.o0000Oo0.Wja3o2vx62(this.o0000OO, this.o0000OOO);
            this.o0000OO++;
            this.o0000OO0 = true;
            return Wja3o2vx62;
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.o0000OO0) {
            int i = this.o0000OO - 1;
            this.o0000OO = i;
            this.o0000OOo--;
            this.o0000OO0 = false;
            this.o0000Oo0.SJowARcXwM(i);
            return;
        }
        throw new IllegalStateException();
    }
}
