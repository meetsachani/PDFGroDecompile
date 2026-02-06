package com.grow.pdfpro.photopick.internal.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000OOoO.C1447OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CheckView extends View {
    private static final float BG_RADIUS = 10.0f;
    private static final int CONTENT_SIZE = 9;
    private static final float SHADOW_WIDTH = 2.0f;
    private static final int SIZE = 22;
    private static final float STROKE_RADIUS = 10.0f;
    private static final float STROKE_WIDTH = 1.5f;
    @Nullable
    private Paint mBackgroundPaint;
    @Nullable
    private final Drawable mCheckDrawable;
    @Nullable
    private Rect mCheckRect;
    private boolean mChecked;
    private int mCheckedNum = Integer.MIN_VALUE;
    private boolean mCountable;
    private float mDensity;
    private boolean mEnabled = true;
    @Nullable
    private Paint mShadowPaint;
    @NotNull
    private Paint mStrokePaint;
    @Nullable
    private TextPaint mTextPaint;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CheckView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        C8255OooO0o0.OooOOO0(context, "context");
        this.mDensity = context.getResources().getDisplayMetrics().density;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        paint.setStrokeWidth(this.mDensity * STROKE_WIDTH);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.item_checkCircle_borderColor});
        C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
        Resources resources = getResources();
        Resources.Theme theme = context.getTheme();
        int i = C1447OooO0oO.HISPj7KHQ7;
        paint.setColor(obtainStyledAttributes.getColor(0, resources.getColor(R.color.select_image_stock_color, theme)));
        obtainStyledAttributes.recycle();
        this.mStrokePaint = paint;
        this.mCheckDrawable = getResources().getDrawable(2131231387, context.getTheme());
    }

    private final Rect getCheckRect() {
        if (this.mCheckRect == null) {
            float f = this.mDensity;
            float f2 = (float) 22;
            float f3 = (float) 2;
            int i = (int) (((f * f2) / f3) - ((f * ((float) 9)) / f3));
            float f4 = this.mDensity;
            float f5 = (float) i;
            this.mCheckRect = new Rect(i, i, (int) ((f4 * f2) - f5), (int) ((f4 * f2) - f5));
        }
        Rect rect = this.mCheckRect;
        C8255OooO0o0.OooOO0(rect);
        return rect;
    }

    public final void HISPj7KHQ7() {
        if (this.mBackgroundPaint == null) {
            TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.item_checkCircle_backgroundColor});
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
            Resources resources = getResources();
            Resources.Theme theme = getContext().getTheme();
            int i = C1447OooO0oO.HISPj7KHQ7;
            int color = obtainStyledAttributes.getColor(0, resources.getColor(R.color.app_color, theme));
            obtainStyledAttributes.recycle();
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(color);
            this.mBackgroundPaint = paint;
        }
    }

    public final void onDraw(Canvas canvas) {
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        super.onDraw(canvas);
        float f = 1.0f;
        if (this.mShadowPaint == null) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            float f2 = this.mDensity;
            float f3 = (((float) 22) * f2) / SHADOW_WIDTH;
            paint.setShader(new RadialGradient(f3, f3, f2 * 15.0f, new int[]{Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000"), Color.parseColor("#00000000")}, new float[]{0.53333336f, 0.6666667f, 0.8666667f, 1.0f}, Shader.TileMode.CLAMP));
            this.mShadowPaint = paint;
        }
        float f4 = this.mDensity;
        float f5 = (((float) 22) * f4) / SHADOW_WIDTH;
        Paint paint2 = this.mShadowPaint;
        C8255OooO0o0.OooOO0(paint2);
        canvas.drawCircle(f5, f5, f4 * 10.0f, paint2);
        if (!this.mCountable ? !this.mChecked : this.mCheckedNum == Integer.MIN_VALUE) {
            canvas.drawCircle(f5, f5, this.mDensity * 10.0f, this.mStrokePaint);
        }
        if (this.mCountable) {
            if (this.mCheckedNum != Integer.MIN_VALUE) {
                HISPj7KHQ7();
                Paint paint3 = this.mBackgroundPaint;
                C8255OooO0o0.OooOO0(paint3);
                canvas.drawCircle(f5, f5, this.mDensity * 10.0f, paint3);
                if (this.mTextPaint == null) {
                    TextPaint textPaint = new TextPaint();
                    textPaint.setAntiAlias(true);
                    Context context = getContext();
                    C8255OooO0o0.OooOO0o(context, "getContext(...)");
                    textPaint.setColor(Wja3o2vx62.getColor(context, R.color.onlyWhite));
                    textPaint.setTypeface(Typeface.create(Typeface.DEFAULT, 1));
                    textPaint.setTextSize(this.mDensity * 11.0f);
                    this.mTextPaint = textPaint;
                }
                String valueOf = String.valueOf(this.mCheckedNum);
                TextPaint textPaint2 = this.mTextPaint;
                C8255OooO0o0.OooOO0(textPaint2);
                float width = ((float) getWidth()) - textPaint2.measureText(valueOf);
                float f6 = (float) 2;
                TextPaint textPaint3 = this.mTextPaint;
                C8255OooO0o0.OooOO0(textPaint3);
                float height = ((float) getHeight()) - textPaint3.descent();
                TextPaint textPaint4 = this.mTextPaint;
                C8255OooO0o0.OooOO0(textPaint4);
                TextPaint textPaint5 = this.mTextPaint;
                C8255OooO0o0.OooOO0(textPaint5);
                canvas.drawText(valueOf, (float) ((int) (width / f6)), (float) ((int) ((height - textPaint4.ascent()) / f6)), textPaint5);
            }
        } else if (this.mChecked) {
            HISPj7KHQ7();
            Paint paint4 = this.mBackgroundPaint;
            C8255OooO0o0.OooOO0(paint4);
            canvas.drawCircle(f5, f5, this.mDensity * 10.0f, paint4);
            Drawable drawable = this.mCheckDrawable;
            if (drawable != null) {
                drawable.setBounds(getCheckRect());
                drawable.draw(canvas);
            }
        }
        if (!this.mEnabled) {
            f = 0.5f;
        }
        setAlpha(f);
    }

    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((int) (this.mDensity * ((float) 22)), 1073741824);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public final void setChecked(boolean z) {
        if (!this.mCountable) {
            this.mChecked = z;
            invalidate();
            return;
        }
        throw new IllegalStateException("CheckView is countable, call setCheckedNum() instead.");
    }

    public final void setCheckedNum(int i) {
        if (!this.mCountable) {
            throw new IllegalStateException("CheckView is not countable, call setChecked() instead.");
        } else if (i == Integer.MIN_VALUE || i > 0) {
            this.mCheckedNum = i;
            invalidate();
        } else {
            throw new IllegalArgumentException("checked num can't be negative.");
        }
    }

    public final void setCountable(boolean z) {
        this.mCountable = z;
    }

    public void setEnabled(boolean z) {
        if (this.mEnabled != z) {
            this.mEnabled = z;
            invalidate();
        }
    }
}
