package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.utils.iEF;

public class eV extends FrameLayout {
    private ImageView Is;
    private AnimatorSet vDE;

    public eV(Context context) {
        super(context);
        Eq();
        EM();
    }

    private void EM() {
        this.vDE = new AnimatorSet();
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.Is, "scaleX", new float[]{1.0f, 1.5f, 1.0f, 1.0f, 1.0f});
        ofFloat.setDuration(2000);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Is, "scaleY", new float[]{1.0f, 1.5f, 1.0f, 1.0f, 1.0f});
        ofFloat2.setDuration(2000);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.vDE.playTogether(new Animator[]{ofFloat, ofFloat2});
    }

    private void Eq() {
        ImageView imageView = new ImageView(getContext());
        this.Is = imageView;
        imageView.setImageResource(iEF.EM(getContext(), "tt_white_hand"));
        int Is2 = (int) bTR.Is(getContext(), 20.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Is2, Is2);
        layoutParams.gravity = 17;
        addView(this.Is, layoutParams);
    }

    public void Is() {
        AnimatorSet animatorSet = this.vDE;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }

    public void vDE() {
        AnimatorSet animatorSet = this.vDE;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }
}
