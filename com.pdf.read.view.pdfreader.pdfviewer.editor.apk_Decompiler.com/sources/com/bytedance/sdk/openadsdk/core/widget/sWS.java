package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.eV.Da;

public class sWS extends Da {
    private int Eq;
    private Paint Is;
    private RectF vDE;

    public sWS(Context context) {
        this(context, (AttributeSet) null);
    }

    private void Is() {
        setTextColor(-1);
        Paint paint = new Paint();
        this.Is = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.Is.setColor(Color.parseColor("#99333333"));
        this.Is.setAntiAlias(true);
        this.Is.setStrokeWidth(0.0f);
        this.vDE = new RectF();
    }

    public void onDraw(Canvas canvas) {
        RectF rectF = this.vDE;
        float f = rectF.bottom;
        canvas.drawRoundRect(rectF, f / 2.0f, f / 2.0f, this.Is);
        canvas.translate((this.vDE.right / 2.0f) - (getPaint().measureText(getText().toString()) / 2.0f), 0.0f);
        super.onDraw(canvas);
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            this.vDE.set(0.0f, 0.0f, 0.0f, 0.0f);
            return;
        }
        int measureText = (int) getPaint().measureText("00");
        this.Eq = measureText;
        if (measuredWidth < measureText) {
            measuredWidth = measureText;
        }
        int i3 = ((measuredHeight / 2) * 2) + measuredWidth;
        setMeasuredDimension(i3, measuredHeight);
        this.vDE.set(0.0f, 0.0f, (float) i3, (float) measuredHeight);
    }

    public sWS(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public sWS(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Eq = 0;
        Is();
    }
}
