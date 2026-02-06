package com.mbridge.msdk.videocommon.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.widget.MBImageView;

public class RoundImageView extends MBImageView {
    private int c;
    private int d;
    private Paint e;
    private int f;
    private Matrix g = new Matrix();
    private BitmapShader h;
    private int i;
    private RectF j;

    public RoundImageView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.c = 1;
    }

    private Bitmap a(Drawable drawable) {
        try {
            if (drawable instanceof BitmapDrawable) {
                return ((BitmapDrawable) drawable).getBitmap();
            }
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_4444);
            Canvas canvas = new Canvas(createBitmap);
            drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            drawable.draw(canvas);
            return createBitmap;
        } catch (Throwable th) {
            o0.b("View", th.getMessage());
            return null;
        }
    }

    private void b() {
        Bitmap a;
        try {
            Drawable drawable = getDrawable();
            if (drawable != null && (a = a(drawable)) != null && !a.isRecycled()) {
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                this.h = new BitmapShader(a, tileMode, tileMode);
                int i2 = this.c;
                float f2 = 1.0f;
                if (i2 == 0) {
                    f2 = (((float) this.i) * 1.0f) / ((float) Math.min(a.getWidth(), a.getHeight()));
                } else if (i2 == 1) {
                    f2 = Math.max((((float) getWidth()) * 1.0f) / ((float) a.getWidth()), (((float) getHeight()) * 1.0f) / ((float) a.getHeight()));
                }
                this.g.setScale(f2, f2);
                this.h.setLocalMatrix(this.g);
                this.e.setShader(this.h);
            }
        } catch (Throwable th) {
            o0.b("RoundImageView", th.getMessage());
        }
    }

    public void onDraw(Canvas canvas) {
        try {
            if (getDrawable() != null) {
                b();
                if (this.c == 1) {
                    RectF rectF = this.j;
                    float f2 = (float) this.d;
                    canvas.drawRoundRect(rectF, f2, f2, this.e);
                    return;
                }
                float f3 = (float) this.f;
                canvas.drawCircle(f3, f3, f3, this.e);
            }
        } catch (Throwable th) {
            o0.b("RoundImageView", th.getMessage());
        }
    }

    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.c == 0) {
            int min = Math.min(getMeasuredWidth(), getMeasuredHeight());
            this.i = min;
            this.f = min / 2;
            setMeasuredDimension(min, min);
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            super.onRestoreInstanceState(bundle.getParcelable("state_instance"));
            this.c = bundle.getInt("state_type");
            this.d = bundle.getInt("state_border_radius");
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("state_instance", super.onSaveInstanceState());
        bundle.putInt("state_type", this.c);
        bundle.putInt("state_border_radius", this.d);
        return bundle;
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (this.c == 1) {
            this.j = new RectF(0.0f, 0.0f, (float) getWidth(), (float) getHeight());
        }
    }

    public void setBorderRadius(int i2) {
        int a = t0.a(getContext(), (float) i2);
        if (this.d != a) {
            this.d = a;
            invalidate();
        }
    }

    public void setType(int i2) {
        if (this.c != i2) {
            this.c = i2;
            if (!(i2 == 1 || i2 == 0)) {
                this.c = 0;
            }
            requestLayout();
        }
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.c = 1;
    }

    public RoundImageView(Context context) {
        super(context);
        Paint paint = new Paint();
        this.e = paint;
        paint.setAntiAlias(true);
        this.d = (int) TypedValue.applyDimension(1, 5.0f, getResources().getDisplayMetrics());
        this.c = 1;
    }
}
