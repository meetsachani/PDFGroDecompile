package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;

public class iEF extends View {
    private static int Eq = 50;
    /* access modifiers changed from: private */
    public ObjectAnimator EM;
    private Paint Is;
    /* access modifiers changed from: private */
    public int vDE;

    public iEF(Context context) {
        this(context, (AttributeSet) null);
    }

    private void Eq() {
        Paint paint = new Paint();
        this.Is = paint;
        paint.setAntiAlias(true);
        this.Is.setColor(Color.parseColor("#FFFFFFFF"));
        this.Is.setStyle(Paint.Style.STROKE);
        this.Is.setStrokeWidth(18.0f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "alpha", new float[]{1.0f, 0.0f});
        this.EM = ofFloat;
        ofFloat.setDuration(200);
    }

    public void invalidate() {
        if (hasWindowFocus()) {
            super.invalidate();
        }
    }

    public void onDraw(Canvas canvas) {
        this.Is.setShader(new LinearGradient((float) (getMeasuredWidth() / 2), 0.0f, (float) (getMeasuredWidth() / 2), (float) getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        canvas.drawCircle(((float) getMeasuredWidth()) / 2.0f, ((float) getMeasuredHeight()) / 2.0f, (float) this.vDE, this.Is);
    }

    public void vDE() {
        clearAnimation();
    }

    public iEF(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public iEF(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.vDE = 10;
        Eq();
    }

    public void Is() {
        int min = ((int) Math.min(((float) getMeasuredWidth()) / 2.0f, ((float) getMeasuredHeight()) / 2.0f)) - 18;
        Eq = min;
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{10, min});
        ofInt.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        ofInt.setDuration(800);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int unused = iEF.this.vDE = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                iEF.this.invalidate();
            }
        });
        ofInt.addListener(new Animator.AnimatorListener() {
            public void onAnimationCancel(Animator animator) {
            }

            public void onAnimationEnd(Animator animator) {
                iEF.this.EM.start();
            }

            public void onAnimationRepeat(Animator animator) {
            }

            public void onAnimationStart(Animator animator) {
                iEF.this.setVisibility(0);
                iEF.this.setAlpha(1.0f);
            }
        });
        ofInt.start();
    }
}
