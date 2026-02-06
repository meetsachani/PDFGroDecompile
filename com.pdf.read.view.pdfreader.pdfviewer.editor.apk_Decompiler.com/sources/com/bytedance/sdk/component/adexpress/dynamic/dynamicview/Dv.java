package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

public class Dv extends Drawable {
    private RectF EM;
    private int Eq;
    private Paint Is;
    private int vDE;

    public Dv(int i, int i2) {
        this.Eq = i;
        this.vDE = i2;
        Paint paint = new Paint();
        this.Is = paint;
        paint.setColor(0);
        this.Is.setAntiAlias(true);
        this.Is.setShadowLayer((float) i2, 0.0f, 0.0f, -16777216);
        this.Is.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    public void draw(@NonNull Canvas canvas) {
        RectF rectF = this.EM;
        int i = this.Eq;
        canvas.drawRoundRect(rectF, (float) i, (float) i, this.Is);
    }

    public int getOpacity() {
        return -3;
    }

    public void setAlpha(int i) {
        this.Is.setAlpha(i);
    }

    public void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = this.vDE;
        this.EM = new RectF((float) (i + i5), (float) (i2 + i5), (float) (i3 - i5), (float) (i4 - i5));
    }

    public void setColorFilter(ColorFilter colorFilter) {
        this.Is.setColorFilter(colorFilter);
    }
}
