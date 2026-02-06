package oOOO0O0O.o0ooOO;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3137OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0ooOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3468DxDJysLV5r extends C3467BsUTWEAMAI {
    private final HISPj7KHQ7 painter;
    private final C3137OooO0oO result;

    public C3468DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, C3137OooO0oO oooO0oO) {
        this.painter = hISPj7KHQ7;
        this.result = oooO0oO;
    }

    public final HISPj7KHQ7 HISPj7KHQ7() {
        return this.painter;
    }

    public final C3137OooO0oO Wja3o2vx62() {
        return this.result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3468DxDJysLV5r)) {
            return false;
        }
        C3468DxDJysLV5r dxDJysLV5r = (C3468DxDJysLV5r) obj;
        return C8255OooO0o0.OooO0o(this.painter, dxDJysLV5r.painter) && C8255OooO0o0.OooO0o(this.result, dxDJysLV5r.result);
    }

    public final int hashCode() {
        return this.result.hashCode() + (this.painter.hashCode() * 31);
    }

    public final String toString() {
        return "Success(painter=" + this.painter + ", result=" + this.result + ')';
    }
}
