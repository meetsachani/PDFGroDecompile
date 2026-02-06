package oOOO0O0O.o00Oo0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooO00o {
    private final OyIbF7L6XB end;
    private final boolean handlesCrossed;
    private final OyIbF7L6XB start;

    public OooO00o(OyIbF7L6XB oyIbF7L6XB, OyIbF7L6XB oyIbF7L6XB2, boolean z) {
        this.start = oyIbF7L6XB;
        this.end = oyIbF7L6XB2;
        this.handlesCrossed = z;
    }

    public static OooO00o HISPj7KHQ7(OooO00o oooO00o, OyIbF7L6XB oyIbF7L6XB, OyIbF7L6XB oyIbF7L6XB2, int i) {
        if ((i & 1) != 0) {
            oyIbF7L6XB = oooO00o.start;
        }
        if ((i & 2) != 0) {
            oyIbF7L6XB2 = oooO00o.end;
        }
        boolean z = oooO00o.handlesCrossed;
        oooO00o.getClass();
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "start");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, TtmlNode.END);
        return new OooO00o(oyIbF7L6XB, oyIbF7L6XB2, z);
    }

    public final OooO00o BsUTWEAMAI(OooO00o oooO00o) {
        return oooO00o == null ? this : this.handlesCrossed ? HISPj7KHQ7(this, oooO00o.start, (OyIbF7L6XB) null, 6) : HISPj7KHQ7(this, (OyIbF7L6XB) null, oooO00o.end, 5);
    }

    public final OyIbF7L6XB DxDJysLV5r() {
        return this.start;
    }

    public final long R7N8DF4OVS() {
        return C8368OooOo0o.OooO0o0(this.start.Wja3o2vx62(), this.end.Wja3o2vx62());
    }

    public final OyIbF7L6XB Wja3o2vx62() {
        return this.end;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO00o)) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return C8255OooO0o0.OooO0o(this.start, oooO00o.start) && C8255OooO0o0.OooO0o(this.end, oooO00o.end) && this.handlesCrossed == oooO00o.handlesCrossed;
    }

    public final boolean eyd3OXAZgV() {
        return this.handlesCrossed;
    }

    public final int hashCode() {
        int hashCode = (this.end.hashCode() + (this.start.hashCode() * 31)) * 31;
        boolean z = this.handlesCrossed;
        if (z) {
            z = true;
        }
        return hashCode + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selection(start=");
        sb.append(this.start);
        sb.append(", end=");
        sb.append(this.end);
        sb.append(", handlesCrossed=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.handlesCrossed, ')');
    }
}
