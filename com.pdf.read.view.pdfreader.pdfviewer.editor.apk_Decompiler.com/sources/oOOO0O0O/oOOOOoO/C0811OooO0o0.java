package oOOO0O0O.OoooOoo;

import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.OooO0o0  reason: case insensitive filesystem */
public final class C0811OooO0o0 {
    private final float alpha;
    private final C0844OooOO0O animationSpec;

    public C0811OooO0o0(float f, C0844OooOO0O oooOO0O) {
        this.alpha = f;
        this.animationSpec = oooOO0O;
    }

    public final float HISPj7KHQ7() {
        return this.alpha;
    }

    public final C0844OooOO0O Wja3o2vx62() {
        return this.animationSpec;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0811OooO0o0)) {
            return false;
        }
        C0811OooO0o0 oooO0o0 = (C0811OooO0o0) obj;
        return Float.valueOf(this.alpha).equals(Float.valueOf(oooO0o0.alpha)) && C8255OooO0o0.OooO0o(this.animationSpec, oooO0o0.animationSpec);
    }

    public final int hashCode() {
        return this.animationSpec.hashCode() + (Float.hashCode(this.alpha) * 31);
    }

    public final String toString() {
        return "Fade(alpha=" + this.alpha + ", animationSpec=" + this.animationSpec + ')';
    }
}
