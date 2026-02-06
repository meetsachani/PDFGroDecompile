package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;

public class by extends rJU {
    private Runnable HO = new Runnable() {
        public void run() {
            by.this.Is();
        }
    };
    ObjectAnimator Is;
    private boolean feP = false;
    ObjectAnimator vDE;
    private int ySz = 0;

    public by(Context context, DynamicRootView dynamicRootView, Da da) {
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
        postDelayed(this.HO, 2500);
    }

    public void vDE() {
        removeCallbacks(this.HO);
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
        final View view;
        View view2;
        final View childAt = getChildAt(this.ySz);
        int i = this.ySz;
        if (i == 0) {
            this.feP = false;
        }
        boolean z = i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.ySz + 1)).getChildCount() <= 0;
        if (this.vZ.nO().eV().Is() || !z) {
            if (z) {
                view2 = getChildAt((this.ySz + 2) % getChildCount());
            } else {
                view2 = getChildAt((this.ySz + 1) % getChildCount());
            }
            this.Is = ObjectAnimator.ofFloat(childAt, "translationY", new float[]{0.0f, (float) ((-(getChildAt(this.ySz).getHeight() + this.Da)) / 2)});
            if (z) {
                this.ySz++;
            }
            view = view2;
        } else {
            this.feP = true;
            view = getChildAt(this.ySz - 1);
            this.Is = ObjectAnimator.ofFloat(childAt, "translationY", new float[]{0.0f, (float) ((getChildAt(this.ySz).getHeight() + this.Da) / 2)});
        }
        this.Is.setInterpolator(new LinearInterpolator());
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
        if (this.feP) {
            this.vDE = ObjectAnimator.ofFloat(view, "translationY", new float[]{(float) ((-(view.getHeight() + this.Da)) / 2), 0.0f});
        } else {
            this.vDE = ObjectAnimator.ofFloat(view, "translationY", new float[]{(float) ((view.getHeight() + this.Da) / 2), 0.0f});
        }
        this.vDE.setInterpolator(new LinearInterpolator());
        this.vDE.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                view.setVisibility(0);
            }
        });
        this.Is.setDuration(500);
        this.vDE.setDuration(500);
        this.Is.start();
        this.vDE.start();
        if (this.feP) {
            this.ySz--;
        } else {
            int i2 = this.ySz + 1;
            this.ySz = i2;
            this.ySz = i2 % getChildCount();
        }
        postDelayed(this.HO, 3000);
    }
}
