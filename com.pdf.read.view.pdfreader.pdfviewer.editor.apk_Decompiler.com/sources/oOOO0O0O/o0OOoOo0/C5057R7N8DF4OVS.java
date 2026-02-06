package oOOO0O0O.o0OoOOo0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: oOOO0O0O.o0OoOOo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5057R7N8DF4OVS extends AnimatorListenerAdapter {
    private boolean cancelled;
    public final /* synthetic */ C5054OooO0o0 o0000OO;
    public final /* synthetic */ boolean o0000OO0 = false;

    public C5057R7N8DF4OVS(C5054OooO0o0 oooO0o0) {
        this.o0000OO = oooO0o0;
    }

    public final void onAnimationCancel(Animator animator) {
        this.cancelled = true;
    }

    public final void onAnimationEnd(Animator animator) {
        C5054OooO0o0 oooO0o0 = this.o0000OO;
        oooO0o0.animState = 0;
        oooO0o0.currentAnimator = null;
        if (!this.cancelled) {
            boolean z = this.o0000OO0;
            oooO0o0.OooO0OO.HISPj7KHQ7(z ? 8 : 4, z);
        }
    }

    public final void onAnimationStart(Animator animator) {
        C5054OooO0o0 oooO0o0 = this.o0000OO;
        oooO0o0.OooO0OO.HISPj7KHQ7(0, this.o0000OO0);
        oooO0o0.animState = 1;
        oooO0o0.currentAnimator = animator;
        this.cancelled = false;
    }
}
