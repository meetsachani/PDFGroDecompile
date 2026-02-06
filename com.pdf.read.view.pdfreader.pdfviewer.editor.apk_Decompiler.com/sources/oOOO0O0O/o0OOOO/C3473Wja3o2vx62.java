package oOOO0O0O.o0ooOO;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import oOOO0O0O.o00oOo0O.C3132DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0ooOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3473Wja3o2vx62 extends C3467BsUTWEAMAI {
    private final HISPj7KHQ7 painter;
    private final C3132DxDJysLV5r result;

    public C3473Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7, C3132DxDJysLV5r dxDJysLV5r) {
        this.painter = hISPj7KHQ7;
        this.result = dxDJysLV5r;
    }

    public static C3473Wja3o2vx62 Wja3o2vx62(C3473Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7) {
        C3132DxDJysLV5r dxDJysLV5r = wja3o2vx62.result;
        wja3o2vx62.getClass();
        return new C3473Wja3o2vx62(hISPj7KHQ7, dxDJysLV5r);
    }

    public final HISPj7KHQ7 HISPj7KHQ7() {
        return this.painter;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3473Wja3o2vx62)) {
            return false;
        }
        C3473Wja3o2vx62 wja3o2vx62 = (C3473Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.painter, wja3o2vx62.painter) && C8255OooO0o0.OooO0o(this.result, wja3o2vx62.result);
    }

    public final C3132DxDJysLV5r eyd3OXAZgV() {
        return this.result;
    }

    public final int hashCode() {
        HISPj7KHQ7 hISPj7KHQ7 = this.painter;
        return this.result.hashCode() + ((hISPj7KHQ7 == null ? 0 : hISPj7KHQ7.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.painter + ", result=" + this.result + ')';
    }
}
