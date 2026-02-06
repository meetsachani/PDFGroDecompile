package com.bytedance.adsdk.vDE;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class YWK implements Interpolator {
    private final float[] Is;
    private final float[] vDE;

    public YWK(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = (int) (length / 0.002f);
        int i2 = i + 1;
        this.Is = new float[i2];
        this.vDE = new float[i2];
        float[] fArr = new float[2];
        for (int i3 = 0; i3 < i2; i3++) {
            pathMeasure.getPosTan((((float) i3) * length) / ((float) i), fArr, (float[]) null);
            this.Is[i3] = fArr[0];
            this.vDE[i3] = fArr[1];
        }
    }

    private static Path Is(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }

    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.Is.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.Is[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.Is;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.vDE[i];
        }
        float[] fArr2 = this.vDE;
        float f5 = fArr2[i];
        return C2371HISPj7KHQ7.Wja3o2vx62(fArr2[length], f5, (f - f3) / f4, f5);
    }

    public YWK(float f, float f2, float f3, float f4) {
        this(Is(f, f2, f3, f4));
    }
}
