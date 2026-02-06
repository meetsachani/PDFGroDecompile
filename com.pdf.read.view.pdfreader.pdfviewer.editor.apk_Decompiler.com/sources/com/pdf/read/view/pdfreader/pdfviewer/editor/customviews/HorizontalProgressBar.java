package com.pdf.read.view.pdfreader.pdfviewer.editor.customviews;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HorizontalProgressBar extends View {
    private int f32689a = 100;
    private int f32690b;
    private boolean f32691c;
    private int f32692d;
    private int f32693e;
    @NotNull
    private RectF f32694f = new RectF();
    @NotNull
    private Paint f32695g;
    @NotNull
    private Path f32696h = new Path();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HorizontalProgressBar(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.hpb_colorBackground, R.attr.hpb_colorProgress, R.attr.hpb_progress, R.attr.hpb_useRoundRect}, 0, 0);
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                this.f32692d = obtainStyledAttributes.getColor(0, 1683075321);
                this.f32693e = obtainStyledAttributes.getColor(1, -12942662);
                this.f32690b = obtainStyledAttributes.getInt(2, 0);
                this.f32691c = obtainStyledAttributes.getBoolean(3, false);
            } finally {
                obtainStyledAttributes.recycle();
            }
        } else {
            this.f32692d = 1683075321;
            this.f32693e = -12942662;
        }
        Paint paint = new Paint(1);
        this.f32695g = paint;
        paint.setStyle(Paint.Style.FILL);
    }

    public final int getF32689a() {
        return this.f32689a;
    }

    public final int getF32690b() {
        return this.f32690b;
    }

    public final boolean getF32691c() {
        return this.f32691c;
    }

    public final int getF32692d() {
        return this.f32692d;
    }

    public final int getF32693e() {
        return this.f32693e;
    }

    @NotNull
    public final RectF getF32694f() {
        return this.f32694f;
    }

    @NotNull
    public final Paint getF32695g() {
        return this.f32695g;
    }

    @NotNull
    public final Path getF32696h() {
        return this.f32696h;
    }

    public final int getProgress() {
        return this.f32690b;
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        int width = getWidth();
        int height = getHeight();
        float f = (float) width;
        int i = (int) ((((float) this.f32690b) / ((float) this.f32689a)) * f);
        if (this.f32691c) {
            this.f32695g.setColor(this.f32692d);
            RectF rectF = this.f32694f;
            rectF.left = 0.0f;
            rectF.top = 0.0f;
            rectF.right = f;
            float f2 = (float) height;
            rectF.bottom = f2;
            float f3 = (float) (height / 2);
            canvas.drawRoundRect(rectF, f3, f3, this.f32695g);
            this.f32696h.addRect(0.0f, 0.0f, (float) i, f2, Path.Direction.CW);
            canvas.clipPath(this.f32696h);
            this.f32695g.setColor(this.f32693e);
            canvas.drawRoundRect(this.f32694f, f3, f3, this.f32695g);
            return;
        }
        this.f32695g.setColor(this.f32692d);
        float f4 = (float) height;
        canvas.drawRect(0.0f, 0.0f, f, f4, this.f32695g);
        this.f32695g.setColor(this.f32693e);
        canvas.drawRect(0.0f, 0.0f, (((float) this.f32690b) / ((float) this.f32689a)) * f, f4, this.f32695g);
    }

    public void setBackgroundColor(int i) {
        this.f32692d = i;
    }

    public final void setF32689a(int i) {
        this.f32689a = i;
    }

    public final void setF32690b(int i) {
        this.f32690b = i;
    }

    public final void setF32691c(boolean z) {
        this.f32691c = z;
    }

    public final void setF32692d(int i) {
        this.f32692d = i;
    }

    public final void setF32693e(int i) {
        this.f32693e = i;
    }

    public final void setF32694f(@NotNull RectF rectF) {
        C8255OooO0o0.OooOOO0(rectF, "<set-?>");
        this.f32694f = rectF;
    }

    public final void setF32695g(@NotNull Paint paint) {
        C8255OooO0o0.OooOOO0(paint, "<set-?>");
        this.f32695g = paint;
    }

    public final void setF32696h(@NotNull Path path) {
        C8255OooO0o0.OooOOO0(path, "<set-?>");
        this.f32696h = path;
    }

    public final void setForegroundColor(int i) {
        this.f32693e = i;
    }

    public final void setMax(int i) {
        if (this.f32689a != i) {
            this.f32689a = (int) Math.max(1.0d, (double) i);
            invalidate();
        }
    }

    public final void setProgress(int i) {
        if (this.f32690b != i) {
            this.f32690b = (int) Math.min(Math.max(0.0d, (double) i), (double) this.f32689a);
            invalidate();
        }
    }

    public final void setUseRoundRect(boolean z) {
        this.f32691c = z;
    }
}
