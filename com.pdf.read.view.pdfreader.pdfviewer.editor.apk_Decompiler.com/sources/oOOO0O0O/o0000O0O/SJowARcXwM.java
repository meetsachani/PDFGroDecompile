package oOOO0O0O.o0000o0O;

import androidx.compose.ui.text.platform.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class SJowARcXwM {
    private float bottom;
    private final int endIndex;
    private int endLineIndex;
    private final cWbN6pumKk paragraph;
    private final int startIndex;
    private int startLineIndex;
    private float top;

    public SJowARcXwM(HISPj7KHQ7 hISPj7KHQ7, int i, int i2, int i3, int i4, float f, float f2) {
        this.paragraph = hISPj7KHQ7;
        this.startIndex = i;
        this.endIndex = i2;
        this.startLineIndex = i3;
        this.endLineIndex = i4;
        this.top = f;
        this.bottom = f2;
    }

    public final cWbN6pumKk BsUTWEAMAI() {
        return this.paragraph;
    }

    public final int DxDJysLV5r() {
        return this.endIndex - this.startIndex;
    }

    public final float HISPj7KHQ7() {
        return this.bottom;
    }

    public final float OooO(float f) {
        return f - this.top;
    }

    public final void OooO00o(cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.OooOO0o(Wja3o2vx62.BsUTWEAMAI(0.0f, this.top));
    }

    public final long OooO0O0(long j) {
        int i = OooOOO0.HISPj7KHQ7;
        int i2 = this.startIndex;
        return C8368OooOo0o.OooO0o0(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final int OooO0OO(int i) {
        return i + this.startIndex;
    }

    public final int OooO0Oo(int i) {
        return i + this.startLineIndex;
    }

    public final long OooO0o(long j) {
        return Wja3o2vx62.BsUTWEAMAI(eyd3OXAZgV.R7N8DF4OVS(j), eyd3OXAZgV.cWbN6pumKk(j) - this.top);
    }

    public final float OooO0o0(float f) {
        return f + this.top;
    }

    public final int OooO0oO(int i) {
        return C6676OooO0o.OoooO00(i, this.startIndex, this.endIndex) - this.startIndex;
    }

    public final int OooO0oo(int i) {
        return i - this.startLineIndex;
    }

    public final DxDJysLV5r OyIbF7L6XB(DxDJysLV5r dxDJysLV5r) {
        return dxDJysLV5r.OooO(Wja3o2vx62.BsUTWEAMAI(0.0f, this.top));
    }

    public final int R7N8DF4OVS() {
        return this.startIndex;
    }

    public final float SJowARcXwM() {
        return this.top;
    }

    public final int Wja3o2vx62() {
        return this.endIndex;
    }

    public final int cWbN6pumKk() {
        return this.startLineIndex;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SJowARcXwM)) {
            return false;
        }
        SJowARcXwM sJowARcXwM = (SJowARcXwM) obj;
        return C8255OooO0o0.OooO0o(this.paragraph, sJowARcXwM.paragraph) && this.startIndex == sJowARcXwM.startIndex && this.endIndex == sJowARcXwM.endIndex && this.startLineIndex == sJowARcXwM.startLineIndex && this.endLineIndex == sJowARcXwM.endLineIndex && Float.valueOf(this.top).equals(Float.valueOf(sJowARcXwM.top)) && Float.valueOf(this.bottom).equals(Float.valueOf(sJowARcXwM.bottom));
    }

    public final int eyd3OXAZgV() {
        return this.endLineIndex;
    }

    public final int hashCode() {
        return Float.hashCode(this.bottom) + C0810OooO0o.HISPj7KHQ7(this.top, C0810OooO0o.Wja3o2vx62(this.endLineIndex, C0810OooO0o.Wja3o2vx62(this.startLineIndex, C0810OooO0o.Wja3o2vx62(this.endIndex, C0810OooO0o.Wja3o2vx62(this.startIndex, this.paragraph.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.paragraph);
        sb.append(", startIndex=");
        sb.append(this.startIndex);
        sb.append(", endIndex=");
        sb.append(this.endIndex);
        sb.append(", startLineIndex=");
        sb.append(this.startLineIndex);
        sb.append(", endLineIndex=");
        sb.append(this.endLineIndex);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", bottom=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.bottom, ')');
    }
}
