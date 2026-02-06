package oOOO0O0O.o00000OO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r {
    /* access modifiers changed from: private */
    public static final DxDJysLV5r Zero = new DxDJysLV5r(0.0f, 0.0f, 0.0f, 0.0f);
    private final float bottom;
    private final float left;
    private final float right;
    private final float top;

    public DxDJysLV5r(float f, float f2, float f3, float f4) {
        this.left = f;
        this.top = f2;
        this.right = f3;
        this.bottom = f4;
    }

    public static DxDJysLV5r eyd3OXAZgV(DxDJysLV5r dxDJysLV5r, float f, float f2) {
        float f3 = dxDJysLV5r.top;
        float f4 = dxDJysLV5r.bottom;
        dxDJysLV5r.getClass();
        return new DxDJysLV5r(f, f3, f2, f4);
    }

    public final long BsUTWEAMAI() {
        return Wja3o2vx62.BsUTWEAMAI(this.left, this.bottom);
    }

    public final float DxDJysLV5r() {
        return this.bottom;
    }

    public final DxDJysLV5r OooO(long j) {
        return new DxDJysLV5r(eyd3OXAZgV.R7N8DF4OVS(j) + this.left, eyd3OXAZgV.cWbN6pumKk(j) + this.top, eyd3OXAZgV.R7N8DF4OVS(j) + this.right, eyd3OXAZgV.cWbN6pumKk(j) + this.bottom);
    }

    public final float OooO00o() {
        return this.right;
    }

    public final float OooO0O0() {
        return this.top;
    }

    public final long OooO0OO() {
        return Wja3o2vx62.BsUTWEAMAI(this.left, this.top);
    }

    public final long OooO0Oo() {
        return Wja3o2vx62.BsUTWEAMAI(this.right, this.top);
    }

    public final DxDJysLV5r OooO0o(DxDJysLV5r dxDJysLV5r) {
        return new DxDJysLV5r(Math.max(this.left, dxDJysLV5r.left), Math.max(this.top, dxDJysLV5r.top), Math.min(this.right, dxDJysLV5r.right), Math.min(this.bottom, dxDJysLV5r.bottom));
    }

    public final float OooO0o0() {
        return this.right - this.left;
    }

    public final boolean OooO0oO(DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "other");
        return this.right > dxDJysLV5r.left && dxDJysLV5r.right > this.left && this.bottom > dxDJysLV5r.top && dxDJysLV5r.bottom > this.top;
    }

    public final DxDJysLV5r OooO0oo(float f, float f2) {
        return new DxDJysLV5r(this.left + f, this.top + f2, this.right + f, this.bottom + f2);
    }

    public final float OyIbF7L6XB() {
        return this.left;
    }

    public final long R7N8DF4OVS() {
        return Wja3o2vx62.BsUTWEAMAI(this.right, this.bottom);
    }

    public final float SJowARcXwM() {
        return this.bottom - this.top;
    }

    public final boolean Wja3o2vx62(long j) {
        return eyd3OXAZgV.R7N8DF4OVS(j) >= this.left && eyd3OXAZgV.R7N8DF4OVS(j) < this.right && eyd3OXAZgV.cWbN6pumKk(j) >= this.top && eyd3OXAZgV.cWbN6pumKk(j) < this.bottom;
    }

    public final long cWbN6pumKk() {
        return Wja3o2vx62.BsUTWEAMAI((OooO0o0() / 2.0f) + this.left, (SJowARcXwM() / 2.0f) + this.top);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DxDJysLV5r)) {
            return false;
        }
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) obj;
        return Float.valueOf(this.left).equals(Float.valueOf(dxDJysLV5r.left)) && Float.valueOf(this.top).equals(Float.valueOf(dxDJysLV5r.top)) && Float.valueOf(this.right).equals(Float.valueOf(dxDJysLV5r.right)) && Float.valueOf(this.bottom).equals(Float.valueOf(dxDJysLV5r.bottom));
    }

    public final int hashCode() {
        return Float.hashCode(this.bottom) + C0810OooO0o.HISPj7KHQ7(this.right, C0810OooO0o.HISPj7KHQ7(this.top, Float.hashCode(this.left) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + C6887OooO0oo.OoooOOo(this.left) + ", " + C6887OooO0oo.OoooOOo(this.top) + ", " + C6887OooO0oo.OoooOOo(this.right) + ", " + C6887OooO0oo.OoooOOo(this.bottom) + ')';
    }
}
