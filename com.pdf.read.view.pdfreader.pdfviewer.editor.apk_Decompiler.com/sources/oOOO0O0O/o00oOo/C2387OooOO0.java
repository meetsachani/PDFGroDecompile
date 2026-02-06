package oOOO0O0O.o00OoO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C0372OooOO0o;

/* renamed from: oOOO0O0O.o00OoO.OooOO0  reason: case insensitive filesystem */
public final class C2387OooOO0 extends AnimatorListenerAdapter {
    public final /* synthetic */ C2388OooOO0O o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ViewPropertyAnimator o0000OOO;
    public final /* synthetic */ View o0000OOo;
    public final /* synthetic */ C2391OooOOO0 o0000Oo0;

    public /* synthetic */ C2387OooOO0(C2391OooOOO0 oooOOO0, C2388OooOO0O oooOO0O, ViewPropertyAnimator viewPropertyAnimator, View view, int i) {
        this.o0000OO0 = i;
        this.o0000Oo0 = oooOOO0;
        this.o0000OO = oooOO0O;
        this.o0000OOO = viewPropertyAnimator;
        this.o0000OOo = view;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OOO.setListener((Animator.AnimatorListener) null);
                View view = this.o0000OOo;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C2388OooOO0O oooOO0O = this.o0000OO;
                C0372OooOO0o oooOO0o = oooOO0O.HISPj7KHQ7;
                C2391OooOOO0 oooOOO0 = this.o0000Oo0;
                oooOOO0.DxDJysLV5r(oooOO0o);
                oooOOO0.SJowARcXwM.remove(oooOO0O.HISPj7KHQ7);
                oooOOO0.OooOO0o();
                return;
            default:
                this.o0000OOO.setListener((Animator.AnimatorListener) null);
                View view2 = this.o0000OOo;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C2388OooOO0O oooOO0O2 = this.o0000OO;
                C0372OooOO0o oooOO0o2 = oooOO0O2.Wja3o2vx62;
                C2391OooOOO0 oooOOO02 = this.o0000Oo0;
                oooOOO02.DxDJysLV5r(oooOO0o2);
                oooOOO02.SJowARcXwM.remove(oooOO0O2.Wja3o2vx62);
                oooOOO02.OooOO0o();
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C0372OooOO0o oooOO0o = this.o0000OO.HISPj7KHQ7;
                this.o0000Oo0.getClass();
                return;
            default:
                C0372OooOO0o oooOO0o2 = this.o0000OO.Wja3o2vx62;
                this.o0000Oo0.getClass();
                return;
        }
    }
}
