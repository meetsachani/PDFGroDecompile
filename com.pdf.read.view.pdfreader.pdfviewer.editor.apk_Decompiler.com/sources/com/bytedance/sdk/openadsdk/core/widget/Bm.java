package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import com.bytedance.sdk.openadsdk.core.eV.EM;

public class Bm extends EM {
    private Paint Is;
    private RectF vDE;

    public Bm(Context context) {
        super(context);
        Is();
    }

    private void Is() {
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
        canvas.drawRoundRect(rectF, rectF.right / 2.0f, rectF.bottom / 2.0f, this.Is);
        super.onDraw(canvas);
    }

    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.vDE.right != ((float) getMeasuredWidth()) || this.vDE.bottom != ((float) getMeasuredHeight())) {
            this.vDE.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
        }
    }
}
