package oOOO0O0O.o0OoO0;

import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import oOOO0O0O.o000oooO.C1862HISPj7KHQ7;
import oOOO0O0O.o000oooO.C1863Wja3o2vx62;
import oOOO0O0O.o000oooO.C1864eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5010HISPj7KHQ7 {
    public static final C1864eyd3OXAZgV DxDJysLV5r = new C1864eyd3OXAZgV();
    public static final LinearInterpolator HISPj7KHQ7 = new LinearInterpolator();
    public static final C1863Wja3o2vx62 Wja3o2vx62 = new C1863Wja3o2vx62();
    public static final C1862HISPj7KHQ7 eyd3OXAZgV = new C1862HISPj7KHQ7();

    static {
        new DecelerateInterpolator();
    }

    public static float HISPj7KHQ7(float f, float f2, float f3) {
        return C2371HISPj7KHQ7.Wja3o2vx62(f2, f, f3, f);
    }

    public static float Wja3o2vx62(float f, float f2, float f3, float f4, float f5) {
        return f5 <= f3 ? f : f5 >= f4 ? f2 : HISPj7KHQ7(f, f2, (f5 - f3) / (f4 - f3));
    }

    public static int eyd3OXAZgV(float f, int i, int i2) {
        return Math.round(f * ((float) (i2 - i))) + i;
    }
}
