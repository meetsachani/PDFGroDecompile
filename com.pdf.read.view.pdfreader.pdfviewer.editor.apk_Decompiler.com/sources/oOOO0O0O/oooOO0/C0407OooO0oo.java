package oOOO0O0O.OooOO0;

import android.view.animation.Animation;

/* renamed from: oOOO0O0O.OooOO0.OooO0oo  reason: case insensitive filesystem */
public abstract class C0407OooO0oo implements Animation.AnimationListener {
    private final Animation.AnimationListener mWrapped;

    public C0407OooO0oo(Animation.AnimationListener animationListener) {
        this.mWrapped = animationListener;
    }

    public void onAnimationEnd(Animation animation) {
        Animation.AnimationListener animationListener = this.mWrapped;
        if (animationListener != null) {
            animationListener.onAnimationEnd(animation);
        }
    }

    public final void onAnimationRepeat(Animation animation) {
        Animation.AnimationListener animationListener = this.mWrapped;
        if (animationListener != null) {
            animationListener.onAnimationRepeat(animation);
        }
    }

    public final void onAnimationStart(Animation animation) {
        Animation.AnimationListener animationListener = this.mWrapped;
        if (animationListener != null) {
            animationListener.onAnimationStart(animation);
        }
    }
}
