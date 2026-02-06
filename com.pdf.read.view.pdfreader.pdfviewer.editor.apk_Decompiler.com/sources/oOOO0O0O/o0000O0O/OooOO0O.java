package oOOO0O0O.o0000o0O;

import androidx.compose.ui.text.style.ResolvedTextDirection;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O {
    private final float firstBaseline;
    private final float lastBaseline;
    private final OooOO0 layoutInput;
    private final R7N8DF4OVS multiParagraph;
    private final List<DxDJysLV5r> placeholderRects;
    private final long size;

    public OooOO0O(OooOO0 oooOO0, R7N8DF4OVS r7n8df4ovs, long j) {
        this.layoutInput = oooOO0;
        this.multiParagraph = r7n8df4ovs;
        this.size = j;
        this.firstBaseline = r7n8df4ovs.BsUTWEAMAI();
        this.lastBaseline = r7n8df4ovs.OyIbF7L6XB();
        this.placeholderRects = r7n8df4ovs.OooOOO();
    }

    public static int OooO0Oo(OooOO0O oooOO0O, int i) {
        return oooOO0O.multiParagraph.OooO0OO(i, false);
    }

    public final float BsUTWEAMAI() {
        return this.firstBaseline;
    }

    public final DxDJysLV5r DxDJysLV5r(int i) {
        return this.multiParagraph.eyd3OXAZgV(i);
    }

    public final OooOO0O HISPj7KHQ7(OooOO0 oooOO0, long j) {
        return new OooOO0O(oooOO0, this.multiParagraph, j);
    }

    public final int OooO(int i) {
        return this.multiParagraph.OooO0oo(i);
    }

    public final float OooO00o(int i) {
        return this.multiParagraph.OooO00o(i);
    }

    public final int OooO0O0() {
        return this.multiParagraph.OooO0O0();
    }

    public final int OooO0OO(int i, boolean z) {
        return this.multiParagraph.OooO0OO(i, z);
    }

    public final int OooO0o(float f) {
        return this.multiParagraph.OooO0o0(f);
    }

    public final int OooO0o0(int i) {
        return this.multiParagraph.OooO0Oo(i);
    }

    public final float OooO0oO(int i) {
        return this.multiParagraph.OooO0o(i);
    }

    public final float OooO0oo(int i) {
        return this.multiParagraph.OooO0oO(i);
    }

    public final float OooOO0(int i) {
        return this.multiParagraph.OooO(i);
    }

    public final R7N8DF4OVS OooOO0O() {
        return this.multiParagraph;
    }

    public final int OooOO0o(long j) {
        return this.multiParagraph.OooOO0(j);
    }

    public final cWbN6pumKk OooOOO(int i, int i2) {
        return this.multiParagraph.OooOOO0(i, i2);
    }

    public final ResolvedTextDirection OooOOO0(int i) {
        return this.multiParagraph.OooOO0O(i);
    }

    public final List OooOOOO() {
        return this.placeholderRects;
    }

    public final long OooOOOo() {
        return this.size;
    }

    public final long OooOOo0(int i) {
        return this.multiParagraph.OooOOOo(i);
    }

    public final OooOO0 OyIbF7L6XB() {
        return this.layoutInput;
    }

    public final boolean R7N8DF4OVS() {
        return ((float) ((int) (this.size >> 32))) < this.multiParagraph.OooOOOO() || this.multiParagraph.DxDJysLV5r() || ((float) ((int) (this.size & 4294967295L))) < this.multiParagraph.R7N8DF4OVS();
    }

    public final float SJowARcXwM() {
        return this.lastBaseline;
    }

    public final ResolvedTextDirection Wja3o2vx62(int i) {
        return this.multiParagraph.HISPj7KHQ7(i);
    }

    public final float cWbN6pumKk(int i, boolean z) {
        return this.multiParagraph.cWbN6pumKk(i, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooOO0O)) {
            return false;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        return C8255OooO0o0.OooO0o(this.layoutInput, oooOO0O.layoutInput) && C8255OooO0o0.OooO0o(this.multiParagraph, oooOO0O.multiParagraph) && C1488OyIbF7L6XB.Wja3o2vx62(this.size, oooOO0O.size) && this.firstBaseline == oooOO0O.firstBaseline && this.lastBaseline == oooOO0O.lastBaseline && C8255OooO0o0.OooO0o(this.placeholderRects, oooOO0O.placeholderRects);
    }

    public final DxDJysLV5r eyd3OXAZgV(int i) {
        return this.multiParagraph.Wja3o2vx62(i);
    }

    public final int hashCode() {
        return this.placeholderRects.hashCode() + C0810OooO0o.HISPj7KHQ7(this.lastBaseline, C0810OooO0o.HISPj7KHQ7(this.firstBaseline, C0810OooO0o.DxDJysLV5r((this.multiParagraph.hashCode() + (this.layoutInput.hashCode() * 31)) * 31, 31, this.size), 31), 31);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.layoutInput + ", multiParagraph=" + this.multiParagraph + ", size=" + C1488OyIbF7L6XB.eyd3OXAZgV(this.size) + ", firstBaseline=" + this.firstBaseline + ", lastBaseline=" + this.lastBaseline + ", placeholderRects=" + this.placeholderRects + ')';
    }
}
