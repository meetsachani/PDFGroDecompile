package oOOO0O0O.o00Ooo;

import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;

/* renamed from: oOOO0O0O.o00Ooo.o0OoOo0  reason: case insensitive filesystem */
public final class C2614o0OoOo0 {
    private final float left;
    private final float width;

    public C2614o0OoOo0(float f, float f2) {
        this.left = f;
        this.width = f2;
    }

    public final float HISPj7KHQ7() {
        return this.left;
    }

    public final float Wja3o2vx62() {
        return this.left + this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2614o0OoOo0)) {
            return false;
        }
        C2614o0OoOo0 o0oooo0 = (C2614o0OoOo0) obj;
        return C1482DxDJysLV5r.eyd3OXAZgV(this.left, o0oooo0.left) && C1482DxDJysLV5r.eyd3OXAZgV(this.width, o0oooo0.width);
    }

    public final float eyd3OXAZgV() {
        return this.width;
    }

    public final int hashCode() {
        return Float.hashCode(this.width) + (Float.hashCode(this.left) * 31);
    }

    public final String toString() {
        return "TabPosition(left=" + C1482DxDJysLV5r.DxDJysLV5r(this.left) + ", right=" + C1482DxDJysLV5r.DxDJysLV5r(Wja3o2vx62()) + ", width=" + C1482DxDJysLV5r.DxDJysLV5r(this.width) + ')';
    }
}
