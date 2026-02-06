package oOOO0O0O.o0OoO0;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class DxDJysLV5r implements TypeEvaluator {
    private final float[] tempEndValues = new float[9];
    private final Matrix tempMatrix = new Matrix();
    private final float[] tempStartValues = new float[9];

    public Matrix HISPj7KHQ7(float f, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.tempStartValues);
        matrix2.getValues(this.tempEndValues);
        for (int i = 0; i < 9; i++) {
            float[] fArr = this.tempEndValues;
            float f2 = fArr[i];
            float f3 = this.tempStartValues[i];
            fArr[i] = C2371HISPj7KHQ7.Wja3o2vx62(f2, f3, f, f3);
        }
        this.tempMatrix.setValues(this.tempEndValues);
        return this.tempMatrix;
    }
}
