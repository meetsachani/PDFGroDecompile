package oOOO0O0O.oOooo0o;

import androidx.navigation.cWbN6pumKk;
import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.OoooOo0.C0789OooOOoo;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOooo0o.OooO0oo  reason: case insensitive filesystem */
public final class C3494OooO0oo implements Iterator, C8271HISPj7KHQ7 {
    private int index = -1;
    public final /* synthetic */ C3486OooO o0000OO0;
    private boolean wentToNext;

    public C3494OooO0oo(C3486OooO oooO) {
        this.o0000OO0 = oooO;
    }

    public final boolean hasNext() {
        return this.index + 1 < this.o0000OO0.OooOOOO().cWbN6pumKk();
    }

    public final Object next() {
        if (hasNext()) {
            this.wentToNext = true;
            C0789OooOOoo OooOOOO = this.o0000OO0.OooOOOO();
            int i = this.index + 1;
            this.index = i;
            return (cWbN6pumKk) OooOOOO.SJowARcXwM(i);
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        if (this.wentToNext) {
            C0789OooOOoo OooOOOO = this.o0000OO0.OooOOOO();
            ((cWbN6pumKk) OooOOOO.SJowARcXwM(this.index)).OooOO0O((C3486OooO) null);
            OooOOOO.R7N8DF4OVS(this.index);
            this.index--;
            this.wentToNext = false;
            return;
        }
        throw new IllegalStateException("You must call next() before you can remove an element".toString());
    }
}
