package oOOO0O0O.OooooOo;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOoo0  reason: case insensitive filesystem */
public final class C0975OooOoo0 {
    private C0959OooOOO crossAxisAlignment = null;
    private boolean fill = true;
    private float weight = 0.0f;

    public final void BsUTWEAMAI(boolean z) {
        this.fill = z;
    }

    public final void DxDJysLV5r(C0959OooOOO oooOOO) {
        this.crossAxisAlignment = oooOOO;
    }

    public final C0959OooOOO HISPj7KHQ7() {
        return this.crossAxisAlignment;
    }

    public final void R7N8DF4OVS(float f) {
        this.weight = f;
    }

    public final boolean Wja3o2vx62() {
        return this.fill;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0975OooOoo0)) {
            return false;
        }
        C0975OooOoo0 oooOoo0 = (C0975OooOoo0) obj;
        return Float.valueOf(this.weight).equals(Float.valueOf(oooOoo0.weight)) && this.fill == oooOoo0.fill && C8255OooO0o0.OooO0o(this.crossAxisAlignment, oooOoo0.crossAxisAlignment);
    }

    public final float eyd3OXAZgV() {
        return this.weight;
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.weight) * 31;
        boolean z = this.fill;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        C0959OooOOO oooOOO = this.crossAxisAlignment;
        return i + (oooOOO == null ? 0 : oooOOO.hashCode());
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.weight + ", fill=" + this.fill + ", crossAxisAlignment=" + this.crossAxisAlignment + ')';
    }
}
