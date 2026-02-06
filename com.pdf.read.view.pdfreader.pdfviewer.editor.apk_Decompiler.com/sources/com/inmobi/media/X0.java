package com.inmobi.media;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class X0 extends Animation {
    public final float a = 90.0f;

    /* renamed from: b  reason: collision with root package name */
    public final float f4438b;
    public final float c;
    public final boolean d;
    public Camera e;

    public X0(float f, float f2) {
        this.f4438b = f;
        this.c = f2;
        this.d = true;
    }

    public final void applyTransformation(float f, Transformation transformation) {
        C8255OooO0o0.OooOOO0(transformation, "t");
        float Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(this.a, 0.0f, f, 0.0f);
        float f2 = this.f4438b;
        float f3 = this.c;
        Camera camera = this.e;
        Matrix matrix = transformation.getMatrix();
        if (camera != null) {
            camera.save();
            if (this.d) {
                camera.translate(0.0f, 0.0f, f * 0.0f);
            } else {
                camera.translate(0.0f, 0.0f, (1.0f - f) * 0.0f);
            }
            camera.rotateY(Wja3o2vx62);
            camera.getMatrix(matrix);
            camera.restore();
        }
        matrix.preTranslate(-f2, -f3);
        matrix.postTranslate(f2, f3);
    }

    public final void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
        this.e = new Camera();
    }
}
