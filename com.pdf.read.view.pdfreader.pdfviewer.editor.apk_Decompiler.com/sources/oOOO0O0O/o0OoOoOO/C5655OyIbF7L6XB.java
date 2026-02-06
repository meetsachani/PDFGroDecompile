package oOOO0O0O.o0ooOOoo;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: oOOO0O0O.o0ooOOoo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5655OyIbF7L6XB extends AnimatorListenerAdapter {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ boolean o0000OO0;
    public final /* synthetic */ C5653OooO00o o0000OOO;

    public C5655OyIbF7L6XB(C5653OooO00o oooO00o, boolean z, int i) {
        this.o0000OOO = oooO00o;
        this.o0000OO0 = z;
        this.o0000OO = i;
    }

    public final void onAnimationEnd(Animator animator) {
        C5653OooO00o oooO00o = this.o0000OOO;
        oooO00o.HISPj7KHQ7.setTranslationX(0.0f);
        oooO00o.SJowARcXwM(this.o0000OO, 0.0f, this.o0000OO0);
    }
}
