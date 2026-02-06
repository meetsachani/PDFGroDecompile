package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.bytedance.sdk.openadsdk.core.eV.EM;

public class uQ extends EM {
    private final Matrix EM;
    private int Eq;
    private final Paint Is;
    private final RectF eV;
    private BitmapShader rJU;
    private int vDE;

    public uQ(Context context) {
        this(context, (AttributeSet) null);
    }

    private Bitmap Is(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int width = drawable.getIntrinsicWidth() <= 0 ? getWidth() : drawable.getIntrinsicWidth();
        int height = drawable.getIntrinsicHeight() <= 0 ? getHeight() : drawable.getIntrinsicHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        drawable.setBounds(0, 0, width, height);
        drawable.draw(canvas);
        return createBitmap;
    }

    public void onDraw(Canvas canvas) {
        Bitmap Is2;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            super.onDraw(canvas);
        } else if (drawable instanceof AnimatedImageDrawable) {
            super.onDraw(canvas);
        } else {
            if (this.rJU == null && (Is2 = Is(drawable)) != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                this.rJU = new BitmapShader(Is2, tileMode, tileMode);
                float f = 1.0f;
                if (!(Is2.getWidth() == getWidth() && Is2.getHeight() == getHeight())) {
                    f = Math.max((((float) getWidth()) * 1.0f) / ((float) Is2.getWidth()), (((float) getHeight()) * 1.0f) / ((float) Is2.getHeight()));
                }
                this.EM.setScale(f, f);
                this.rJU.setLocalMatrix(this.EM);
            }
            BitmapShader bitmapShader = this.rJU;
            if (bitmapShader != null) {
                this.Is.setShader(bitmapShader);
                canvas.drawRoundRect(this.eV, (float) this.vDE, (float) this.Eq, this.Is);
                return;
            }
            super.onDraw(canvas);
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.eV.set(0.0f, 0.0f, (float) i, (float) i2);
    }

    public void setXRound(int i) {
        this.vDE = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.Eq = i;
        postInvalidate();
    }

    public void unscheduleDrawable(Drawable drawable) {
        super.unscheduleDrawable(drawable);
        this.rJU = null;
    }

    public uQ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public uQ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.vDE = 25;
        this.Eq = 25;
        this.eV = new RectF();
        Paint paint = new Paint();
        this.Is = paint;
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        this.EM = new Matrix();
    }
}
