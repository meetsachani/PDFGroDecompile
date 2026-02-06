package oOOO0O0O.oO0oO000;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

public final class HISPj7KHQ7 extends Drawable {
    public int DxDJysLV5r;
    public Bitmap HISPj7KHQ7;
    public Paint Wja3o2vx62;
    public int eyd3OXAZgV;

    public final void draw(Canvas canvas) {
        Bitmap bitmap = this.HISPj7KHQ7;
        if (bitmap != null && !bitmap.isRecycled()) {
            Rect bounds = getBounds();
            boolean isEmpty = bounds.isEmpty();
            Paint paint = this.Wja3o2vx62;
            if (!isEmpty) {
                canvas.drawBitmap(bitmap, (Rect) null, bounds, paint);
            } else {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            }
        }
    }

    public final int getIntrinsicHeight() {
        return this.DxDJysLV5r;
    }

    public final int getIntrinsicWidth() {
        return this.eyd3OXAZgV;
    }

    public final int getMinimumHeight() {
        return this.DxDJysLV5r;
    }

    public final int getMinimumWidth() {
        return this.eyd3OXAZgV;
    }

    public final int getOpacity() {
        return -3;
    }

    public final void setAlpha(int i) {
        this.Wja3o2vx62.setAlpha(i);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.Wja3o2vx62.setColorFilter(colorFilter);
    }
}
