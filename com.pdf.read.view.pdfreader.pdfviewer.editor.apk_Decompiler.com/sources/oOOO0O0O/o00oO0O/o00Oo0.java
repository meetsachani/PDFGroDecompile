package oOOO0O0O.o00oO0o;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

public final class o00Oo0 implements Iterable, C8271HISPj7KHQ7 {
    private final int group;
    private final o00O0O table;
    private final int version;

    public o00Oo0(o00O0O o00o0o, int i, int i2) {
        this.table = o00o0o;
        this.group = i;
        this.version = i2;
    }

    public final Iterator iterator() {
        if (this.table.OooO() == this.version) {
            this.table.OooOOOo(this.group);
            o00O0O o00o0o = this.table;
            int i = this.group;
            return new C3022OooOoO(o00o0o, i + 1, o00Ooo.eyd3OXAZgV(this.group, o00o0o.OooO0Oo()) + i);
        }
        throw new ConcurrentModificationException();
    }
}
