package oOOO0O0O.o000o0O0;

import android.view.animation.Interpolator;

/* renamed from: oOOO0O0O.o000o0O0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1601R7N8DF4OVS implements Interpolator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C1601R7N8DF4OVS(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final float getInterpolation(float f) {
        switch (this.HISPj7KHQ7) {
            case 0:
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            case 1:
                return f * f * f * f * f;
            case 2:
                float f3 = f - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            case 3:
                float f4 = f - 1.0f;
                return (f4 * f4 * f4 * f4 * f4) + 1.0f;
            default:
                float f5 = f - 1.0f;
                return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }
}
