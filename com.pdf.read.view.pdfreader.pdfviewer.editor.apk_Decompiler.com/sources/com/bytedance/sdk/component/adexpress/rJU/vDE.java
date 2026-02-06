package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.iEF;

public class vDE extends FrameLayout {
    private int Da;
    private View EM;
    /* access modifiers changed from: private */
    public boolean Eq = false;
    /* access modifiers changed from: private */
    public AnimatorSet Is = new AnimatorSet();
    private int VH;
    private ImageView bTR;
    private View eV;
    private Context nO;
    private View rJU;
    /* access modifiers changed from: private */
    public ObjectAnimator vDE;

    public vDE(Context context, int i, int i2) {
        super(context);
        this.Da = i;
        this.VH = i2;
        this.nO = context;
        Eq();
        EM();
    }

    private void EM() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.EM, "scaleX", new float[]{1.0f, 2.0f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.EM, "scaleY", new float[]{1.0f, 2.0f, 1.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.eV, "scaleX", new float[]{1.0f, 2.5f, 1.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.eV, "scaleY", new float[]{1.0f, 2.5f, 1.0f});
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.rJU, "scaleX", new float[]{1.0f, 1.5f, 1.0f});
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.rJU, "scaleY", new float[]{1.0f, 1.5f, 1.0f});
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.bTR, "rotation", new float[]{0.0f, -20.0f, 0.0f});
        this.vDE = ofFloat7;
        ofFloat7.setDuration(1000);
        this.Is.setDuration(1500);
        this.Is.setInterpolator(new AccelerateDecelerateInterpolator());
        this.Is.play(ofFloat).with(ofFloat2).with(ofFloat3).with(ofFloat4).with(ofFloat5).with(ofFloat6);
        this.Is.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
                boolean unused = vDE.this.Eq = true;
            }

            public void onAnimationEnd(Animator animator) {
                if (!vDE.this.Eq) {
                    vDE.this.vDE.start();
                    vDE.this.Is.start();
                }
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
            }
        });
    }

    private void Eq() {
        View view = new View(this.nO);
        this.EM = view;
        view.setBackground(Is("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (((double) this.Da) * 0.45d), (int) (((double) this.VH) * 0.45d));
        layoutParams.gravity = 17;
        this.EM.setLayoutParams(layoutParams);
        addView(this.EM);
        View view2 = new View(this.nO);
        this.eV = view2;
        view2.setBackground(Is("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) this.Da) * 0.25d), (int) (((double) this.VH) * 0.25d));
        layoutParams2.gravity = 17;
        this.eV.setLayoutParams(layoutParams2);
        addView(this.eV);
        View view3 = new View(this.nO);
        this.rJU = view3;
        view3.setBackground(Is("#807BBEFF", "#FF7BBEFF"));
        int i = this.Da;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) i) * 0.25d), (int) (((double) i) * 0.25d));
        layoutParams3.gravity = 17;
        this.rJU.setLayoutParams(layoutParams3);
        addView(this.rJU);
        ImageView imageView = new ImageView(this.nO);
        this.bTR = imageView;
        imageView.setImageResource(iEF.EM(getContext(), "tt_blue_hand"));
        this.bTR.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (((double) this.Da) * 0.62d), (int) (((double) this.VH) * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.bTR.setLayoutParams(layoutParams4);
        addView(this.bTR);
    }

    public void vDE() {
        this.Eq = true;
        ObjectAnimator objectAnimator = this.vDE;
        if (objectAnimator != null && this.Is != null) {
            objectAnimator.cancel();
            this.Is.cancel();
        }
    }

    private GradientDrawable Is(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    public void Is() {
        this.Eq = false;
        ObjectAnimator objectAnimator = this.vDE;
        if (objectAnimator != null && this.Is != null) {
            objectAnimator.start();
            this.Is.start();
        }
    }
}
