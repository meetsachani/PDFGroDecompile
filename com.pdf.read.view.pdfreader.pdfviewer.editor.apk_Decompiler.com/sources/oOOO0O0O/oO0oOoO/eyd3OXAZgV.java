package oOOO0O0O.oo0oOOo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.example.basemodule.utils.shimmer.AutoZoomRippleButton;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV extends AnimatorListenerAdapter {
    public final /* synthetic */ AutoZoomRippleButton o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(AutoZoomRippleButton autoZoomRippleButton, int i) {
        this.o0000OO0 = i;
        this.o0000OO = autoZoomRippleButton;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(animator, "animation");
                AutoZoomRippleButton autoZoomRippleButton = this.o0000OO;
                autoZoomRippleButton.isRippleAnimating = false;
                autoZoomRippleButton.rippleRadius = 40.0f;
                autoZoomRippleButton.invalidate();
                return;
            case 1:
                C8255OooO0o0.OooOOO0(animator, "animation");
                AutoZoomRippleButton.BsUTWEAMAI(this.o0000OO);
                return;
            default:
                C8255OooO0o0.OooOOO0(animator, "animation");
                AutoZoomRippleButton autoZoomRippleButton2 = this.o0000OO;
                AutoZoomRippleButton.DxDJysLV5r(autoZoomRippleButton2);
                autoZoomRippleButton2.postDelayed(new C4875Wja3o2vx62(autoZoomRippleButton2, 1), 2000);
                return;
        }
    }
}
