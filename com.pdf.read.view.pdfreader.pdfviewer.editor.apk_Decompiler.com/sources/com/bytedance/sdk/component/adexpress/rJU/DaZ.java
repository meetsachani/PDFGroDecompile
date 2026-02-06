package com.bytedance.sdk.component.adexpress.rJU;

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
import android.widget.ImageView;

public class DaZ extends ImageView {
    private Matrix EM;
    private int Eq;
    private Paint Is;
    private int vDE;

    public DaZ(Context context) {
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
        Drawable drawable = getDrawable();
        if (drawable instanceof AnimatedImageDrawable) {
            super.onDraw(canvas);
        } else if (drawable != null) {
            Bitmap Is2 = Is(drawable);
            if (Is2 != null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                BitmapShader bitmapShader = new BitmapShader(Is2, tileMode, tileMode);
                float f = 1.0f;
                if (!(Is2.getWidth() == getWidth() && Is2.getHeight() == getHeight())) {
                    f = Math.max((((float) getWidth()) * 1.0f) / ((float) Is2.getWidth()), (((float) getHeight()) * 1.0f) / ((float) Is2.getHeight()));
                }
                this.EM.setScale(f, f);
                bitmapShader.setLocalMatrix(this.EM);
                this.Is.setShader(bitmapShader);
                canvas.drawRoundRect(new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight()), (float) this.vDE, (float) this.Eq, this.Is);
                return;
            }
            super.onDraw(canvas);
        } else {
            super.onDraw(canvas);
        }
    }

    public void setXRound(int i) {
        this.vDE = i;
        postInvalidate();
    }

    public void setYRound(int i) {
        this.Eq = i;
        postInvalidate();
    }

    public DaZ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DaZ(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.vDE = 25;
        this.Eq = 25;
        Paint paint = new Paint();
        this.Is = paint;
        paint.setAntiAlias(true);
        this.Is.setFilterBitmap(true);
        this.EM = new Matrix();
    }
}
