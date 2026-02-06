package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.utils.iEF;

public class sWS extends FrameLayout {
    private AnimatorSet EM;
    /* access modifiers changed from: private */
    public iEF Eq;
    private Context Is;
    /* access modifiers changed from: private */
    public boolean eV = true;
    /* access modifiers changed from: private */
    public ImageView vDE;

    public sWS(@NonNull Context context) {
        super(context);
        this.Is = context;
        this.EM = new AnimatorSet();
        Eq();
        EM();
        post(new Runnable() {
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sWS.this.vDE.getLayoutParams();
                layoutParams.topMargin = (int) ((((float) sWS.this.Eq.getMeasuredHeight()) / 2.0f) - bTR.Is(sWS.this.getContext(), 5.0f));
                layoutParams.leftMargin = (int) ((((float) sWS.this.Eq.getMeasuredWidth()) / 2.0f) - bTR.Is(sWS.this.getContext(), 5.0f));
                layoutParams.bottomMargin = (int) (bTR.Is(sWS.this.getContext(), 5.0f) + (((float) (-sWS.this.Eq.getMeasuredHeight())) / 2.0f));
                layoutParams.rightMargin = (int) (bTR.Is(sWS.this.getContext(), 5.0f) + (((float) (-sWS.this.Eq.getMeasuredWidth())) / 2.0f));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                sWS.this.vDE.setLayoutParams(layoutParams);
            }
        });
    }

    private void EM() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.vDE, "scaleX", new float[]{1.0f, 0.9f});
        ofFloat.setDuration(800);
        ofFloat.setRepeatMode(2);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
                if (sWS.this.eV) {
                    sWS.this.Eq.Is();
                }
                sWS sws = sWS.this;
                boolean unused = sws.eV = !sws.eV;
            }

            public void onAnimationStart(Animator animator) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(sWS.this.vDE, "alpha", new float[]{0.0f, 1.0f});
                ofFloat.setDuration(200);
                ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                ofFloat.start();
                sWS.this.vDE.setVisibility(0);
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.vDE, "scaleY", new float[]{1.0f, 0.9f});
        ofFloat2.setDuration(800);
        ofFloat2.setRepeatMode(2);
        ofFloat2.setRepeatCount(-1);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.EM.playTogether(new Animator[]{ofFloat, ofFloat2});
    }

    private void Eq() {
        this.Eq = new iEF(this.Is);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 40.0f), (int) bTR.Is(this.Is, 40.0f));
        layoutParams.gravity = 8388627;
        addView(this.Eq, layoutParams);
        this.vDE = new ImageView(this.Is);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 62.0f), (int) bTR.Is(this.Is, 62.0f));
        layoutParams2.gravity = 16;
        this.vDE.setImageResource(iEF.EM(this.Is, "tt_splash_hand"));
        addView(this.vDE, layoutParams2);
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
