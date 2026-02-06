package com.grow.pdfpro.photopick.internal.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RoundedRectangleImageView extends AppCompatImageView {
    private float mRadius;
    @Nullable
    private RectF mRectF = new RectF();
    @Nullable
    private Path mRoundedRectPath = new Path();

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoundedRectangleImageView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        C8255OooO0o0.OooOOO0(context, "context");
        this.mRadius = context.getResources().getDisplayMetrics().density * 2.0f;
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        Path path = this.mRoundedRectPath;
        C8255OooO0o0.OooOO0(path);
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        RectF rectF = this.mRectF;
        C8255OooO0o0.OooOO0(rectF);
        rectF.set(0.0f, 0.0f, (float) getMeasuredWidth(), (float) getMeasuredHeight());
        Path path = this.mRoundedRectPath;
        C8255OooO0o0.OooOO0(path);
        RectF rectF2 = this.mRectF;
        C8255OooO0o0.OooOO0(rectF2);
        float f = this.mRadius;
        path.addRoundRect(rectF2, f, f, Path.Direction.CW);
    }
}
