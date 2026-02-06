package oOOO0O0O.o0Ooo000;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* renamed from: oOOO0O0O.o0Ooo000.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C5323eyd3OXAZgV implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ ViewGroup.MarginLayoutParams o0000OO;
    public final /* synthetic */ SideSheetBehavior o0000OO0;
    public final /* synthetic */ int o0000OOO;
    public final /* synthetic */ View o0000OOo;

    public /* synthetic */ C5323eyd3OXAZgV(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i, View view) {
        this.o0000OO0 = sideSheetBehavior;
        this.o0000OO = marginLayoutParams;
        this.o0000OOO = i;
        this.o0000OOo = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SideSheetBehavior.OooOOO(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, valueAnimator);
    }
}
