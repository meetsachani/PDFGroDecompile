package oOOO0O0O.Ooooo00;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOoO  reason: case insensitive filesystem */
public final class C0857OooOoO implements C0844OooOO0O {
    private final float dampingRatio;
    private final float stiffness;
    private final Object visibilityThreshold;

    public C0857OooOoO(float f, float f2, Object obj) {
        this.dampingRatio = f;
        this.stiffness = f2;
        this.visibilityThreshold = obj;
    }

    public final C0868Oooo0OO HISPj7KHQ7(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "converter");
        float f = this.dampingRatio;
        float f2 = this.stiffness;
        Object obj = this.visibilityThreshold;
        return new o000oOoO(f, f2, obj == null ? null : (C0880OyIbF7L6XB) ((C0867Oooo0O0) oooo0).Wja3o2vx62().invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0857OooOoO)) {
            return false;
        }
        C0857OooOoO oooOoO = (C0857OooOoO) obj;
        return oooOoO.dampingRatio == this.dampingRatio && oooOoO.stiffness == this.stiffness && C8255OooO0o0.OooO0o(oooOoO.visibilityThreshold, this.visibilityThreshold);
    }

    public final int hashCode() {
        Object obj = this.visibilityThreshold;
        return Float.hashCode(this.stiffness) + C0810OooO0o.HISPj7KHQ7(this.dampingRatio, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0857OooOoO(Object obj, int i) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }
}
