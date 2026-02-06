package com.artifex.sonui.editor.a;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.ColorMatrix;
import com.artifex.sonui.editor.SlideShowConductorView;

public class e implements Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private final ValueAnimator f3946b;
    private SlideShowConductorView c;
    private ColorMatrix d = new ColorMatrix();
    private ColorMatrix e = new ColorMatrix();
    private ColorMatrix f = new ColorMatrix();
    private ColorMatrix g = new ColorMatrix();

    public e(int i, boolean z, int i2, int i3, SlideShowConductorView slideShowConductorView) {
        int i4 = 2;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        this.f3946b = ofFloat;
        ofFloat.setDuration((long) i2);
        ofFloat.setRepeatCount(i - 1);
        ofFloat.setRepeatMode(!z ? 1 : i4);
        this.a = i3;
        this.c = slideShowConductorView;
        ofFloat.addUpdateListener(this);
        ofFloat.addListener(this);
    }

    public void a() {
        this.f3946b.end();
    }

    public boolean b() {
        return this.f3946b.isStarted();
    }

    public boolean c() {
        return this.f3946b.isRunning();
    }

    public void d() {
        this.f3946b.start();
    }

    public void onAnimationCancel(Animator animator) {
    }

    public void onAnimationEnd(Animator animator) {
        this.c.concatColorAdjustmentMatrix(this.d);
        this.f3946b.removeUpdateListener(this);
        this.f3946b.removeListener(this);
    }

    public void onAnimationRepeat(Animator animator) {
    }

    public void onAnimationStart(Animator animator) {
    }

    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f2;
        this.f.reset();
        this.e.reset();
        this.g.reset();
        this.d.reset();
        int i = this.a;
        if (i == 0) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            float f3 = 1.0f - animatedFraction;
            this.f.set(new float[]{f3, 0.0f, animatedFraction, 0.0f, 0.0f, animatedFraction, f3, 0.0f, 0.0f, 0.0f, 0.0f, animatedFraction, f3, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        } else if (i == 1) {
            float animatedFraction2 = valueAnimator.getAnimatedFraction();
            float f4 = 1.0f - animatedFraction2;
            this.f.set(new float[]{f4, animatedFraction2, 0.0f, 0.0f, 0.0f, 0.0f, f4, animatedFraction2, 0.0f, 0.0f, animatedFraction2, 0.0f, f4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        } else if (i != 2) {
            if (i == 3) {
                this.e.setSaturation(1.0f - (valueAnimator.getAnimatedFraction() * 0.125f));
                f2 = 1.0f - (valueAnimator.getAnimatedFraction() * 0.25f);
            } else if (i == 4) {
                this.e.setSaturation(1.0f - (valueAnimator.getAnimatedFraction() * 0.7f));
            } else if (i == 5) {
                this.e.setSaturation((valueAnimator.getAnimatedFraction() * 0.125f) + 1.0f);
                f2 = (valueAnimator.getAnimatedFraction() * 0.25f) + 1.0f;
            }
            this.g.setScale(f2, f2, f2, 1.0f);
        } else {
            float animatedFraction3 = valueAnimator.getAnimatedFraction();
            float f5 = 1.0f - animatedFraction3;
            float f6 = animatedFraction3 * 0.5f;
            this.e.setSaturation(2.0f);
            this.f.set(new float[]{f5, f6, f6, 0.0f, 0.0f, f6, f5, f6, 0.0f, 0.0f, f6, f6, f5, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
        this.d.postConcat(this.f);
        this.d.postConcat(this.e);
        this.d.postConcat(this.g);
        this.c.applyColorAdjustmentMatrix(this.d);
        this.c.invalidate();
    }
}
