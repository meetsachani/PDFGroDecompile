package oOOO0O0O.oO0oooOo;

import java.util.Enumeration;
import java.util.NoSuchElementException;

/* renamed from: oOOO0O0O.oO0oooOo.OooOOOO  reason: case insensitive filesystem */
public final class C8826OooOOOO implements Enumeration {
    public final /* synthetic */ C8827OooOOOo HISPj7KHQ7;
    private int pos = 0;

    public C8826OooOOOO(C8827OooOOOo oooOOOo) {
        this.HISPj7KHQ7 = oooOOOo;
    }

    public final boolean hasMoreElements() {
        return this.pos < this.HISPj7KHQ7.o0000OO0.length;
    }

    public final Object nextElement() {
        int i = this.pos;
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.HISPj7KHQ7.o0000OO0;
        if (i < cwbn6pumkkArr.length) {
            this.pos = i + 1;
            return cwbn6pumkkArr[i];
        }
        throw new NoSuchElementException();
    }
}
