package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Xfermode;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.NonNull;

public class vDE extends GradientDrawable {
    protected Path Is = new Path();
    private final Paint vDE;

    public vDE() {
        Paint paint = new Paint(1);
        this.vDE = paint;
        paint.setColor(-1);
    }

    public void Is(Canvas canvas) {
        super.draw(canvas);
    }

    public void draw(@NonNull Canvas canvas) {
        Path path = this.Is;
        if (path == null || path.isEmpty()) {
            Is(canvas);
            return;
        }
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight(), this.vDE, 31);
        Is(canvas);
        this.vDE.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas.drawPath(this.Is, this.vDE);
        this.vDE.setXfermode((Xfermode) null);
        canvas.restoreToCount(saveLayer);
    }

    public void Is(int i, int i2, int i3, int i4) {
        this.Is.addRect((float) i, (float) i2, (float) i3, (float) i4, Path.Direction.CW);
        invalidateSelf();
    }

    public vDE(GradientDrawable.Orientation orientation, int[] iArr) {
        super(orientation, iArr);
        Paint paint = new Paint(1);
        this.vDE = paint;
        paint.setColor(-1);
    }
}
