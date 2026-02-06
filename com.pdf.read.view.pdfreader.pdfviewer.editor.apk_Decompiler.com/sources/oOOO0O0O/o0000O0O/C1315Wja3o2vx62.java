package oOOO0O0O.o0000o0o;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0000o0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1315Wja3o2vx62 {
    private final int end;
    private final boolean isRtl;
    private final int start;

    public C1315Wja3o2vx62(int i, int i2, boolean z) {
        this.start = i;
        this.end = i2;
        this.isRtl = z;
    }

    public final int HISPj7KHQ7() {
        return this.end;
    }

    public final int Wja3o2vx62() {
        return this.start;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1315Wja3o2vx62)) {
            return false;
        }
        C1315Wja3o2vx62 wja3o2vx62 = (C1315Wja3o2vx62) obj;
        return this.start == wja3o2vx62.start && this.end == wja3o2vx62.end && this.isRtl == wja3o2vx62.isRtl;
    }

    public final boolean eyd3OXAZgV() {
        return this.isRtl;
    }

    public final int hashCode() {
        int Wja3o2vx62 = C0810OooO0o.Wja3o2vx62(this.end, Integer.hashCode(this.start) * 31, 31);
        boolean z = this.isRtl;
        if (z) {
            z = true;
        }
        return Wja3o2vx62 + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BidiRun(start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", isRtl=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.isRtl, ')');
    }
}
