package oOOO0O0O.oO00O;

import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.o0Ooo0oO.C5377OooOOOO;

/* renamed from: oOOO0O0O.oO00O.OooOO0  reason: case insensitive filesystem */
public final class C7268OooOO0 implements Iterator {
    public final int o0000OO;
    public int o0000OO0 = 0;
    public final /* synthetic */ C5377OooOOOO o0000OOO;

    public C7268OooOO0(C5377OooOOOO oooOOOO) {
        this.o0000OOO = oooOOOO;
        this.o0000OO = Array.getLength(oooOOOO.o0000OO);
    }

    public final boolean hasNext() {
        return this.o0000OO0 < this.o0000OO;
    }

    public final Object next() {
        if (hasNext()) {
            Object obj = this.o0000OOO.o0000OO;
            int i = this.o0000OO0;
            this.o0000OO0 = i + 1;
            return Array.get(obj, i);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
