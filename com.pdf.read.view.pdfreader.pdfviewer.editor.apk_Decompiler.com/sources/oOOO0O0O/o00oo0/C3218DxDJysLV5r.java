package oOOO0O0O.o00oo0;

import java.util.List;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3218DxDJysLV5r implements C3237Wja3o2vx62 {
    private float cachedInterpolatedProgress = -1.0f;
    private final C3312HISPj7KHQ7 keyframe;

    public C3218DxDJysLV5r(List list) {
        this.keyframe = (C3312HISPj7KHQ7) list.get(0);
    }

    public final boolean OooO0Oo(float f) {
        if (this.cachedInterpolatedProgress == f) {
            return true;
        }
        this.cachedInterpolatedProgress = f;
        return false;
    }

    public final C3312HISPj7KHQ7 OooO0o0() {
        return this.keyframe;
    }

    public final boolean OooO0oO(float f) {
        return !this.keyframe.cWbN6pumKk();
    }

    public final float OooOO0() {
        return this.keyframe.DxDJysLV5r();
    }

    public final float OooOOOo() {
        return this.keyframe.HISPj7KHQ7();
    }

    public final boolean isEmpty() {
        return false;
    }
}
