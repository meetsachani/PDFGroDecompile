package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

public class Is extends vDE {
    private final Paint EM = new Paint(1);
    private final Bitmap Eq;
    private final Rect vDE = new Rect();

    public Is(Bitmap bitmap, vDE vde) {
        this.Eq = bitmap;
        if (vde != null) {
            this.Is = vde.Is;
        }
    }

    public void Is(Canvas canvas) {
        canvas.drawBitmap(this.Eq, this.vDE, getBounds(), this.EM);
    }

    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int height = rect.height();
        int width = rect.width();
        int width2 = this.Eq.getWidth();
        int height2 = this.Eq.getHeight();
        this.vDE.set(0, 0, width2, height2);
        if (height2 < height || width2 < width) {
            float f = (float) height;
            float f2 = f * 1.0f;
            float f3 = (float) height2;
            float f4 = f2 / f3;
            float f5 = (float) width;
            float f6 = 1.0f * f5;
            float f7 = (float) width2;
            if (Math.max(f4, f6 / f7) > f4) {
                int i = (int) ((f2 / f5) * f7);
                Rect rect2 = this.vDE;
                int i2 = (height2 - i) / 2;
                rect2.top = i2;
                rect2.bottom = i2 + i;
                return;
            }
            int i3 = (int) ((f6 / f) * f3);
            Rect rect3 = this.vDE;
            int i4 = (width2 - i3) / 2;
            rect3.left = i4;
            rect3.right = i4 + i3;
            return;
        }
        if (width2 > width) {
            Rect rect4 = this.vDE;
            int i5 = (width2 - width) / 2;
            rect4.left = i5;
            rect4.right = i5 + width;
        }
        if (height2 > height) {
            Rect rect5 = this.vDE;
            int i6 = (height2 - height) / 2;
            rect5.top = i6;
            rect5.bottom = i6 + height;
        }
    }
}
