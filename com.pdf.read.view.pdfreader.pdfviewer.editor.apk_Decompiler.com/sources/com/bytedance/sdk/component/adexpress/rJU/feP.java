package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.utils.iEF;

public class feP extends FrameLayout {
    private AnimatorSet Da = new AnimatorSet();
    /* access modifiers changed from: private */
    public ImageView EM;
    /* access modifiers changed from: private */
    public ImageView Eq;
    /* access modifiers changed from: private */
    public Context Is;
    private AnimatorSet VH = new AnimatorSet();
    private AnimatorSet bTR = new AnimatorSet();
    private TextView eV;
    /* access modifiers changed from: private */
    public AnimatorSet rJU = new AnimatorSet();
    /* access modifiers changed from: private */
    public ImageView vDE;

    public feP(@NonNull Context context) {
        super(context);
        this.Is = context;
        Eq();
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    public void setGuideText(String str) {
        this.eV.setText(str);
    }

    private void EM() {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.vDE, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.Eq, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.Eq, "scaleY", new float[]{0.0f, 1.0f});
        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.EM, "alpha", new float[]{0.0f, 1.0f});
        this.Da.setDuration(300);
        this.Da.playTogether(new Animator[]{ofFloat, ofFloat2, ofFloat3, ofFloat4});
        ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.vDE, "translationX", new float[]{0.0f, bTR.Is(getContext(), 90.0f)});
        ofFloat5.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, (int) bTR.Is(getContext(), 90.0f)});
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) feP.this.EM.getLayoutParams();
                layoutParams.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                feP.this.EM.setLayoutParams(layoutParams);
            }
        });
        ofInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.Eq, "translationX", new float[]{0.0f, bTR.Is(getContext(), 90.0f)});
        ofFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.VH.setDuration(1500);
        this.VH.playTogether(new Animator[]{ofFloat5, ofInt, ofFloat6});
        ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(this.vDE, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(this.EM, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator ofFloat9 = ObjectAnimator.ofFloat(this.Eq, "alpha", new float[]{1.0f, 0.0f});
        this.bTR.setDuration(50);
        this.bTR.playTogether(new Animator[]{ofFloat7, ofFloat8, ofFloat9});
        this.rJU.playSequentially(new Animator[]{this.Da, this.VH, this.bTR});
    }

    private void Eq() {
        ImageView imageView = new ImageView(this.Is);
        this.EM = imageView;
        imageView.setBackgroundResource(iEF.EM(this.Is, "tt_splash_slide_right_bg"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, -2);
        layoutParams.gravity = 48;
        layoutParams.leftMargin = (int) bTR.Is(this.Is, 30.0f);
        addView(this.EM, layoutParams);
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView2 = new ImageView(this.Is);
        this.Eq = imageView2;
        imageView2.setImageResource(iEF.EM(this.Is, "tt_splash_slide_right_circle"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 50.0f), (int) bTR.Is(this.Is, 50.0f));
        layoutParams2.gravity = 48;
        layoutParams2.leftMargin = (int) bTR.Is(this.Is, 30.0f);
        addView(this.Eq, layoutParams2);
        ImageView imageView3 = new ImageView(this.Is);
        this.vDE = imageView3;
        imageView3.setImageResource(iEF.EM(this.Is, "tt_splash_hand2"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) bTR.Is(this.Is, 80.0f), (int) bTR.Is(this.Is, 80.0f));
        layoutParams3.gravity = 48;
        layoutParams3.leftMargin = (int) bTR.Is(this.Is, 30.0f);
        addView(this.vDE, layoutParams3);
        TextView textView = new TextView(this.Is);
        this.eV = textView;
        textView.setTextColor(-1);
        this.eV.setSingleLine();
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 80;
        addView(this.eV, layoutParams4);
        post(new Runnable() {
            public void run() {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) feP.this.vDE.getLayoutParams();
                layoutParams.topMargin = (int) ((((float) feP.this.Eq.getMeasuredHeight()) / 2.0f) - bTR.Is(feP.this.getContext(), 7.0f));
                int Is2 = (-feP.this.Eq.getMeasuredWidth()) + ((int) bTR.Is(feP.this.Is, 30.0f));
                layoutParams.leftMargin = Is2;
                layoutParams.setMarginStart(Is2);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                feP.this.vDE.setLayoutParams(layoutParams);
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) feP.this.EM.getLayoutParams();
                layoutParams2.topMargin = (int) ((((float) feP.this.Eq.getMeasuredHeight()) / 2.0f) - bTR.Is(feP.this.getContext(), 5.0f));
                layoutParams2.leftMargin = (int) ((((float) feP.this.Eq.getMeasuredWidth()) / 2.0f) + ((float) ((int) bTR.Is(feP.this.Is, 30.0f))));
                layoutParams.setMarginStart(layoutParams.leftMargin);
                layoutParams.setMarginEnd(layoutParams.rightMargin);
                feP.this.EM.setLayoutParams(layoutParams2);
            }
        });
    }

    public void Is() {
        EM();
        this.rJU.start();
        this.rJU.addListener(new AnimatorListenerAdapter() {
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                feP.this.postDelayed(new Runnable() {
                    public void run() {
                        feP.this.rJU.start();
                    }
                }, 200);
            }
        });
    }

    public void vDE() {
        try {
            AnimatorSet animatorSet = this.rJU;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.Da;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.VH;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.bTR;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable unused) {
        }
    }
}
