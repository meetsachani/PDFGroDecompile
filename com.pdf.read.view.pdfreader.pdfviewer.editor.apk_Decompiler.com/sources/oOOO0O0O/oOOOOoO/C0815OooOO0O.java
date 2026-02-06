package oOOO0O0O.OoooOoo;

import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.OooOO0O  reason: case insensitive filesystem */
public final class C0815OooOO0O {
    private final C0844OooOO0O animationSpec;
    private final float scale;
    private final long transformOrigin;

    public C0815OooOO0O(float f, long j, C0844OooOO0O oooOO0O) {
        this.scale = f;
        this.transformOrigin = j;
        this.animationSpec = oooOO0O;
    }

    public final C0844OooOO0O HISPj7KHQ7() {
        return this.animationSpec;
    }

    public final float Wja3o2vx62() {
        return this.scale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0815OooOO0O)) {
            return false;
        }
        C0815OooOO0O oooOO0O = (C0815OooOO0O) obj;
        if (!Float.valueOf(this.scale).equals(Float.valueOf(oooOO0O.scale))) {
            return false;
        }
        long j = this.transformOrigin;
        long j2 = oooOO0O.transformOrigin;
        int i = C1120OoooO0O.HISPj7KHQ7;
        return j == j2 && C8255OooO0o0.OooO0o(this.animationSpec, oooOO0O.animationSpec);
    }

    public final long eyd3OXAZgV() {
        return this.transformOrigin;
    }

    public final int hashCode() {
        long j = this.transformOrigin;
        int i = C1120OoooO0O.HISPj7KHQ7;
        return this.animationSpec.hashCode() + C0810OooO0o.DxDJysLV5r(Float.hashCode(this.scale) * 31, 31, j);
    }

    public final String toString() {
        return "Scale(scale=" + this.scale + ", transformOrigin=" + C1120OoooO0O.Wja3o2vx62(this.transformOrigin) + ", animationSpec=" + this.animationSpec + ')';
    }
}
