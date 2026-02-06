package com.bytedance.sdk.component.adexpress.rJU;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class uQ extends View {
    /* access modifiers changed from: private */
    public float EM;
    private RectF Eq;
    private Context Is;
    private boolean bTR;
    private ValueAnimator eV;
    private int rJU = 1500;
    private Paint vDE;

    public uQ(Context context) {
        super(context);
        this.Is = context;
        Paint paint = new Paint();
        this.vDE = paint;
        paint.setAntiAlias(true);
        this.vDE.setStyle(Paint.Style.STROKE);
        this.vDE.setStrokeWidth(10.0f);
        this.vDE.setColor(Color.parseColor("#80FFFFFF"));
        this.Eq = new RectF();
    }

    public void Eq() {
        this.bTR = true;
        invalidate();
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.bTR) {
            canvas.drawArc(this.Eq, 270.0f, this.EM, false, this.vDE);
        }
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(Math.min(size, size2), Math.min(size, size2));
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Eq.set(5.0f, 5.0f, (float) (i - 5), (float) (i2 - 5));
    }

    public void setDuration(int i) {
        this.rJU = i;
    }

    public void vDE() {
        ValueAnimator valueAnimator = this.eV;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    public void Is() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 360.0f});
        this.eV = ofFloat;
        ofFloat.setDuration((long) this.rJU);
        this.eV.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float unused = uQ.this.EM = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uQ.this.requestLayout();
            }
        });
        this.eV.start();
    }
}
