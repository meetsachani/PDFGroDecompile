package com.grow.pdfpro.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

public class HorizontalProgressBar extends View {
    public int o0000OO = 0;
    public int o0000OO0 = 100;
    public boolean o0000OOO = false;
    public int o0000OOo;
    public final RectF o0000Oo = new RectF();
    public int o0000Oo0;
    public final Paint o0000OoO;
    public final Path o0000o0 = new Path();

    public HorizontalProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.hpb_colorBackground, R.attr.hpb_colorProgress, R.attr.hpb_progress, R.attr.hpb_useRoundRect}, 0, 0);
            try {
                this.o0000OOo = obtainStyledAttributes.getColor(0, 1683075321);
                this.o0000Oo0 = obtainStyledAttributes.getColor(1, -12942662);
                this.o0000OO = obtainStyledAttributes.getInt(2, 0);
                this.o0000OOO = obtainStyledAttributes.getBoolean(3, false);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.o0000OOo = 1683075321;
            this.o0000Oo0 = -12942662;
        }
        Paint paint = new Paint(1);
        this.o0000OoO = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    public int getProgress() {
        return this.o0000OO;
    }

    public final void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        int width = getWidth();
        int height = getHeight();
        float f = (float) width;
        int i = (int) (((float) (this.o0000OO / this.o0000OO0)) * f);
        boolean z = this.o0000OOO;
        Paint paint = this.o0000OoO;
        if (z) {
            paint.setColor(this.o0000OOo);
            RectF rectF = this.o0000Oo;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = f;
            float f2 = (float) height;
            rectF.bottom = f2;
            float f3 = (float) (height / 2);
            canvas2.drawRoundRect(rectF, f3, f3, paint);
            Path path = this.o0000o0;
            path.addRect(0.0f, 0.0f, (float) i, f2, Path.Direction.CW);
            canvas2.clipPath(path);
            paint.setColor(this.o0000Oo0);
            canvas2.drawRoundRect(rectF, f3, f3, paint);
            return;
        }
        paint.setColor(this.o0000OOo);
        float f4 = (float) height;
        Paint paint2 = paint;
        canvas.drawRect(0.0f, 0.0f, f, f4, paint2);
        paint.setColor(this.o0000Oo0);
        canvas.drawRect(0.0f, 0.0f, ((float) (this.o0000OO / this.o0000OO0)) * f, f4, paint2);
    }

    public void setBackgroundColor(int i) {
        this.o0000OOo = i;
    }

    public void setForegroundColor(int i) {
        this.o0000Oo0 = i;
    }

    public void setMax(int i) {
        if (this.o0000OO0 != i) {
            this.o0000OO0 = Math.max(1, i);
            invalidate();
        }
    }

    public void setProgress(int i) {
        if (this.o0000OO != i) {
            this.o0000OO = Math.min(Math.max(0, i), this.o0000OO0);
            invalidate();
        }
    }

    public void setUseRoundRect(boolean z) {
        this.o0000OOO = z;
    }
}
