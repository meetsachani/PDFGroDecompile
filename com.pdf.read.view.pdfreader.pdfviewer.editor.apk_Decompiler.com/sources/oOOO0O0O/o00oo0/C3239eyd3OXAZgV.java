package oOOO0O0O.o00oo0;

import java.util.List;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00oo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3239eyd3OXAZgV implements C3237Wja3o2vx62 {
    private C3312HISPj7KHQ7 cachedCurrentKeyframe = null;
    private float cachedInterpolatedProgress = -1.0f;
    private C3312HISPj7KHQ7 currentKeyframe;
    private final List<? extends C3312HISPj7KHQ7> keyframes;

    public C3239eyd3OXAZgV(List list) {
        this.keyframes = list;
        this.currentKeyframe = HISPj7KHQ7(0.0f);
    }

    public final C3312HISPj7KHQ7 HISPj7KHQ7(float f) {
        C3312HISPj7KHQ7 hISPj7KHQ7 = (C3312HISPj7KHQ7) C3038OoooO.OooO00o(1, this.keyframes);
        if (f >= hISPj7KHQ7.DxDJysLV5r()) {
            return hISPj7KHQ7;
        }
        for (int size = this.keyframes.size() - 2; size >= 1; size--) {
            C3312HISPj7KHQ7 hISPj7KHQ72 = (C3312HISPj7KHQ7) this.keyframes.get(size);
            if (this.currentKeyframe != hISPj7KHQ72 && f >= hISPj7KHQ72.DxDJysLV5r() && f < hISPj7KHQ72.HISPj7KHQ7()) {
                return hISPj7KHQ72;
            }
        }
        return (C3312HISPj7KHQ7) this.keyframes.get(0);
    }

    public final boolean OooO0Oo(float f) {
        C3312HISPj7KHQ7 hISPj7KHQ7 = this.cachedCurrentKeyframe;
        C3312HISPj7KHQ7 hISPj7KHQ72 = this.currentKeyframe;
        if (hISPj7KHQ7 == hISPj7KHQ72 && this.cachedInterpolatedProgress == f) {
            return true;
        }
        this.cachedCurrentKeyframe = hISPj7KHQ72;
        this.cachedInterpolatedProgress = f;
        return false;
    }

    public final C3312HISPj7KHQ7 OooO0o0() {
        return this.currentKeyframe;
    }

    public final boolean OooO0oO(float f) {
        C3312HISPj7KHQ7 hISPj7KHQ7 = this.currentKeyframe;
        if (f >= hISPj7KHQ7.DxDJysLV5r() && f < hISPj7KHQ7.HISPj7KHQ7()) {
            return !this.currentKeyframe.cWbN6pumKk();
        }
        this.currentKeyframe = HISPj7KHQ7(f);
        return true;
    }

    public final float OooOO0() {
        return ((C3312HISPj7KHQ7) this.keyframes.get(0)).DxDJysLV5r();
    }

    public final float OooOOOo() {
        return ((C3312HISPj7KHQ7) C3038OoooO.OooO00o(1, this.keyframes)).HISPj7KHQ7();
    }

    public final boolean isEmpty() {
        return false;
    }
}
