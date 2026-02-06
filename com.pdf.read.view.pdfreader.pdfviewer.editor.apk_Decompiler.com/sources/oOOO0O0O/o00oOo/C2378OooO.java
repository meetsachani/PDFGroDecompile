package oOOO0O0O.o00OoO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C0372OooOO0o;

/* renamed from: oOOO0O0O.o00OoO.OooO  reason: case insensitive filesystem */
public final class C2378OooO extends AnimatorListenerAdapter {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ C0372OooOO0o o0000OO0;
    public final /* synthetic */ View o0000OOO;
    public final /* synthetic */ int o0000OOo;
    public final /* synthetic */ C2391OooOOO0 o0000Oo;
    public final /* synthetic */ ViewPropertyAnimator o0000Oo0;

    public C2378OooO(C2391OooOOO0 oooOOO0, C0372OooOO0o oooOO0o, int i, View view, int i2, ViewPropertyAnimator viewPropertyAnimator) {
        this.o0000Oo = oooOOO0;
        this.o0000OO0 = oooOO0o;
        this.o0000OO = i;
        this.o0000OOO = view;
        this.o0000OOo = i2;
        this.o0000Oo0 = viewPropertyAnimator;
    }

    public final void onAnimationCancel(Animator animator) {
        int i = this.o0000OO;
        View view = this.o0000OOO;
        if (i != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.o0000OOo != 0) {
            view.setTranslationY(0.0f);
        }
    }

    public final void onAnimationEnd(Animator animator) {
        this.o0000Oo0.setListener((Animator.AnimatorListener) null);
        C2391OooOOO0 oooOOO0 = this.o0000Oo;
        C0372OooOO0o oooOO0o = this.o0000OO0;
        oooOOO0.R7N8DF4OVS(oooOO0o);
        oooOOO0.R7N8DF4OVS.remove(oooOO0o);
        oooOOO0.OooOO0o();
    }

    public final void onAnimationStart(Animator animator) {
        this.o0000Oo.getClass();
    }
}
