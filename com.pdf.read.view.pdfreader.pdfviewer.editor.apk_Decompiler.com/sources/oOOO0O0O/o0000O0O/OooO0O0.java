package oOOO0O0O.o0000o0O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000O0o.OooO0OO;
import oOOO0O0O.o000O0o.OyIbF7L6XB;
import oOOO0O0O.o000O0o.R7N8DF4OVS;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1484OooO00o;
import oOOO0O0O.o000Ooo.C1485OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 {
    private final long lineHeight;
    private final R7N8DF4OVS lineHeightStyle;
    private final C1299OooO0Oo platformStyle;
    private final cWbN6pumKk textAlign;
    private final OyIbF7L6XB textDirection;
    private final OooO0OO textIndent;

    public OooO0O0(cWbN6pumKk cwbn6pumkk, OyIbF7L6XB oyIbF7L6XB, long j, OooO0OO oooO0OO, C1299OooO0Oo oooO0Oo, R7N8DF4OVS r7n8df4ovs) {
        this.textAlign = cwbn6pumkk;
        this.textDirection = oyIbF7L6XB;
        this.lineHeight = j;
        this.textIndent = oooO0OO;
        this.platformStyle = oooO0Oo;
        this.lineHeightStyle = r7n8df4ovs;
        if (!C1484OooO00o.Wja3o2vx62(j, C1484OooO00o.Unspecified) && C1484OooO00o.DxDJysLV5r(j) < 0.0f) {
            throw new IllegalStateException(("lineHeight can't be negative (" + C1484OooO00o.DxDJysLV5r(j) + ')').toString());
        }
    }

    public static OooO0O0 HISPj7KHQ7(OooO0O0 oooO0O0, OyIbF7L6XB oyIbF7L6XB) {
        return new OooO0O0(oooO0O0.textAlign, oyIbF7L6XB, oooO0O0.lineHeight, oooO0O0.textIndent, oooO0O0.platformStyle, oooO0O0.lineHeightStyle);
    }

    public final cWbN6pumKk BsUTWEAMAI() {
        return this.textAlign;
    }

    public final C1299OooO0Oo DxDJysLV5r() {
        return this.platformStyle;
    }

    public final OyIbF7L6XB R7N8DF4OVS() {
        return this.textDirection;
    }

    public final OooO0O0 SJowARcXwM(OooO0O0 oooO0O0) {
        if (oooO0O0 == null) {
            return this;
        }
        long j = C1485OooO0O0.DxDJysLV5r(oooO0O0.lineHeight) ? this.lineHeight : oooO0O0.lineHeight;
        OooO0OO oooO0OO = oooO0O0.textIndent;
        if (oooO0OO == null) {
            oooO0OO = this.textIndent;
        }
        OooO0OO oooO0OO2 = oooO0OO;
        cWbN6pumKk cwbn6pumkk = oooO0O0.textAlign;
        if (cwbn6pumkk == null) {
            cwbn6pumkk = this.textAlign;
        }
        cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        OyIbF7L6XB oyIbF7L6XB = oooO0O0.textDirection;
        if (oyIbF7L6XB == null) {
            oyIbF7L6XB = this.textDirection;
        }
        OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        C1299OooO0Oo oooO0Oo = oooO0O0.platformStyle;
        C1299OooO0Oo oooO0Oo2 = this.platformStyle;
        C1299OooO0Oo oooO0Oo3 = (oooO0Oo2 != null && oooO0Oo == null) ? oooO0Oo2 : oooO0Oo;
        R7N8DF4OVS r7n8df4ovs = oooO0O0.lineHeightStyle;
        if (r7n8df4ovs == null) {
            r7n8df4ovs = this.lineHeightStyle;
        }
        return new OooO0O0(cwbn6pumkk2, oyIbF7L6XB2, j, oooO0OO2, oooO0Oo3, r7n8df4ovs);
    }

    public final long Wja3o2vx62() {
        return this.lineHeight;
    }

    public final OooO0OO cWbN6pumKk() {
        return this.textIndent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return C8255OooO0o0.OooO0o(this.textAlign, oooO0O0.textAlign) && C8255OooO0o0.OooO0o(this.textDirection, oooO0O0.textDirection) && C1484OooO00o.Wja3o2vx62(this.lineHeight, oooO0O0.lineHeight) && C8255OooO0o0.OooO0o(this.textIndent, oooO0O0.textIndent) && C8255OooO0o0.OooO0o(this.platformStyle, oooO0O0.platformStyle) && C8255OooO0o0.OooO0o(this.lineHeightStyle, oooO0O0.lineHeightStyle);
    }

    public final R7N8DF4OVS eyd3OXAZgV() {
        return this.lineHeightStyle;
    }

    public final int hashCode() {
        cWbN6pumKk cwbn6pumkk = this.textAlign;
        int i = 0;
        int hashCode = (cwbn6pumkk != null ? Integer.hashCode(cwbn6pumkk.SJowARcXwM()) : 0) * 31;
        OyIbF7L6XB oyIbF7L6XB = this.textDirection;
        int hashCode2 = oyIbF7L6XB != null ? Integer.hashCode(oyIbF7L6XB.cWbN6pumKk()) : 0;
        long j = this.lineHeight;
        int i2 = C1484OooO00o.HISPj7KHQ7;
        int DxDJysLV5r = C0810OooO0o.DxDJysLV5r((hashCode + hashCode2) * 31, 31, j);
        OooO0OO oooO0OO = this.textIndent;
        int hashCode3 = (DxDJysLV5r + (oooO0OO != null ? oooO0OO.hashCode() : 0)) * 31;
        C1299OooO0Oo oooO0Oo = this.platformStyle;
        int hashCode4 = (hashCode3 + (oooO0Oo != null ? oooO0Oo.hashCode() : 0)) * 31;
        R7N8DF4OVS r7n8df4ovs = this.lineHeightStyle;
        if (r7n8df4ovs != null) {
            i = r7n8df4ovs.hashCode();
        }
        return hashCode4 + i;
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + this.textAlign + ", textDirection=" + this.textDirection + ", lineHeight=" + C1484OooO00o.BsUTWEAMAI(this.lineHeight) + ", textIndent=" + this.textIndent + ", platformStyle=" + this.platformStyle + ", lineHeightStyle=" + this.lineHeightStyle + ')';
    }
}
