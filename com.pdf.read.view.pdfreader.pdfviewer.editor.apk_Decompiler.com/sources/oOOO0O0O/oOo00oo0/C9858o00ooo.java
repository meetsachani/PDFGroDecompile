package oOOO0O0O.oOo00Oo0;

import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oOo00Oo0.o00ooo  reason: case insensitive filesystem */
public final class C9858o00ooo extends C9852o000OooO {
    public final /* synthetic */ Object o0000OO;
    public boolean o0000OO0;

    public C9858o00ooo(Object obj) {
        this.o0000OO = obj;
    }

    public final boolean hasNext() {
        return !this.o0000OO0;
    }

    public final Object next() {
        if (!this.o0000OO0) {
            this.o0000OO0 = true;
            return this.o0000OO;
        }
        throw new NoSuchElementException();
    }
}
