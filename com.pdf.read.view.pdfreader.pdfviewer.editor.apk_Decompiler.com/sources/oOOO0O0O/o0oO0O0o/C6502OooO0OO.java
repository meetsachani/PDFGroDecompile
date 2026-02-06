package oOOO0O0O.o0oo0O0o;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oo0O0o.OooO0OO  reason: case insensitive filesystem */
public final class C6502OooO0OO {
    private final int mEnd;
    private final int mStart;

    public C6502OooO0OO(int i, int i2) {
        if (i <= i2) {
            this.mStart = i;
            this.mEnd = i2;
            return;
        }
        throw new IllegalArgumentException(C5436HISPj7KHQ7.BsUTWEAMAI(i2, i, "end position (= ", ") is smaller than start position (=", ")"));
    }

    public final boolean HISPj7KHQ7(int i) {
        return i >= this.mStart && i <= this.mEnd;
    }

    public final int Wja3o2vx62() {
        return this.mEnd;
    }

    public final int eyd3OXAZgV() {
        return this.mStart;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ItemDraggableRange{mStart=");
        sb.append(this.mStart);
        sb.append(", mEnd=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.mEnd, '}');
    }
}
