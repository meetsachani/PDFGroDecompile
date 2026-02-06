package com.bytedance.sdk.component.adexpress.rJU;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class VH extends View {
    private int Da;
    private Paint EM;
    private final RectF Eq = new RectF();
    private int Is;
    private Paint bTR;
    private Paint eV;
    private int rJU;
    private int vDE;

    public VH(Context context) {
        super(context);
        Is();
    }

    private void Is() {
        Paint paint = new Paint();
        this.EM = paint;
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.bTR = paint2;
        paint2.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.eV = paint3;
        paint3.setAntiAlias(true);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = this.Eq;
        int i = this.rJU;
        canvas.drawRoundRect(rectF, (float) i, (float) i, this.eV);
        RectF rectF2 = this.Eq;
        int i2 = this.rJU;
        canvas.drawRoundRect(rectF2, (float) i2, (float) i2, this.EM);
        int i3 = this.Is;
        int i4 = this.vDE;
        Canvas canvas2 = canvas;
        canvas2.drawLine(((float) i3) * 0.3f, ((float) i4) * 0.3f, ((float) i3) * 0.7f, ((float) i4) * 0.7f, this.bTR);
        int i5 = this.Is;
        int i6 = this.vDE;
        Canvas canvas3 = canvas;
        canvas3.drawLine(((float) i5) * 0.7f, ((float) i6) * 0.3f, ((float) i5) * 0.3f, ((float) i6) * 0.7f, this.bTR);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Is = i;
        this.vDE = i2;
        RectF rectF = this.Eq;
        int i5 = this.Da;
        rectF.set((float) i5, (float) i5, (float) (i - i5), (float) (i2 - i5));
    }

    public void setBgColor(int i) {
        this.eV.setStyle(Paint.Style.FILL);
        this.eV.setColor(i);
    }

    public void setDislikeColor(int i) {
        this.bTR.setColor(i);
    }

    public void setDislikeWidth(int i) {
        this.bTR.setStrokeWidth((float) i);
    }

    public void setRadius(int i) {
        this.rJU = i;
    }

    public void setStrokeColor(int i) {
        this.EM.setStyle(Paint.Style.STROKE);
        this.EM.setColor(i);
    }

    public void setStrokeWidth(int i) {
        this.EM.setStrokeWidth((float) i);
        this.Da = i;
    }
}
