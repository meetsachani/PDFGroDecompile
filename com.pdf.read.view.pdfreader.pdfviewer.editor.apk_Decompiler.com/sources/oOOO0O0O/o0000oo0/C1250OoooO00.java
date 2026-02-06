package oOOO0O0O.o0000Oo0;

import android.graphics.Matrix;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00000Oo.C1097OooOOoo;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OoooO00  reason: case insensitive filesystem */
public final class C1250OoooO00 {
    private Matrix androidMatrixCache;
    private final Function2<Object, Matrix, Unit> getMatrix;
    private float[] inverseMatrixCache;
    private boolean isDirty = true;
    private boolean isInverseDirty = true;
    private boolean isInverseValid = true;
    private float[] matrixCache;
    private Matrix previousAndroidMatrix;

    public C1250OoooO00(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "getMatrix");
        this.getMatrix = function2;
    }

    public final float[] HISPj7KHQ7(Object obj) {
        float[] fArr = this.inverseMatrixCache;
        if (fArr == null) {
            fArr = C1097OooOOoo.HISPj7KHQ7();
            this.inverseMatrixCache = fArr;
        }
        if (this.isInverseDirty) {
            this.isInverseValid = C4651Wja3o2vx62.OooOooO(Wja3o2vx62(obj), fArr);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArr;
        }
        return null;
    }

    public final float[] Wja3o2vx62(Object obj) {
        float[] fArr = this.matrixCache;
        if (fArr == null) {
            fArr = C1097OooOOoo.HISPj7KHQ7();
            this.matrixCache = fArr;
        }
        if (!this.isDirty) {
            return fArr;
        }
        Matrix matrix = this.androidMatrixCache;
        if (matrix == null) {
            matrix = new Matrix();
            this.androidMatrixCache = matrix;
        }
        this.getMatrix.invoke(obj, matrix);
        Matrix matrix2 = this.previousAndroidMatrix;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            C3607eyd3OXAZgV.Oooo0O0(fArr, matrix);
            this.androidMatrixCache = matrix2;
            this.previousAndroidMatrix = matrix;
        }
        this.isDirty = false;
        return fArr;
    }

    public final void eyd3OXAZgV() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }
}
