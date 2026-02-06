package oOOO0O0O.o0OoOOo0;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import oOOO0O0O.o000Oo00.Wja3o2vx62;
import oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5149OooO0Oo;
import oOOO0O0O.o0OoOooO.C5150OooO0o;
import oOOO0O0O.o0OoOooO.C5151OooO0o0;

/* renamed from: oOOO0O0O.o0OoOOo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5059Wja3o2vx62 extends Drawable {
    private static final float DRAW_STROKE_WIDTH_MULTIPLE = 1.3333f;
    public float HISPj7KHQ7;
    @Nullable
    private ColorStateList borderTint;
    private int bottomInnerStrokeColor;
    private int bottomOuterStrokeColor;
    private final RectF boundsRectF = new RectF();
    private int currentBorderTintColor;
    private boolean invalidateShader = true;
    @NonNull
    private final Paint paint;
    private final C5150OooO0o pathProvider = C5149OooO0Oo.HISPj7KHQ7;
    private final Rect rect = new Rect();
    private final RectF rectF = new RectF();
    private C5148OooO0OO shapeAppearanceModel;
    private final Path shapePath = new Path();
    private final C5049HISPj7KHQ7 state = new C5049HISPj7KHQ7(this);
    private int topInnerStrokeColor;
    private int topOuterStrokeColor;

    public C5059Wja3o2vx62(C5148OooO0OO oooO0OO) {
        this.shapeAppearanceModel = oooO0OO;
        Paint paint2 = new Paint(1);
        this.paint = paint2;
        paint2.setStyle(Paint.Style.STROKE);
    }

    public final void BsUTWEAMAI(C5148OooO0OO oooO0OO) {
        this.shapeAppearanceModel = oooO0OO;
        invalidateSelf();
    }

    public final void DxDJysLV5r(int i, int i2, int i3, int i4) {
        this.topOuterStrokeColor = i;
        this.topInnerStrokeColor = i2;
        this.bottomOuterStrokeColor = i3;
        this.bottomInnerStrokeColor = i4;
    }

    public final RectF HISPj7KHQ7() {
        this.boundsRectF.set(getBounds());
        return this.boundsRectF;
    }

    public final void Wja3o2vx62(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.currentBorderTintColor = colorStateList.getColorForState(getState(), this.currentBorderTintColor);
        }
        this.borderTint = colorStateList;
        this.invalidateShader = true;
        invalidateSelf();
    }

    public final void draw(Canvas canvas) {
        if (this.invalidateShader) {
            Paint paint2 = this.paint;
            Rect rect2 = this.rect;
            copyBounds(rect2);
            float height = this.HISPj7KHQ7 / ((float) rect2.height());
            paint2.setShader(new LinearGradient(0.0f, (float) rect2.top, 0.0f, (float) rect2.bottom, new int[]{Wja3o2vx62.eyd3OXAZgV(this.topOuterStrokeColor, this.currentBorderTintColor), Wja3o2vx62.eyd3OXAZgV(this.topInnerStrokeColor, this.currentBorderTintColor), Wja3o2vx62.eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(this.topInnerStrokeColor, 0), this.currentBorderTintColor), Wja3o2vx62.eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(this.bottomInnerStrokeColor, 0), this.currentBorderTintColor), Wja3o2vx62.eyd3OXAZgV(this.bottomInnerStrokeColor, this.currentBorderTintColor), Wja3o2vx62.eyd3OXAZgV(this.bottomOuterStrokeColor, this.currentBorderTintColor)}, new float[]{0.0f, height, 0.5f, 0.5f, 1.0f - height, 1.0f}, Shader.TileMode.CLAMP));
            this.invalidateShader = false;
        }
        float strokeWidth = this.paint.getStrokeWidth() / 2.0f;
        copyBounds(this.rect);
        this.rectF.set(this.rect);
        float min = Math.min(this.shapeAppearanceModel.BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ7()), this.rectF.width() / 2.0f);
        if (this.shapeAppearanceModel.DxDJysLV5r(HISPj7KHQ7())) {
            this.rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.rectF, min, min, this.paint);
        }
    }

    public final void eyd3OXAZgV(float f) {
        if (this.HISPj7KHQ7 != f) {
            this.HISPj7KHQ7 = f;
            this.paint.setStrokeWidth(f * DRAW_STROKE_WIDTH_MULTIPLE);
            this.invalidateShader = true;
            invalidateSelf();
        }
    }

    public final Drawable.ConstantState getConstantState() {
        return this.state;
    }

    public final int getOpacity() {
        return this.HISPj7KHQ7 > 0.0f ? -3 : -2;
    }

    public final void getOutline(Outline outline) {
        if (this.shapeAppearanceModel.DxDJysLV5r(HISPj7KHQ7())) {
            outline.setRoundRect(getBounds(), this.shapeAppearanceModel.BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ7()));
            return;
        }
        copyBounds(this.rect);
        this.rectF.set(this.rect);
        this.pathProvider.HISPj7KHQ7(this.shapeAppearanceModel, 1.0f, this.rectF, (C5151OooO0o0) null, this.shapePath);
        C5041eyd3OXAZgV.Wja3o2vx62(outline, this.shapePath);
    }

    public final boolean getPadding(Rect rect2) {
        if (!this.shapeAppearanceModel.DxDJysLV5r(HISPj7KHQ7())) {
            return true;
        }
        int round = Math.round(this.HISPj7KHQ7);
        rect2.set(round, round, round, round);
        return true;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList = this.borderTint;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    public final void onBoundsChange(Rect rect2) {
        this.invalidateShader = true;
    }

    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.borderTint;
        if (!(colorStateList == null || (colorForState = colorStateList.getColorForState(iArr, this.currentBorderTintColor)) == this.currentBorderTintColor)) {
            this.invalidateShader = true;
            this.currentBorderTintColor = colorForState;
        }
        if (this.invalidateShader) {
            invalidateSelf();
        }
        return this.invalidateShader;
    }

    public final void setAlpha(int i) {
        this.paint.setAlpha(i);
        invalidateSelf();
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.paint.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
