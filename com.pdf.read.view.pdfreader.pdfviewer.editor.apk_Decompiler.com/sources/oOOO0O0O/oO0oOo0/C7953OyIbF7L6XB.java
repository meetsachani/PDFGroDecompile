package oOOO0O0O.oO0OoO0;

import java.util.Iterator;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoO0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C7953OyIbF7L6XB implements C7898Wja3o2vx62 {
    public final Iterator o0000OO;
    public final C7781OooO o0000OO0;
    public volatile boolean o0000OOO;
    public boolean o0000OOo;
    public boolean o0000Oo;
    public boolean o0000Oo0;

    public C7953OyIbF7L6XB(C7781OooO oooO, Iterator it2) {
        this.o0000OO0 = oooO;
        this.o0000OO = it2;
    }

    public final void clear() {
        this.o0000Oo0 = true;
    }

    public final void dispose() {
        this.o0000OOO = true;
    }

    public final boolean isDisposed() {
        return this.o0000OOO;
    }

    public final boolean isEmpty() {
        return this.o0000Oo0;
    }

    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called");
    }

    public final Object poll() {
        if (this.o0000Oo0) {
            return null;
        }
        boolean z = this.o0000Oo;
        Iterator it2 = this.o0000OO;
        if (!z) {
            this.o0000Oo = true;
        } else if (!it2.hasNext()) {
            this.o0000Oo0 = true;
            return null;
        }
        Object next = it2.next();
        C7880Wja3o2vx62.Wja3o2vx62(next, "The iterator returned a null value");
        return next;
    }

    public final int requestFusion(int i) {
        if ((i & 1) == 0) {
            return 0;
        }
        this.o0000OOo = true;
        return 1;
    }
}
