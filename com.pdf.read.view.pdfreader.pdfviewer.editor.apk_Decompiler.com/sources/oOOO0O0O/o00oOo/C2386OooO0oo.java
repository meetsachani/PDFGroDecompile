package oOOO0O0O.o00OoO;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.supportv1.v4.app.Wja3o2vx62;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.OooOO0.R7N8DF4OVS;
import oOOO0O0O.OooOO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.o00OoO.OooO0oo  reason: case insensitive filesystem */
public final class C2386OooO0oo extends AnimatorListenerAdapter {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0 = 2;
    public final /* synthetic */ View o0000OOO;
    public final /* synthetic */ Object o0000OOo;
    public final /* synthetic */ Object o0000Oo0;

    public C2386OooO0oo(Wja3o2vx62 wja3o2vx62, ViewGroup viewGroup, View view, cWbN6pumKk cwbn6pumkk) {
        this.o0000OO = wja3o2vx62;
        this.o0000OOo = viewGroup;
        this.o0000OOO = view;
        this.o0000Oo0 = cwbn6pumkk;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                this.o0000OOO.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                ((ViewPropertyAnimator) this.o0000OOo).setListener((Animator.AnimatorListener) null);
                this.o0000OOO.setAlpha(1.0f);
                C2391OooOOO0 oooOOO0 = (C2391OooOOO0) this.o0000Oo0;
                C0372OooOO0o oooOO0o = (C0372OooOO0o) this.o0000OO;
                oooOOO0.DxDJysLV5r(oooOO0o);
                oooOOO0.cWbN6pumKk.remove(oooOO0o);
                oooOOO0.OooOO0o();
                return;
            case 1:
                ((ViewPropertyAnimator) this.o0000OOo).setListener((Animator.AnimatorListener) null);
                C2391OooOOO0 oooOOO02 = (C2391OooOOO0) this.o0000Oo0;
                C0372OooOO0o oooOO0o2 = (C0372OooOO0o) this.o0000OO;
                oooOOO02.eyd3OXAZgV(oooOO0o2);
                oooOOO02.BsUTWEAMAI.remove(oooOO0o2);
                oooOOO02.OooOO0o();
                return;
            default:
                ViewGroup viewGroup = (ViewGroup) this.o0000OOo;
                View view = this.o0000OOO;
                viewGroup.endViewTransition(view);
                cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.o0000Oo0;
                Animator eyd3OXAZgV = cwbn6pumkk.eyd3OXAZgV();
                cwbn6pumkk.HISPj7KHQ7().Wja3o2vx62 = null;
                if (eyd3OXAZgV != null && viewGroup.indexOfChild(view) < 0) {
                    R7N8DF4OVS r7n8df4ovs = cwbn6pumkk.o0000OO;
                    ((Wja3o2vx62) this.o0000OO).Oooo0o0(cwbn6pumkk, r7n8df4ovs == null ? 0 : r7n8df4ovs.OooO00o, 0, 0, false);
                    return;
                }
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                ((C2391OooOOO0) this.o0000Oo0).getClass();
                return;
            case 1:
                ((C2391OooOOO0) this.o0000Oo0).getClass();
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public C2386OooO0oo(C2391OooOOO0 oooOOO0, C0372OooOO0o oooOO0o, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.o0000Oo0 = oooOOO0;
        this.o0000OO = oooOO0o;
        this.o0000OOo = viewPropertyAnimator;
        this.o0000OOO = view;
    }

    public C2386OooO0oo(C2391OooOOO0 oooOOO0, C0372OooOO0o oooOO0o, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.o0000Oo0 = oooOOO0;
        this.o0000OO = oooOO0o;
        this.o0000OOO = view;
        this.o0000OOo = viewPropertyAnimator;
    }
}
