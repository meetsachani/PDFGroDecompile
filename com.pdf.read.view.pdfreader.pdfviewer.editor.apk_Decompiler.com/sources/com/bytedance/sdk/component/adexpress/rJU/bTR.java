package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Eq.Is;

public class bTR extends HO {
    private AnimatorSet Eq = new AnimatorSet();
    private TextView Is;
    private View vDE;

    public bTR(Context context) {
        super(context);
        vDE(context);
    }

    private void EM() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.vDE, "translationY", new float[]{0.0f, com.bytedance.sdk.component.adexpress.EM.bTR.Is(getContext(), -3.0f)});
        ofFloat.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat.setDuration(1000);
        ofFloat.setRepeatCount(-1);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.vDE, "alpha", new float[]{1.0f, 0.8f});
        ofFloat2.setDuration(1000);
        ofFloat2.setInterpolator(new CycleInterpolator(1.0f));
        ofFloat2.setRepeatCount(-1);
        this.Eq.playTogether(new Animator[]{ofFloat, ofFloat2});
        this.Eq.setDuration(1000);
        this.Eq.start();
    }

    private void vDE(Context context) {
        View Is2 = Is.Is(context);
        this.vDE = Is2;
        addView(Is2);
        setClipChildren(false);
        this.Is = (TextView) findViewById(2097610748);
    }

    public void Is(Context context) {
    }

    public void setButtonText(String str) {
        if (this.Is != null && !TextUtils.isEmpty(str)) {
            this.Is.setText(str);
        }
    }

    public void Is() {
        EM();
    }

    public void vDE() {
        this.Eq.cancel();
    }
}
