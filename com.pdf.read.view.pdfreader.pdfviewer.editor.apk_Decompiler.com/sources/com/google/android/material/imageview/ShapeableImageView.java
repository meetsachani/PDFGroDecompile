package com.google.android.material.imageview;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5149OooO0Oo;
import oOOO0O0O.o0OoOooO.C5150OooO0o;
import oOOO0O0O.o0OoOooO.C5151OooO0o0;
import oOOO0O0O.o0OoOooO.C5159OooOOOO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

public class ShapeableImageView extends AppCompatImageView implements C5159OooOOOO {
    private static final int DEF_STYLE_RES = 2132018501;
    private static final int UNDEFINED_PADDING = Integer.MIN_VALUE;
    private final Paint borderPaint;
    private int bottomContentPadding;
    private final Paint clearPaint;
    /* access modifiers changed from: private */
    public final RectF destination;
    private int endContentPadding;
    private boolean hasAdjustedPaddingAfterLayoutDirectionResolved = false;
    private int leftContentPadding;
    private Path maskPath;
    private final RectF maskRect;
    private final Path path = new Path();
    private final C5150OooO0o pathProvider = C5149OooO0Oo.HISPj7KHQ7;
    private int rightContentPadding;
    /* access modifiers changed from: private */
    @Nullable
    public C5165SJowARcXwM shadowDrawable;
    /* access modifiers changed from: private */
    public C5148OooO0OO shapeAppearanceModel;
    private int startContentPadding;
    @Nullable
    private ColorStateList strokeColor;
    private float strokeWidth;
    private int topContentPadding;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ShapeableImageView(android.content.Context r8, @androidx.annotation.Nullable android.util.AttributeSet r9) {
        /*
            r7 = this;
            int r0 = DEF_STYLE_RES
            r1 = 0
            android.content.Context r8 = oOOO0O0O.o0Ooo00o.C5324HISPj7KHQ7.HISPj7KHQ7(r8, r9, r1, r0)
            r7.<init>(r8, r9, r1)
            oOOO0O0O.o0OoOooO.OooO0o r8 = oOOO0O0O.o0OoOooO.C5149OooO0Oo.HISPj7KHQ7
            r7.pathProvider = r8
            android.graphics.Path r8 = new android.graphics.Path
            r8.<init>()
            r7.path = r8
            r7.hasAdjustedPaddingAfterLayoutDirectionResolved = r1
            android.content.Context r8 = r7.getContext()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r7.clearPaint = r2
            r3 = 1
            r2.setAntiAlias(r3)
            r4 = -1
            r2.setColor(r4)
            android.graphics.PorterDuffXfermode r4 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r5 = android.graphics.PorterDuff.Mode.DST_OUT
            r4.<init>(r5)
            r2.setXfermode(r4)
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r7.destination = r2
            android.graphics.RectF r2 = new android.graphics.RectF
            r2.<init>()
            r7.maskRect = r2
            android.graphics.Path r2 = new android.graphics.Path
            r2.<init>()
            r7.maskPath = r2
            int[] r2 = oOOO0O0O.o0OoO000.C5011HISPj7KHQ7.OooOo0O
            android.content.res.TypedArray r2 = r8.obtainStyledAttributes(r9, r2, r1, r0)
            r4 = 2
            r5 = 0
            r7.setLayerType(r4, r5)
            r5 = 9
            android.content.res.ColorStateList r5 = oOOO0O0O.o0OoOoO0.C5137eyd3OXAZgV.HISPj7KHQ7(r8, r2, r5)
            r7.strokeColor = r5
            r5 = 10
            int r5 = r2.getDimensionPixelSize(r5, r1)
            float r5 = (float) r5
            r7.strokeWidth = r5
            int r5 = r2.getDimensionPixelSize(r1, r1)
            r7.leftContentPadding = r5
            r7.topContentPadding = r5
            r7.rightContentPadding = r5
            r7.bottomContentPadding = r5
            r6 = 3
            int r6 = r2.getDimensionPixelSize(r6, r5)
            r7.leftContentPadding = r6
            r6 = 6
            int r6 = r2.getDimensionPixelSize(r6, r5)
            r7.topContentPadding = r6
            r6 = 4
            int r6 = r2.getDimensionPixelSize(r6, r5)
            r7.rightContentPadding = r6
            int r5 = r2.getDimensionPixelSize(r3, r5)
            r7.bottomContentPadding = r5
            r5 = 5
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            int r5 = r2.getDimensionPixelSize(r5, r6)
            r7.startContentPadding = r5
            int r4 = r2.getDimensionPixelSize(r4, r6)
            r7.endContentPadding = r4
            r2.recycle()
            android.graphics.Paint r2 = new android.graphics.Paint
            r2.<init>()
            r7.borderPaint = r2
            android.graphics.Paint$Style r4 = android.graphics.Paint.Style.STROKE
            r2.setStyle(r4)
            r2.setAntiAlias(r3)
            oOOO0O0O.o0OoOooO.OooO0O0 r8 = oOOO0O0O.o0OoOooO.C5148OooO0OO.Wja3o2vx62(r8, r9, r1, r0)
            oOOO0O0O.o0OoOooO.OooO0OO r8 = r8.HISPj7KHQ7()
            r7.shapeAppearanceModel = r8
            oOOO0O0O.o0OoOOo.HISPj7KHQ7 r8 = new oOOO0O0O.o0OoOOo.HISPj7KHQ7
            r8.<init>(r7)
            r7.setOutlineProvider(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.imageview.ShapeableImageView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public final void SJowARcXwM(int i, int i2) {
        this.destination.set((float) getPaddingLeft(), (float) getPaddingTop(), (float) (i - getPaddingRight()), (float) (i2 - getPaddingBottom()));
        this.pathProvider.HISPj7KHQ7(this.shapeAppearanceModel, 1.0f, this.destination, (C5151OooO0o0) null, this.path);
        this.maskPath.rewind();
        this.maskPath.addPath(this.path);
        this.maskRect.set(0.0f, 0.0f, (float) i, (float) i2);
        this.maskPath.addRect(this.maskRect, Path.Direction.CCW);
    }

    public final boolean cWbN6pumKk() {
        return getLayoutDirection() == 1;
    }

    public int getContentPaddingBottom() {
        return this.bottomContentPadding;
    }

    public final int getContentPaddingEnd() {
        int i = this.endContentPadding;
        return i != Integer.MIN_VALUE ? i : cWbN6pumKk() ? this.leftContentPadding : this.rightContentPadding;
    }

    public int getContentPaddingLeft() {
        int i;
        int i2;
        if (!(this.startContentPadding == Integer.MIN_VALUE && this.endContentPadding == Integer.MIN_VALUE)) {
            if (cWbN6pumKk() && (i2 = this.endContentPadding) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!cWbN6pumKk() && (i = this.startContentPadding) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.leftContentPadding;
    }

    public int getContentPaddingRight() {
        int i;
        int i2;
        if (!(this.startContentPadding == Integer.MIN_VALUE && this.endContentPadding == Integer.MIN_VALUE)) {
            if (cWbN6pumKk() && (i2 = this.startContentPadding) != Integer.MIN_VALUE) {
                return i2;
            }
            if (!cWbN6pumKk() && (i = this.endContentPadding) != Integer.MIN_VALUE) {
                return i;
            }
        }
        return this.rightContentPadding;
    }

    public final int getContentPaddingStart() {
        int i = this.startContentPadding;
        return i != Integer.MIN_VALUE ? i : cWbN6pumKk() ? this.rightContentPadding : this.leftContentPadding;
    }

    public int getContentPaddingTop() {
        return this.topContentPadding;
    }

    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    @NonNull
    public C5148OooO0OO getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    @Nullable
    public ColorStateList getStrokeColor() {
        return this.strokeColor;
    }

    public float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.maskPath, this.clearPaint);
        if (this.strokeColor != null) {
            this.borderPaint.setStrokeWidth(this.strokeWidth);
            int colorForState = this.strokeColor.getColorForState(getDrawableState(), this.strokeColor.getDefaultColor());
            if (this.strokeWidth > 0.0f && colorForState != 0) {
                this.borderPaint.setColor(colorForState);
                canvas.drawPath(this.path, this.borderPaint);
            }
        }
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.hasAdjustedPaddingAfterLayoutDirectionResolved && isLayoutDirectionResolved()) {
            this.hasAdjustedPaddingAfterLayoutDirectionResolved = true;
            if (!isPaddingRelative() && this.startContentPadding == Integer.MIN_VALUE && this.endContentPadding == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        SJowARcXwM(i, i2);
    }

    public final void setPadding(int i, int i2, int i3, int i4) {
        super.setPadding(getContentPaddingLeft() + i, getContentPaddingTop() + i2, getContentPaddingRight() + i3, getContentPaddingBottom() + i4);
    }

    public final void setPaddingRelative(int i, int i2, int i3, int i4) {
        super.setPaddingRelative(getContentPaddingStart() + i, getContentPaddingTop() + i2, getContentPaddingEnd() + i3, getContentPaddingBottom() + i4);
    }

    public void setShapeAppearanceModel(@NonNull C5148OooO0OO oooO0OO) {
        this.shapeAppearanceModel = oooO0OO;
        C5165SJowARcXwM sJowARcXwM = this.shadowDrawable;
        if (sJowARcXwM != null) {
            sJowARcXwM.setShapeAppearanceModel(oooO0OO);
        }
        SJowARcXwM(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        this.strokeColor = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i) {
        setStrokeColor(Wja3o2vx62.getColorStateList(getContext(), i));
    }

    public void setStrokeWidth(float f) {
        if (this.strokeWidth != f) {
            this.strokeWidth = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i) {
        setStrokeWidth((float) getResources().getDimensionPixelSize(i));
    }
}
