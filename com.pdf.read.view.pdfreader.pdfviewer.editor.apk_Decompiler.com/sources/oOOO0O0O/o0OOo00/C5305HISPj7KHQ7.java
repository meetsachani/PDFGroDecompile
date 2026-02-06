package oOOO0O0O.o0Ooo00;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.material.snackbar.SnackbarContentLayout;

/* renamed from: oOOO0O0O.o0Ooo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5305HISPj7KHQ7 extends AnimatorListenerAdapter {
    public final /* synthetic */ C5308OooO0OO o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C5305HISPj7KHQ7(C5308OooO0OO oooO0OO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooO0OO;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.OooOO0();
                return;
            case 1:
                this.o0000OO.OooOO0O();
                return;
            case 2:
                this.o0000OO.OooOO0();
                return;
            default:
                this.o0000OO.OooOO0O();
                return;
        }
    }

    public void onAnimationStart(Animator animator) {
        switch (this.o0000OO0) {
            case 1:
                C5308OooO0OO oooO0OO = this.o0000OO;
                ((SnackbarContentLayout) oooO0OO.contentViewCallback).HISPj7KHQ7(oooO0OO.animationSlideDuration - oooO0OO.animationFadeInDuration, oooO0OO.animationFadeInDuration);
                return;
            case 2:
                C5308OooO0OO oooO0OO2 = this.o0000OO;
                ((SnackbarContentLayout) oooO0OO2.contentViewCallback).Wja3o2vx62(oooO0OO2.animationFadeOutDuration);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public /* synthetic */ C5305HISPj7KHQ7(C5308OooO0OO oooO0OO, int i, int i2) {
        this.o0000OO0 = i2;
        this.o0000OO = oooO0OO;
    }
}
