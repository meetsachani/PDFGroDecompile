package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;

public class Eq extends rJU {
    private Runnable HO = new Runnable() {
        public void run() {
            Eq.this.Is();
        }
    };
    ObjectAnimator Is;
    private boolean feP = false;
    ObjectAnimator vDE;
    private int ySz = 0;

    public Eq(Context context, DynamicRootView dynamicRootView, Da da) {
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
        final View childAt = getChildAt(this.ySz);
        if (childAt != null) {
            int i = this.ySz;
            if (i == 0) {
                this.feP = false;
            }
            if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.ySz + 1)).getChildCount() <= 0) {
                this.feP = true;
                view = getChildAt(this.ySz - 1);
                this.Is = ObjectAnimator.ofFloat(childAt, "translationX", new float[]{0.0f, (float) ((getChildAt(this.ySz).getWidth() + this.bTR) / 2)});
            } else {
                view = getChildAt(this.ySz + 1);
                this.Is = ObjectAnimator.ofFloat(childAt, "translationX", new float[]{0.0f, (float) ((-(getChildAt(this.ySz).getWidth() + this.bTR)) / 2)});
            }
            if (view != null) {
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
                    this.vDE = ObjectAnimator.ofFloat(view, "translationX", new float[]{(float) ((-(view.getWidth() + this.bTR)) / 2), 0.0f});
                } else {
                    this.vDE = ObjectAnimator.ofFloat(view, "translationX", new float[]{(float) ((view.getWidth() + this.bTR) / 2), 0.0f});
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
                    this.ySz++;
                }
                postDelayed(this.HO, 2000);
            }
        }
    }
}
