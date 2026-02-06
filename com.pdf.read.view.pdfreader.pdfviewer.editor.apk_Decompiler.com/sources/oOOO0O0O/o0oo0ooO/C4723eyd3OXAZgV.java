package oOOO0O0O.o0Oo0oOo;

import android.opengl.Matrix;
import oOOO0O0O.o0Oo0Oo.C4648Oooo0O0;

/* renamed from: oOOO0O0O.o0Oo0oOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4723eyd3OXAZgV {
    private final float[] recenterMatrix = new float[16];
    private boolean recenterMatrixComputed;
    private final float[] rotationMatrix = new float[16];
    private final C4648Oooo0O0 rotations = new C4648Oooo0O0();

    public static void HISPj7KHQ7(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float sqrt = (float) Math.sqrt((double) ((f2 * f2) + (f * f)));
        float f3 = fArr2[10];
        fArr[0] = f3 / sqrt;
        float f4 = fArr2[8];
        fArr[2] = f4 / sqrt;
        fArr[8] = (-f4) / sqrt;
        fArr[10] = f3 / sqrt;
    }

    public final void DxDJysLV5r(float[] fArr, long j) {
        this.rotations.HISPj7KHQ7(j, fArr);
    }

    public final void Wja3o2vx62(float[] fArr, long j) {
        Object DxDJysLV5r;
        C4648Oooo0O0 oooo0O0 = this.rotations;
        synchronized (oooo0O0) {
            DxDJysLV5r = oooo0O0.DxDJysLV5r(j, true);
        }
        float[] fArr2 = (float[]) DxDJysLV5r;
        if (fArr2 != null) {
            float[] fArr3 = this.rotationMatrix;
            float f = fArr2[0];
            float f2 = -fArr2[1];
            float f3 = -fArr2[2];
            float length = Matrix.length(f, f2, f3);
            if (length != 0.0f) {
                Matrix.setRotateM(fArr3, 0, (float) Math.toDegrees((double) length), f / length, f2 / length, f3 / length);
            } else {
                Matrix.setIdentityM(fArr3, 0);
            }
            if (!this.recenterMatrixComputed) {
                HISPj7KHQ7(this.recenterMatrix, this.rotationMatrix);
                this.recenterMatrixComputed = true;
            }
            Matrix.multiplyMM(fArr, 0, this.recenterMatrix, 0, this.rotationMatrix, 0);
        }
    }

    public final void eyd3OXAZgV() {
        this.rotations.Wja3o2vx62();
        this.recenterMatrixComputed = false;
    }
}
