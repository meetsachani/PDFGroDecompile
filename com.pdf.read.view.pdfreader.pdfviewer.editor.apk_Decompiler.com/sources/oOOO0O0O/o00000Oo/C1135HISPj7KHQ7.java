package oOOO0O0O.o00000oO;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1087DxDJysLV5r;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o00000Oo.OooOOO0;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o00000oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1135HISPj7KHQ7 extends HISPj7KHQ7 {
    private float alpha;
    private C1093OooOO0o colorFilter;
    private int filterQuality = OooOOO0.Low;
    private final C1096OooOOo0 image;
    private final long size;
    private final long srcOffset;
    private final long srcSize;

    public C1135HISPj7KHQ7(C1096OooOOo0 oooOOo0, long j, long j2) {
        int i;
        int i2;
        this.image = oooOOo0;
        this.srcOffset = j;
        this.srcSize = j2;
        int i3 = C1492cWbN6pumKk.HISPj7KHQ7;
        if (((int) (j >> 32)) >= 0 && ((int) (j & 4294967295L)) >= 0 && (i = (int) (j2 >> 32)) >= 0 && (i2 = (int) (j2 & 4294967295L)) >= 0) {
            C1087DxDJysLV5r dxDJysLV5r = (C1087DxDJysLV5r) oooOOo0;
            if (i <= dxDJysLV5r.DxDJysLV5r() && i2 <= dxDJysLV5r.eyd3OXAZgV()) {
                this.size = j2;
                this.alpha = 1.0f;
                return;
            }
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public final void BsUTWEAMAI(C1093OooOO0o oooOO0o) {
        this.colorFilter = oooOO0o;
    }

    public final void OooO00o(int i) {
        this.filterQuality = i;
    }

    public final void OyIbF7L6XB(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        C1286SJowARcXwM.OooOo0(sJowARcXwM, this.image, this.srcOffset, this.srcSize, C9591OooOO0o.eyd3OXAZgV(C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM())), C8275HISPj7KHQ7.OoooOO0(R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM()))), this.alpha, this.colorFilter, this.filterQuality, 328);
    }

    public final long SJowARcXwM() {
        return C9591OooOO0o.Oooo0oo(this.size);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1135HISPj7KHQ7)) {
            return false;
        }
        C1135HISPj7KHQ7 hISPj7KHQ7 = (C1135HISPj7KHQ7) obj;
        if (!C8255OooO0o0.OooO0o(this.image, hISPj7KHQ7.image)) {
            return false;
        }
        long j = this.srcOffset;
        long j2 = hISPj7KHQ7.srcOffset;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        return j == j2 && C1488OyIbF7L6XB.Wja3o2vx62(this.srcSize, hISPj7KHQ7.srcSize) && OooOOO0.eyd3OXAZgV(this.filterQuality, hISPj7KHQ7.filterQuality);
    }

    public final void eyd3OXAZgV(float f) {
        this.alpha = f;
    }

    public final int hashCode() {
        long j = this.srcOffset;
        int i = C1492cWbN6pumKk.HISPj7KHQ7;
        return Integer.hashCode(this.filterQuality) + C0810OooO0o.DxDJysLV5r(C0810OooO0o.DxDJysLV5r(this.image.hashCode() * 31, 31, j), 31, this.srcSize);
    }

    public final String toString() {
        return "BitmapPainter(image=" + this.image + ", srcOffset=" + C1492cWbN6pumKk.eyd3OXAZgV(this.srcOffset) + ", srcSize=" + C1488OyIbF7L6XB.eyd3OXAZgV(this.srcSize) + ", filterQuality=" + OooOOO0.DxDJysLV5r(this.filterQuality) + ')';
    }
}
