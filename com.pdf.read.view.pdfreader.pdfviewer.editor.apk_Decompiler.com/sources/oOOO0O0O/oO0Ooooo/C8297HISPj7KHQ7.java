package oOOO0O0O.oO0oOOoO;

import java.util.Iterator;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOoO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8297HISPj7KHQ7 implements Iterable, C8271HISPj7KHQ7 {
    private final char first;
    private final char last;
    private final int step = 1;

    public C8297HISPj7KHQ7(char c, char c2) {
        this.first = c;
        this.last = (char) SJowARcXwM.OooOOOo(c, c2, 1);
    }

    public final char DxDJysLV5r() {
        return this.last;
    }

    public final char HISPj7KHQ7() {
        return this.first;
    }

    public final Iterator iterator() {
        return new C8303Wja3o2vx62(this.first, this.last, this.step);
    }
}
