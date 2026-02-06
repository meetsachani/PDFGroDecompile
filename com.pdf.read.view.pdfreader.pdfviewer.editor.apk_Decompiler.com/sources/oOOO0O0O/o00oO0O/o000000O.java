package oOOO0O0O.o00oO0o;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class o000000O implements Iterator, C8271HISPj7KHQ7 {
    private final C3026OooOoo0 group;
    private int index;
    private final int parent;
    private final C3063o000000o path;
    private final o00O0O table;
    private final int version;

    public o000000O(o00O0O o00o0o, int i, C3026OooOoo0 oooOoo0, C3063o000000o o000000o) {
        this.table = o00o0o;
        this.parent = i;
        this.path = o000000o;
        this.version = o00o0o.OooO();
    }

    public final boolean hasNext() {
        ArrayList eyd3OXAZgV = this.group.eyd3OXAZgV();
        return eyd3OXAZgV != null && this.index < eyd3OXAZgV.size();
    }

    public final Object next() {
        Object obj;
        ArrayList eyd3OXAZgV = this.group.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            int i = this.index;
            this.index = i + 1;
            obj = eyd3OXAZgV.get(i);
        } else {
            obj = null;
        }
        if (obj instanceof C3060Wja3o2vx62) {
            return new o00Oo0(this.table, ((C3060Wja3o2vx62) obj).HISPj7KHQ7(), this.version);
        }
        if (obj instanceof C3026OooOoo0) {
            return new o00000(this.table, this.parent, (C3026OooOoo0) obj, new C3054Oooooo0(this.path, this.index - 1));
        }
        C3000OooO0O0.BsUTWEAMAI("Unexpected group information structure");
        throw null;
    }

    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
