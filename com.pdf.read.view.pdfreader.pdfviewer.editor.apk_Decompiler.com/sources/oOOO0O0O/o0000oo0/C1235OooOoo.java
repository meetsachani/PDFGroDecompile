package oOOO0O0O.o0000Oo0;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.platform.BsUTWEAMAI;
import oOOO0O0O.o00000Oo.C1097OooOOoo;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOoo  reason: case insensitive filesystem */
public final class C1235OooOoo implements C1236OooOoo0 {
    private final int[] tmpLocation = new int[2];
    private final float[] tmpMatrix = C1097OooOOoo.HISPj7KHQ7();

    public final void HISPj7KHQ7(View view, float[] fArr) {
        C8255OooO0o0.OooOOO0(view, "view");
        C8255OooO0o0.OooOOO0(fArr, "matrix");
        C1097OooOOoo.DxDJysLV5r(fArr);
        eyd3OXAZgV(view, fArr);
    }

    public final void Wja3o2vx62(float[] fArr, float f, float f2) {
        C1097OooOOoo.DxDJysLV5r(this.tmpMatrix);
        C1097OooOOoo.BsUTWEAMAI(this.tmpMatrix, f, f2);
        BsUTWEAMAI.HISPj7KHQ7(fArr, this.tmpMatrix);
    }

    public final void eyd3OXAZgV(View view, float[] fArr) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            eyd3OXAZgV((View) parent, fArr);
            Wja3o2vx62(fArr, -((float) view.getScrollX()), -((float) view.getScrollY()));
            Wja3o2vx62(fArr, (float) view.getLeft(), (float) view.getTop());
        } else {
            int[] iArr = this.tmpLocation;
            view.getLocationInWindow(iArr);
            Wja3o2vx62(fArr, -((float) view.getScrollX()), -((float) view.getScrollY()));
            Wja3o2vx62(fArr, (float) iArr[0], (float) iArr[1]);
        }
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            C3607eyd3OXAZgV.Oooo0O0(this.tmpMatrix, matrix);
            BsUTWEAMAI.HISPj7KHQ7(fArr, this.tmpMatrix);
        }
    }
}
