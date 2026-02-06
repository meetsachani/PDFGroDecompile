package oOOO0O0O.o0oooOoO;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.Oooo00O  reason: case insensitive filesystem */
public final /* synthetic */ class C7069Oooo00O implements Runnable {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ AppCompatImageView o0000OO0;
    public final /* synthetic */ long o0000OOO;
    public final /* synthetic */ boolean o0000OOo = true;
    public final /* synthetic */ boolean o0000Oo0 = true;

    public /* synthetic */ C7069Oooo00O(AppCompatImageView appCompatImageView, View view, long j) {
        this.o0000OO0 = appCompatImageView;
        this.o0000OO = view;
        this.o0000OOO = j;
    }

    public final void run() {
        AppCompatImageView appCompatImageView = this.o0000OO0;
        if (appCompatImageView.isAttachedToWindow()) {
            View view = this.o0000OO;
            Context context = view.getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(appCompatImageView, "translationX", new float[]{-500.0f, (((float) (appCompatImageView.getWidth() + 500)) * context.getResources().getDisplayMetrics().density) + 0.5f});
            long j = this.o0000OOO;
            ofFloat.setDuration(j);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setRepeatCount(-1);
            ofFloat.setRepeatMode(1);
            ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe("scaleX", new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.5f, 1.05f), Keyframe.ofFloat(1.0f, 1.0f)}), PropertyValuesHolder.ofKeyframe("scaleY", new Keyframe[]{Keyframe.ofFloat(0.0f, 1.0f), Keyframe.ofFloat(0.5f, 1.05f), Keyframe.ofFloat(1.0f, 1.0f)})});
            ofPropertyValuesHolder.setDuration(j);
            ofPropertyValuesHolder.setInterpolator(new OvershootInterpolator());
            ofPropertyValuesHolder.setRepeatCount(-1);
            ofPropertyValuesHolder.setRepeatMode(1);
            AnimatorSet animatorSet = new AnimatorSet();
            boolean z = this.o0000OOo;
            boolean z2 = this.o0000Oo0;
            if (z && z2) {
                animatorSet.playTogether(new Animator[]{ofFloat, ofPropertyValuesHolder});
            } else if (z) {
                animatorSet.play(ofPropertyValuesHolder);
            } else if (z2) {
                animatorSet.play(ofFloat);
            }
            animatorSet.start();
        }
    }
}
