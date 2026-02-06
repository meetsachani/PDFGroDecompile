package oOOO0O0O.o000oooO;

import android.view.animation.Interpolator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oooO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C1861DxDJysLV5r implements Interpolator {
    private final float mStepSize;
    private final float[] mValues;

    public C1861DxDJysLV5r(float[] fArr) {
        this.mValues = fArr;
        this.mStepSize = 1.0f / ((float) (fArr.length - 1));
    }

    public final float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.mValues;
        int min = Math.min((int) (((float) (fArr.length - 1)) * f), fArr.length - 2);
        float f2 = this.mStepSize;
        float f3 = (f - (((float) min) * f2)) / f2;
        float[] fArr2 = this.mValues;
        float f4 = fArr2[min];
        return C2371HISPj7KHQ7.Wja3o2vx62(fArr2[min + 1], f4, f3, f4);
    }
}
