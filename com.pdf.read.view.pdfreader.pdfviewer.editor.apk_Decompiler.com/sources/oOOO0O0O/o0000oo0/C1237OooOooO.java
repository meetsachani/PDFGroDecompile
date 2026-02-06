package oOOO0O0O.o0000Oo0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOooO  reason: case insensitive filesystem */
public final class C1237OooOooO implements C1236OooOoo0 {
    private final Matrix tmpMatrix = new Matrix();
    private final int[] tmpPosition = new int[2];

    public void HISPj7KHQ7(View view, float[] fArr) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(fArr, "matrix");
        this.tmpMatrix.reset();
        view.transformMatrixToGlobal(this.tmpMatrix);
        ViewParent viewParent = view.getParent();
        while (viewParent instanceof View) {
            view = (View) viewParent;
            viewParent = view.getParent();
        }
        view.getLocationOnScreen(this.tmpPosition);
        int[] iArr = this.tmpPosition;
        int i = iArr[0];
        int i2 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.tmpPosition;
        this.tmpMatrix.postTranslate((float) (iArr2[0] - i), (float) (iArr2[1] - i2));
        C3607eyd3OXAZgV.Oooo0O0(fArr, this.tmpMatrix);
    }
}
