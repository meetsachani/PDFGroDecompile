package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class PLq extends View {
    private float Eq;
    private final Paint Is;
    private float vDE;

    public PLq(Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#8A8A8A"));
        Paint paint = new Paint();
        this.Is = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.Eq;
        if (f > 0.0f) {
            float f2 = this.vDE;
            canvas.drawLine(0.0f, f2, f, f2, this.Is);
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = (float) i2;
        this.vDE = (1.0f * f) / 2.0f;
        this.Is.setStrokeWidth(f);
    }

    public void setProgress(float f) {
        this.Eq = ((float) getWidth()) * f;
        invalidate();
    }
}
