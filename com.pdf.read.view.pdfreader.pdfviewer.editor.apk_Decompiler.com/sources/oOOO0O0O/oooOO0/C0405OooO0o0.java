package oOOO0O0O.OooOO0;

import android.supportv1.v4.app.Wja3o2vx62;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* renamed from: oOOO0O0O.OooOO0.OooO0o0  reason: case insensitive filesystem */
public final class C0405OooO0o0 extends C0407OooO0oo {
    public final /* synthetic */ ViewGroup o0000OO;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;
    public final /* synthetic */ cWbN6pumKk o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0405OooO0o0(Wja3o2vx62 wja3o2vx62, Animation.AnimationListener animationListener, ViewGroup viewGroup, cWbN6pumKk cwbn6pumkk) {
        super(animationListener);
        this.o0000OO0 = wja3o2vx62;
        this.o0000OO = viewGroup;
        this.o0000OOO = cwbn6pumkk;
    }

    public final void onAnimationEnd(Animation animation) {
        super.onAnimationEnd(animation);
        this.o0000OO.post(new C0404OooO0Oo((Object) this, 1));
    }
}
