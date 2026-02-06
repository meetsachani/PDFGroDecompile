package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.animation.LinearInterpolator;

public class ID extends View {
    private float Da;
    private ValueAnimator EM;
    private ValueAnimator Eq;
    private float Is;
    private Animator.AnimatorListener VH;
    /* access modifiers changed from: private */
    public float bTR = 0.0f;
    private Paint eV;
    private int nO;
    private long rJU = 300;
    private float vDE;

    public ID(Context context, int i) {
        super(context);
        this.nO = i;
        Is();
    }

    public void Eq() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.Da, 0.0f});
        this.EM = ofFloat;
        ofFloat.setDuration(this.rJU);
        this.EM.setInterpolator(new LinearInterpolator());
        this.EM.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float unused = ID.this.bTR = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ID.this.invalidate();
            }
        });
        Animator.AnimatorListener animatorListener = this.VH;
        if (animatorListener != null) {
            this.EM.addListener(animatorListener);
        }
        this.EM.start();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawCircle(this.Is, this.vDE, this.bTR, this.eV);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Is = ((float) i) / 2.0f;
        this.vDE = ((float) i2) / 2.0f;
        this.Da = (float) (Math.hypot((double) i, (double) i2) / 2.0d);
    }

    public void setAnimationListener(Animator.AnimatorListener animatorListener) {
        this.VH = animatorListener;
    }

    public void vDE() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, this.Da});
        this.Eq = ofFloat;
        ofFloat.setDuration(this.rJU);
        this.Eq.setInterpolator(new LinearInterpolator());
        this.Eq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float unused = ID.this.bTR = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ID.this.invalidate();
            }
        });
        this.Eq.start();
    }

    public void Is() {
        Paint paint = new Paint(1);
        this.eV = paint;
        paint.setStyle(Paint.Style.FILL);
        this.eV.setColor(this.nO);
    }
}
