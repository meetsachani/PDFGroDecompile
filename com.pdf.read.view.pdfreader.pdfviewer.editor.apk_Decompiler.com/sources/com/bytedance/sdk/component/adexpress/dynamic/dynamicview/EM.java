package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;

public class EM extends rJU {
    ObjectAnimator Is;
    private Runnable feP = new Runnable() {
        public void run() {
            EM.this.Is();
        }
    };
    ObjectAnimator vDE;
    private int ySz = 0;

    public EM(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.Da - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.feP, 2500);
    }

    public void vDE() {
        removeCallbacks(this.feP);
        ObjectAnimator objectAnimator = this.Is;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.Is.cancel();
        }
        ObjectAnimator objectAnimator2 = this.vDE;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.vDE.cancel();
        }
        super.vDE();
    }

    /* access modifiers changed from: private */
    public void Is() {
        final View childAt = getChildAt(this.ySz);
        final View childAt2 = getChildAt((this.ySz + 1) % getChildCount());
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, "translationY", new float[]{0.0f, (float) ((-(getChildAt(this.ySz).getHeight() + this.Da)) / 2)});
        this.Is = ofFloat;
        ofFloat.setInterpolator(new LinearInterpolator());
        this.Is.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                childAt.setVisibility(8);
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", new float[]{(float) ((childAt2.getHeight() + this.Da) / 2), 0.0f});
        this.vDE = ofFloat2;
        ofFloat2.setInterpolator(new LinearInterpolator());
        this.vDE.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                childAt2.setVisibility(0);
            }
        });
        this.Is.setDuration(500);
        this.vDE.setDuration(500);
        this.Is.start();
        this.vDE.start();
        int i = this.ySz + 1;
        this.ySz = i;
        this.ySz = i % getChildCount();
        postDelayed(this.feP, 2000);
    }
}
