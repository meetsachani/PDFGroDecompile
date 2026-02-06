package oOOO0O0O.o00OoO;

import android.animation.ValueAnimator;
import androidx.recyclerview.widget.DxDJysLV5r;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.textfield.TextInputLayout;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.SmartRefreshLayout;
import oOOO0O0O.o0o0OOO.C6284eyd3OXAZgV;
import oOOO0O0O.oO0OOoO0.C7883eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OoO.OooOo  reason: case insensitive filesystem */
public final class C2397OooOo implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C2397OooOo(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.o0000OO0) {
            case 0:
                int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.o0000OO;
                dxDJysLV5r.HISPj7KHQ7.setAlpha(floatValue);
                dxDJysLV5r.Wja3o2vx62.setAlpha(floatValue);
                dxDJysLV5r.SJowARcXwM();
                return;
            case 1:
                ((C2412Oooo00O) this.o0000OO).HISPj7KHQ7(valueAnimator.getAnimatedFraction());
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.o0000OO;
                if (bottomSheetBehavior.materialShapeDrawable != null) {
                    bottomSheetBehavior.materialShapeDrawable.OooOo0O(floatValue2);
                    return;
                }
                return;
            case 3:
                ((C6284eyd3OXAZgV) this.o0000OO).invalidateSelf();
                return;
            case 4:
                ((TextInputLayout) this.o0000OO).o0000OOo.OooOOo0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                ((C7883eyd3OXAZgV) this.o0000OO).invalidateSelf();
                return;
            default:
                SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) this.o0000OO;
                if (smartRefreshLayout.o00O00O != null) {
                    smartRefreshLayout.o000ooo.OooOO0O(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
                    return;
                }
                return;
        }
    }
}
