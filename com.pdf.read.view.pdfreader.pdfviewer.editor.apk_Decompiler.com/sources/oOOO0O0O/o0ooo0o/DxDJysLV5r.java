package oOOO0O0O.o0OOO0o;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public abstract class DxDJysLV5r implements Iterator, C8271HISPj7KHQ7 {
    private boolean hasNext = true;
    private final OooO[] path;
    private int pathLastIndex;

    public DxDJysLV5r(C3458OooO0oo oooO0oo, OooO[] oooOArr) {
        this.path = oooOArr;
        oooOArr[0].OooO0OO(oooO0oo.OooO00o(), oooO0oo.cWbN6pumKk() * 2, 0);
        this.pathLastIndex = 0;
        DxDJysLV5r();
    }

    public final OooO[] BsUTWEAMAI() {
        return this.path;
    }

    public final void DxDJysLV5r() {
        if (!this.path[this.pathLastIndex].cWbN6pumKk()) {
            for (int i = this.pathLastIndex; -1 < i; i--) {
                int R7N8DF4OVS = R7N8DF4OVS(i);
                if (R7N8DF4OVS == -1 && this.path[i].SJowARcXwM()) {
                    this.path[i].OooO0O0();
                    R7N8DF4OVS = R7N8DF4OVS(i);
                }
                if (R7N8DF4OVS != -1) {
                    this.pathLastIndex = R7N8DF4OVS;
                    return;
                }
                if (i > 0) {
                    this.path[i - 1].OooO0O0();
                }
                this.path[i].OooO0OO(C3458OooO0oo.EMPTY.OooO00o(), 0, 0);
            }
            this.hasNext = false;
        }
    }

    public final Object HISPj7KHQ7() {
        if (this.hasNext) {
            return this.path[this.pathLastIndex].HISPj7KHQ7();
        }
        throw new NoSuchElementException();
    }

    public final int R7N8DF4OVS(int i) {
        if (this.path[i].cWbN6pumKk()) {
            return i;
        }
        if (!this.path[i].SJowARcXwM()) {
            return -1;
        }
        C3458OooO0oo DxDJysLV5r = this.path[i].DxDJysLV5r();
        if (i == 6) {
            this.path[i + 1].OooO0OO(DxDJysLV5r.OooO00o(), DxDJysLV5r.OooO00o().length, 0);
        } else {
            this.path[i + 1].OooO0OO(DxDJysLV5r.OooO00o(), DxDJysLV5r.cWbN6pumKk() * 2, 0);
        }
        return R7N8DF4OVS(i + 1);
    }

    public final void cWbN6pumKk(int i) {
        this.pathLastIndex = i;
    }

    public final boolean hasNext() {
        return this.hasNext;
    }

    public Object next() {
        if (this.hasNext) {
            Object next = this.path[this.pathLastIndex].next();
            DxDJysLV5r();
            return next;
        }
        throw new NoSuchElementException();
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
