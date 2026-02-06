package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.utils.iEF;

public class YWK extends FrameLayout {
    private AnimatorSet EM;
    /* access modifiers changed from: private */
    public iEF Eq;
    /* access modifiers changed from: private */
    public Context Is;
    /* access modifiers changed from: private */
    public boolean eV = true;
    private TextView rJU;
    /* access modifiers changed from: private */
    public ImageView vDE;

    public YWK(@NonNull Context context) {
        super(context);
        this.Is = context;
        this.EM = new AnimatorSet();
        Eq();
        EM();
        post(new Runnable() {
            public void run() {
                int Is2 = (int) bTR.Is(YWK.this.Is, 50.0f);
                int Is3 = (int) bTR.Is(YWK.this.Is, 50.0f);
                if (YWK.this.Eq.getMeasuredHeight() > 0) {
                    Is2 = YWK.this.Eq.getMeasuredHeight();
                }
                if (YWK.this.Eq.getMeasuredWidth() > 0) {
                    Is3 = YWK.this.Eq.getMeasuredWidth();
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) YWK.this.vDE.getLayoutParams();
                layoutParams.topMargin = ((int) ((((float) Is2) / 2.0f) - bTR.Is(YWK.this.getContext(), 5.0f))) + ((int) bTR.Is(YWK.this.Is, 40.0f));
                layoutParams.leftMargin = ((int) ((((float) Is3) / 2.0f) - bTR.Is(YWK.this.getContext(), 5.0f))) + ((int) bTR.Is(YWK.this.Is, 20.0f));
                layoutParams.bottomMargin = (int) (bTR.Is(YWK.this.getContext(), 5.0f) + (((float) (-Is2)) / 2.0f));
                layoutParams.rightMargin = (int) (bTR.Is(YWK.this.getContext(), 5.0f) + (((float) (-Is3)) / 2.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                YWK.this.vDE.setLayoutParams(layoutParams);
            }
        });
    }

    public void setGuideText(String str) {
        this.rJU.setVisibility(0);
        this.rJU.setText(str);
    }

    public void setGuideTextColor(int i) {
        this.rJU.setTextColor(i);
    }

    private void EM() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.vDE, "scaleX", new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        ofFloat.setDuration(600);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
                if (YWK.this.eV) {
                    YWK.this.Eq.Is();
                }
                YWK ywk = YWK.this;
                boolean unused = ywk.eV = !ywk.eV;
            }

            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(YWK.this.vDE, "alpha", new float[]{0.0f, 1.0f});
                ofFloat.setDuration(200);
                ofFloat.setInterpolator(new LinearInterpolator());
                ofFloat.start();
                YWK.this.vDE.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.vDE, "scaleY", new float[]{1.0f, 1.0f, 1.0f, 0.9f});
        ofFloat2.setDuration(600);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        this.EM.playTogether(new Animator[]{ofFloat, ofFloat2});
    }

    private void Eq() {
        this.Eq = new iEF(this.Is);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 50.0f), (int) bTR.Is(this.Is, 50.0f));
        layoutParams.gravity = 8388659;
        layoutParams.topMargin = (int) bTR.Is(this.Is, 40.0f);
        int Is2 = (int) bTR.Is(this.Is, 20.0f);
        layoutParams.leftMargin = Is2;
        layoutParams.setMarginStart(Is2);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        addView(this.Eq, layoutParams);
        this.vDE = new ImageView(this.Is);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 78.0f), (int) bTR.Is(this.Is, 78.0f));
        this.vDE.setImageResource(iEF.EM(this.Is, "tt_splash_hand"));
        addView(this.vDE, layoutParams2);
        TextView textView = new TextView(this.Is);
        this.rJU = textView;
        textView.setTextColor(-1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = (int) bTR.Is(this.Is, 10.0f);
        addView(this.rJU, layoutParams3);
        this.rJU.setVisibility(8);
    }

    public void vDE() {
        AnimatorSet animatorSet = this.EM;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        iEF ief = this.Eq;
        if (ief != null) {
            ief.vDE();
        }
        ImageView imageView = this.vDE;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }

    public void Is() {
        this.EM.start();
    }
}
