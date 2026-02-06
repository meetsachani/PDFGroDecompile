package com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0oooo0.C7101BsUTWEAMAI;
import oOOO0O0O.oO0OOo0O.C7871DxDJysLV5r;
import oOOO0O0O.oO0OOo0O.C7872HISPj7KHQ7;
import oOOO0O0O.oO0OOo0O.C7873Wja3o2vx62;
import oOOO0O0O.oO0OOo0O.C7874eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RangeSeekBar extends View {
    private static final int MIN_INTERCEPT_DISTANCE = 100;
    @Nullable
    private C7872HISPj7KHQ7 callback;
    @Nullable
    private C7873Wja3o2vx62 currTouchSB;
    private int gravity;
    private boolean isEnable = true;
    private boolean isEnableThumbOverlap;
    private boolean isScaleThumb;
    private boolean isStepsAutoBonding;
    @Nullable
    private C7873Wja3o2vx62 leftSB;
    private float maxProgress;
    private float minInterval;
    private float minProgress;
    @NotNull
    private Paint paint = new Paint();
    @Nullable
    private Bitmap progressBitmap;
    private int progressBottom;
    private int progressColor;
    @Nullable
    private Bitmap progressDefaultBitmap;
    private int progressDefaultColor;
    private int progressDefaultDrawableId;
    @NotNull
    private RectF progressDefaultDstRect = new RectF();
    private int progressDrawableId;
    @NotNull
    private RectF progressDstRect = new RectF();
    private int progressHeight;
    private int progressLeft;
    private int progressPaddingRight;
    private float progressRadius;
    private int progressRight;
    @NotNull
    private Rect progressSrcRect = new Rect();
    private int progressTop;
    private int progressWidth;
    private float reservePercent;
    @Nullable
    private C7873Wja3o2vx62 rightSB;
    private int seekBarMode;
    @NotNull
    private RectF stepDivRect = new RectF();
    private int steps;
    @NotNull
    private List<Bitmap> stepsBitmapLists = new ArrayList();
    private int stepsColor;
    private int stepsDrawableId;
    private float stepsHeight;
    private float stepsRadius;
    private float stepsWidth;
    private int tickMarkGravity;
    private int tickMarkInRangeTextColor;
    private int tickMarkLayoutGravity;
    private int tickMarkMode;
    @Nullable
    private CharSequence[] tickMarkTextArray;
    private int tickMarkTextColor;
    private int tickMarkTextMargin;
    @NotNull
    private Rect tickMarkTextRect = new Rect();
    private int tickMarkTextSize;
    private float touchDownX;
    private float touchDownY;

    public RangeSeekBar(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z = true;
        try {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C7101BsUTWEAMAI.cWbN6pumKk);
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "obtainStyledAttributes(...)");
            this.seekBarMode = obtainStyledAttributes.getInt(18, 2);
            this.minProgress = obtainStyledAttributes.getFloat(16, 0.0f);
            this.maxProgress = obtainStyledAttributes.getFloat(15, 100.0f);
            this.minInterval = obtainStyledAttributes.getFloat(17, 0.0f);
            this.gravity = obtainStyledAttributes.getInt(0, 0);
            this.progressColor = obtainStyledAttributes.getColor(19, -11806366);
            this.progressRadius = (float) ((int) obtainStyledAttributes.getDimension(24, -1.0f));
            this.progressDefaultColor = obtainStyledAttributes.getColor(20, -2631721);
            this.progressDrawableId = obtainStyledAttributes.getResourceId(21, 0);
            this.progressDefaultDrawableId = obtainStyledAttributes.getResourceId(22, 0);
            this.progressHeight = (int) obtainStyledAttributes.getDimension(23, (float) C7871DxDJysLV5r.Wja3o2vx62(getContext(), 2.0f));
            this.tickMarkMode = obtainStyledAttributes.getInt(40, 0);
            this.tickMarkGravity = obtainStyledAttributes.getInt(37, 1);
            this.tickMarkLayoutGravity = obtainStyledAttributes.getInt(39, 0);
            this.tickMarkTextArray = obtainStyledAttributes.getTextArray(42);
            this.tickMarkTextMargin = (int) obtainStyledAttributes.getDimension(44, (float) C7871DxDJysLV5r.Wja3o2vx62(getContext(), 7.0f));
            this.tickMarkTextSize = (int) obtainStyledAttributes.getDimension(45, (float) C7871DxDJysLV5r.Wja3o2vx62(getContext(), 12.0f));
            this.tickMarkTextColor = obtainStyledAttributes.getColor(43, this.progressDefaultColor);
            this.tickMarkInRangeTextColor = obtainStyledAttributes.getColor(38, this.progressColor);
            this.steps = obtainStyledAttributes.getInt(31, 0);
            this.stepsColor = obtainStyledAttributes.getColor(26, -6447715);
            this.stepsRadius = obtainStyledAttributes.getDimension(29, 0.0f);
            this.stepsWidth = obtainStyledAttributes.getDimension(30, 0.0f);
            this.stepsHeight = obtainStyledAttributes.getDimension(28, 0.0f);
            this.stepsDrawableId = obtainStyledAttributes.getResourceId(27, 0);
            this.isStepsAutoBonding = obtainStyledAttributes.getBoolean(25, true);
            obtainStyledAttributes.recycle();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(this.progressDefaultColor);
        this.paint.setTextSize((float) this.tickMarkTextSize);
        this.leftSB = new C7873Wja3o2vx62(this, attributeSet, true);
        C7873Wja3o2vx62 wja3o2vx62 = new C7873Wja3o2vx62(this, attributeSet, false);
        this.rightSB = wja3o2vx62;
        wja3o2vx62.OooOo0(this.seekBarMode == 1 ? false : z);
        DxDJysLV5r();
    }

    public final void BsUTWEAMAI() {
        C7873Wja3o2vx62 wja3o2vx62 = this.currTouchSB;
        if (wja3o2vx62 != null) {
            C8255OooO0o0.OooOO0(wja3o2vx62);
            if (wja3o2vx62.OooO0o0() > 1.0f && this.isScaleThumb) {
                this.isScaleThumb = false;
                C7873Wja3o2vx62 wja3o2vx622 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx622);
                wja3o2vx622.OooOO0O();
            }
        }
    }

    public final void DxDJysLV5r() {
        if (OyIbF7L6XB() && this.stepsDrawableId != 0 && this.stepsBitmapLists.isEmpty()) {
            Bitmap DxDJysLV5r = C7871DxDJysLV5r.DxDJysLV5r(getContext(), (int) this.stepsWidth, (int) this.stepsHeight, this.stepsDrawableId);
            int i = this.steps;
            if (i >= 0) {
                int i2 = 0;
                while (true) {
                    this.stepsBitmapLists.add(DxDJysLV5r);
                    if (i2 != i) {
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final float HISPj7KHQ7(float f) {
        C7873Wja3o2vx62 wja3o2vx62 = this.currTouchSB;
        float f2 = 0.0f;
        if (wja3o2vx62 == null) {
            return 0.0f;
        }
        int i = this.progressLeft;
        float f3 = ((f - ((float) i)) * 1.0f) / ((float) this.progressWidth);
        if (f >= ((float) i)) {
            f2 = f > ((float) this.progressRight) ? 1.0f : f3;
        }
        if (this.seekBarMode != 2) {
            return f2;
        }
        C7873Wja3o2vx62 wja3o2vx622 = this.leftSB;
        if (wja3o2vx62 == wja3o2vx622) {
            C7873Wja3o2vx62 wja3o2vx623 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx623);
            if (f2 <= wja3o2vx623.BsUTWEAMAI() - this.reservePercent) {
                return f2;
            }
            C7873Wja3o2vx62 wja3o2vx624 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx624);
            return wja3o2vx624.BsUTWEAMAI() - this.reservePercent;
        } else if (wja3o2vx62 != this.rightSB) {
            return f2;
        } else {
            C8255OooO0o0.OooOO0(wja3o2vx622);
            if (f2 >= wja3o2vx622.BsUTWEAMAI() + this.reservePercent) {
                return f2;
            }
            C7873Wja3o2vx62 wja3o2vx625 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx625);
            return wja3o2vx625.BsUTWEAMAI() + this.reservePercent;
        }
    }

    public final boolean OyIbF7L6XB() {
        return this.steps >= 1 && this.stepsHeight > 0.0f && this.stepsWidth > 0.0f;
    }

    public final void R7N8DF4OVS() {
        C7873Wja3o2vx62 wja3o2vx62 = this.currTouchSB;
        if (wja3o2vx62 != null) {
            C8255OooO0o0.OooOO0(wja3o2vx62);
            if (wja3o2vx62.OooO0o0() > 1.0f && !this.isScaleThumb) {
                this.isScaleThumb = true;
                C7873Wja3o2vx62 wja3o2vx622 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx622);
                wja3o2vx622.OooOO0o();
            }
        }
    }

    public final void SJowARcXwM(float f, float f2, float f3) {
        if (f2 <= f) {
            throw new IllegalArgumentException(("setRange() max must be greater than min ! #max:" + f2 + " #min:" + f).toString());
        } else if (f3 >= 0.0f) {
            float f4 = f2 - f;
            if (f3 < f4) {
                this.maxProgress = f2;
                this.minProgress = f;
                this.minInterval = f3;
                this.reservePercent = f3 / f4;
                if (this.seekBarMode == 2) {
                    C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
                    C8255OooO0o0.OooOO0(wja3o2vx62);
                    if (wja3o2vx62.BsUTWEAMAI() + this.reservePercent <= 1.0f) {
                        C7873Wja3o2vx62 wja3o2vx622 = this.leftSB;
                        C8255OooO0o0.OooOO0(wja3o2vx622);
                        float BsUTWEAMAI = wja3o2vx622.BsUTWEAMAI() + this.reservePercent;
                        C7873Wja3o2vx62 wja3o2vx623 = this.rightSB;
                        C8255OooO0o0.OooOO0(wja3o2vx623);
                        if (BsUTWEAMAI > wja3o2vx623.BsUTWEAMAI()) {
                            C7873Wja3o2vx62 wja3o2vx624 = this.rightSB;
                            C8255OooO0o0.OooOO0(wja3o2vx624);
                            C7873Wja3o2vx62 wja3o2vx625 = this.leftSB;
                            C8255OooO0o0.OooOO0(wja3o2vx625);
                            wja3o2vx624.OooOOO(wja3o2vx625.BsUTWEAMAI() + this.reservePercent);
                        }
                    }
                    C7873Wja3o2vx62 wja3o2vx626 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx626);
                    if (wja3o2vx626.BsUTWEAMAI() - this.reservePercent >= 0.0f) {
                        C7873Wja3o2vx62 wja3o2vx627 = this.rightSB;
                        C8255OooO0o0.OooOO0(wja3o2vx627);
                        float BsUTWEAMAI2 = wja3o2vx627.BsUTWEAMAI() - this.reservePercent;
                        C7873Wja3o2vx62 wja3o2vx628 = this.leftSB;
                        C8255OooO0o0.OooOO0(wja3o2vx628);
                        if (BsUTWEAMAI2 < wja3o2vx628.BsUTWEAMAI()) {
                            C7873Wja3o2vx62 wja3o2vx629 = this.leftSB;
                            C8255OooO0o0.OooOO0(wja3o2vx629);
                            C7873Wja3o2vx62 wja3o2vx6210 = this.rightSB;
                            C8255OooO0o0.OooOO0(wja3o2vx6210);
                            wja3o2vx629.OooOOO(wja3o2vx6210.BsUTWEAMAI() - this.reservePercent);
                        }
                    }
                }
                invalidate();
                return;
            }
            throw new IllegalArgumentException(("setRange() interval must be less than (max - min) ! #minInterval:" + f3 + " #max - min:" + f4).toString());
        } else {
            throw new IllegalArgumentException(("setRange() interval must be greater than zero ! #minInterval:" + f3).toString());
        }
    }

    public final void Wja3o2vx62(boolean z) {
        C7873Wja3o2vx62 wja3o2vx62;
        boolean z2 = false;
        if (!z || (wja3o2vx62 = this.currTouchSB) == null) {
            C7873Wja3o2vx62 wja3o2vx622 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            wja3o2vx622.OooOOO0(false);
            if (this.seekBarMode == 2) {
                C7873Wja3o2vx62 wja3o2vx623 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx623);
                wja3o2vx623.OooOOO0(false);
                return;
            }
            return;
        }
        C7873Wja3o2vx62 wja3o2vx624 = this.leftSB;
        if (wja3o2vx62 == wja3o2vx624) {
            z2 = true;
        }
        C8255OooO0o0.OooOO0(wja3o2vx624);
        wja3o2vx624.OooOOO0(z2);
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx625 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx625);
            wja3o2vx625.OooOOO0(!z2);
        }
    }

    public final void cWbN6pumKk(float f, float f2) {
        double d = (double) f;
        double d2 = (double) f2;
        float min = (float) Math.min(d, d2);
        float max = (float) Math.max((double) min, d2);
        float f3 = this.minInterval;
        if (max - min < f3) {
            if (min - this.minProgress > this.maxProgress - max) {
                min = max - f3;
            } else {
                max = min + f3;
            }
        }
        float f4 = this.minProgress;
        if (min >= f4) {
            float f5 = this.maxProgress;
            if (max <= f5) {
                float f6 = f5 - f4;
                C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx62);
                double d3 = (double) f6;
                wja3o2vx62.OooOOO((float) (Math.abs((double) (min - this.minProgress)) / d3));
                if (this.seekBarMode == 2) {
                    C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx622);
                    wja3o2vx622.OooOOO((float) (Math.abs((double) (max - this.minProgress)) / d3));
                }
                C7872HISPj7KHQ7 hISPj7KHQ7 = this.callback;
                if (hISPj7KHQ7 != null) {
                    C8255OooO0o0.OooOO0(hISPj7KHQ7);
                    hISPj7KHQ7.onRangeChanged(this, min, max, false);
                }
                invalidate();
                return;
            }
            throw new IllegalArgumentException(("setProgress() max > (preset max - offsetValue) . #max:" + max + " #preset max:" + max).toString());
        }
        throw new IllegalArgumentException(("setProgress() min < (preset min - offsetValue) . #min:" + min + " #preset min:" + max).toString());
    }

    public final void eyd3OXAZgV() {
        if (this.progressBitmap == null) {
            this.progressBitmap = C7871DxDJysLV5r.DxDJysLV5r(getContext(), this.progressWidth, this.progressHeight, this.progressDrawableId);
        }
        if (this.progressDefaultBitmap == null) {
            this.progressDefaultBitmap = C7871DxDJysLV5r.DxDJysLV5r(getContext(), this.progressWidth, this.progressHeight, this.progressDefaultDrawableId);
        }
    }

    @Nullable
    public final C7873Wja3o2vx62 getCurrTouchSB() {
        return this.currTouchSB;
    }

    public final int getGravity() {
        return this.gravity;
    }

    @Nullable
    public final C7873Wja3o2vx62 getLeftSB() {
        return this.leftSB;
    }

    @NotNull
    public final C7873Wja3o2vx62 getLeftSeekBar() {
        C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        return wja3o2vx62;
    }

    public final float getMaxProgress() {
        return this.maxProgress;
    }

    public final float getMinInterval() {
        return this.minInterval;
    }

    public final float getMinProgress() {
        return this.minProgress;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    @Nullable
    public final Bitmap getProgressBitmap() {
        return this.progressBitmap;
    }

    public final int getProgressBottom() {
        return this.progressBottom;
    }

    public final int getProgressColor() {
        return this.progressColor;
    }

    @Nullable
    public final Bitmap getProgressDefaultBitmap() {
        return this.progressDefaultBitmap;
    }

    public final int getProgressDefaultColor() {
        return this.progressDefaultColor;
    }

    public final int getProgressDefaultDrawableId() {
        return this.progressDefaultDrawableId;
    }

    @NotNull
    public final RectF getProgressDefaultDstRect() {
        return this.progressDefaultDstRect;
    }

    public final int getProgressDrawableId() {
        return this.progressDrawableId;
    }

    @NotNull
    public final RectF getProgressDstRect() {
        return this.progressDstRect;
    }

    public final int getProgressHeight() {
        return this.progressHeight;
    }

    public final int getProgressLeft() {
        return this.progressLeft;
    }

    public final int getProgressPaddingRight() {
        return this.progressPaddingRight;
    }

    public final float getProgressRadius() {
        return this.progressRadius;
    }

    public final int getProgressRight() {
        return this.progressRight;
    }

    @NotNull
    public final Rect getProgressSrcRect() {
        return this.progressSrcRect;
    }

    public final int getProgressTop() {
        return this.progressTop;
    }

    public final int getProgressWidth() {
        return this.progressWidth;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0OOo0O.eyd3OXAZgV, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v6, types: [oOOO0O0O.oO0OOo0O.eyd3OXAZgV, java.lang.Object] */
    @NotNull
    public final C7874eyd3OXAZgV[] getRangeSeekBarState() {
        ? obj = new Object();
        C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        obj.R7N8DF4OVS(wja3o2vx62.OooO00o());
        obj.eyd3OXAZgV(String.valueOf(obj.Wja3o2vx62()));
        if (C7871DxDJysLV5r.HISPj7KHQ7(obj.Wja3o2vx62(), this.minProgress) == 0) {
            obj.BsUTWEAMAI();
        } else if (C7871DxDJysLV5r.HISPj7KHQ7(obj.Wja3o2vx62(), this.maxProgress) == 0) {
            obj.DxDJysLV5r();
        }
        ? obj2 = new Object();
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            obj2.R7N8DF4OVS(wja3o2vx622.OooO00o());
            obj2.eyd3OXAZgV(String.valueOf(obj2.Wja3o2vx62()));
            C7873Wja3o2vx62 wja3o2vx623 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx623);
            if (C7871DxDJysLV5r.HISPj7KHQ7(wja3o2vx623.BsUTWEAMAI(), this.minProgress) == 0) {
                obj2.BsUTWEAMAI();
            } else {
                C7873Wja3o2vx62 wja3o2vx624 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx624);
                if (C7871DxDJysLV5r.HISPj7KHQ7(wja3o2vx624.BsUTWEAMAI(), this.maxProgress) == 0) {
                    obj2.DxDJysLV5r();
                }
            }
        }
        return new C7874eyd3OXAZgV[]{obj, obj2};
    }

    public final float getRawHeight() {
        if (this.seekBarMode == 1) {
            C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx62);
            float OooO0OO = wja3o2vx62.OooO0OO();
            if (this.tickMarkLayoutGravity != 1 || this.tickMarkTextArray == null) {
                return OooO0OO;
            }
            C7873Wja3o2vx62 wja3o2vx622 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            float f = (float) 2;
            C7873Wja3o2vx62 wja3o2vx623 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx623);
            return (((float) this.progressHeight) / 2.0f) + (OooO0OO - (wja3o2vx623.OooO0Oo() / f)) + ((float) Math.max((double) ((wja3o2vx622.OooO0Oo() - ((float) this.progressHeight)) / f), (double) getTickMarkRawHeight()));
        }
        C7873Wja3o2vx62 wja3o2vx624 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx624);
        double OooO0OO2 = (double) wja3o2vx624.OooO0OO();
        C7873Wja3o2vx62 wja3o2vx625 = this.rightSB;
        C8255OooO0o0.OooOO0(wja3o2vx625);
        float max = (float) Math.max(OooO0OO2, (double) wja3o2vx625.OooO0OO());
        if (this.tickMarkLayoutGravity != 1 || this.tickMarkTextArray == null) {
            return max;
        }
        C7873Wja3o2vx62 wja3o2vx626 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx626);
        C7873Wja3o2vx62 wja3o2vx627 = this.rightSB;
        C8255OooO0o0.OooOO0(wja3o2vx627);
        float max2 = (float) Math.max((double) wja3o2vx626.OooO0Oo(), (double) wja3o2vx627.OooO0Oo());
        float f2 = (float) 2;
        return (((float) this.progressHeight) / 2.0f) + (max - (max2 / f2)) + ((float) Math.max((double) ((max2 - ((float) this.progressHeight)) / f2), (double) getTickMarkRawHeight()));
    }

    public final float getReservePercent() {
        return this.reservePercent;
    }

    @Nullable
    public final C7873Wja3o2vx62 getRightSB() {
        return this.rightSB;
    }

    @NotNull
    public final C7873Wja3o2vx62 getRightSeekBar() {
        C7873Wja3o2vx62 wja3o2vx62 = this.rightSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        return wja3o2vx62;
    }

    public final int getSeekBarMode() {
        return this.seekBarMode;
    }

    @NotNull
    public final RectF getStepDivRect() {
        return this.stepDivRect;
    }

    public final int getSteps() {
        return this.steps;
    }

    @NotNull
    public final List<Bitmap> getStepsBitmapLists() {
        return this.stepsBitmapLists;
    }

    @NotNull
    public final List<Bitmap> getStepsBitmapsList() {
        return this.stepsBitmapLists;
    }

    public final int getStepsColor() {
        return this.stepsColor;
    }

    public final int getStepsDrawableId() {
        return this.stepsDrawableId;
    }

    public final float getStepsHeight() {
        return this.stepsHeight;
    }

    public final float getStepsRadius() {
        return this.stepsRadius;
    }

    public final float getStepsWidth() {
        return this.stepsWidth;
    }

    public final int getTickMarkGravity() {
        return this.tickMarkGravity;
    }

    public final int getTickMarkInRangeTextColor() {
        return this.tickMarkInRangeTextColor;
    }

    public final int getTickMarkLayoutGravity() {
        return this.tickMarkLayoutGravity;
    }

    public final int getTickMarkMode() {
        return this.tickMarkMode;
    }

    public final int getTickMarkRawHeight() {
        CharSequence[] charSequenceArr = this.tickMarkTextArray;
        if (charSequenceArr == null) {
            return 0;
        }
        C8255OooO0o0.OooOO0(charSequenceArr);
        if (charSequenceArr.length <= 0) {
            return 0;
        }
        int i = this.tickMarkTextMargin;
        CharSequence[] charSequenceArr2 = this.tickMarkTextArray;
        C8255OooO0o0.OooOO0(charSequenceArr2);
        String valueOf = String.valueOf(charSequenceArr2[0]);
        Paint paint2 = new Paint();
        Rect rect = new Rect();
        paint2.setTextSize((float) this.tickMarkTextSize);
        paint2.getTextBounds(valueOf, 0, valueOf.length(), rect);
        paint2.reset();
        return rect.height() + i + 3;
    }

    @Nullable
    public final CharSequence[] getTickMarkTextArray() {
        return this.tickMarkTextArray;
    }

    public final int getTickMarkTextColor() {
        return this.tickMarkTextColor;
    }

    public final int getTickMarkTextMargin() {
        return this.tickMarkTextMargin;
    }

    @NotNull
    public final Rect getTickMarkTextRect() {
        return this.tickMarkTextRect;
    }

    public final int getTickMarkTextSize() {
        return this.tickMarkTextSize;
    }

    public final float getTouchDownX() {
        return this.touchDownX;
    }

    public final float getTouchDownY() {
        return this.touchDownY;
    }

    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        Canvas canvas2 = canvas;
        C8255OooO0o0.OooOOO0(canvas2, "canvas");
        super.onDraw(canvas);
        Paint paint2 = this.paint;
        C8255OooO0o0.OooOOO0(paint2, "paint");
        CharSequence[] charSequenceArr = this.tickMarkTextArray;
        int i3 = 0;
        if (charSequenceArr != null) {
            int length = this.progressWidth / (charSequenceArr.length - 1);
            CharSequence[] charSequenceArr2 = this.tickMarkTextArray;
            C8255OooO0o0.OooOO0(charSequenceArr2);
            int length2 = charSequenceArr2.length;
            int i4 = 0;
            while (i4 < length2) {
                CharSequence[] charSequenceArr3 = this.tickMarkTextArray;
                C8255OooO0o0.OooOO0(charSequenceArr3);
                String valueOf = String.valueOf(charSequenceArr3[i4]);
                if (!TextUtils.isEmpty(valueOf)) {
                    paint2.getTextBounds(valueOf, i3, valueOf.length(), this.tickMarkTextRect);
                    paint2.setColor(this.tickMarkTextColor);
                    if (this.tickMarkMode == 1) {
                        int i5 = this.tickMarkGravity;
                        if (i5 == 2) {
                            i2 = ((i4 * length) + this.progressLeft) - this.tickMarkTextRect.width();
                        } else if (i5 == 1) {
                            f = ((float) ((i4 * length) + this.progressLeft)) - (((float) this.tickMarkTextRect.width()) / 2.0f);
                        } else {
                            i2 = (i4 * length) + this.progressLeft;
                        }
                        f = (float) i2;
                    } else {
                        try {
                            f2 = Float.parseFloat(valueOf);
                        } catch (NumberFormatException unused) {
                            f2 = 0.0f;
                        }
                        C7874eyd3OXAZgV[] rangeSeekBarState = getRangeSeekBarState();
                        C7874eyd3OXAZgV eyd3oxazgv = rangeSeekBarState[i3];
                        C8255OooO0o0.OooOO0(eyd3oxazgv);
                        float Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62();
                        float f3 = (float) 1000000;
                        float f4 = f2 * f3;
                        int round = Math.round(f4);
                        int round2 = Math.round(Wja3o2vx62 * f3);
                        if (round > round2 || round >= round2) {
                            C7874eyd3OXAZgV eyd3oxazgv2 = rangeSeekBarState[1];
                            C8255OooO0o0.OooOO0(eyd3oxazgv2);
                            if (Math.round(f4) <= Math.round(eyd3oxazgv2.Wja3o2vx62() * f3) && this.seekBarMode == 2) {
                                paint2.setColor(this.tickMarkInRangeTextColor);
                            }
                        }
                        float f5 = this.minProgress;
                        f = ((((f2 - f5) * ((float) this.progressWidth)) / (this.maxProgress - f5)) + ((float) this.progressLeft)) - (((float) this.tickMarkTextRect.width()) / 2.0f);
                    }
                    canvas2.drawText(valueOf, f, this.tickMarkLayoutGravity == 0 ? (float) (this.progressTop - this.tickMarkTextMargin) : (float) (this.tickMarkTextRect.height() + this.progressBottom + this.tickMarkTextMargin), paint2);
                }
                i4++;
                i3 = 0;
            }
        }
        Paint paint3 = this.paint;
        C8255OooO0o0.OooOOO0(paint3, "paint");
        Bitmap bitmap = this.progressDefaultBitmap;
        if (bitmap != null && !bitmap.isRecycled() && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            Bitmap bitmap2 = this.progressDefaultBitmap;
            C8255OooO0o0.OooOO0(bitmap2);
            canvas2.drawBitmap(bitmap2, (Rect) null, this.progressDefaultDstRect, paint3);
        } else {
            paint3.setColor(this.progressDefaultColor);
            RectF rectF = this.progressDefaultDstRect;
            float f6 = this.progressRadius;
            canvas2.drawRoundRect(rectF, f6, f6, paint3);
        }
        if (this.seekBarMode == 2) {
            RectF rectF2 = this.progressDstRect;
            rectF2.top = (float) this.progressTop;
            C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx62);
            C7873Wja3o2vx62 wja3o2vx622 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            float OooO0o = (wja3o2vx622.OooO0o() / 2.0f) + ((float) wja3o2vx62.SJowARcXwM());
            C7873Wja3o2vx62 wja3o2vx623 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx623);
            rectF2.left = (wja3o2vx623.BsUTWEAMAI() * ((float) this.progressWidth)) + OooO0o;
            RectF rectF3 = this.progressDstRect;
            C7873Wja3o2vx62 wja3o2vx624 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx624);
            C7873Wja3o2vx62 wja3o2vx625 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx625);
            float OooO0o2 = (wja3o2vx625.OooO0o() / 2.0f) + ((float) wja3o2vx624.SJowARcXwM());
            C7873Wja3o2vx62 wja3o2vx626 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx626);
            rectF3.right = (wja3o2vx626.BsUTWEAMAI() * ((float) this.progressWidth)) + OooO0o2;
            this.progressDstRect.bottom = (float) this.progressBottom;
        } else {
            RectF rectF4 = this.progressDstRect;
            rectF4.top = (float) this.progressTop;
            C7873Wja3o2vx62 wja3o2vx627 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx627);
            C7873Wja3o2vx62 wja3o2vx628 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx628);
            rectF4.left = (wja3o2vx628.OooO0o() / 2.0f) + ((float) wja3o2vx627.SJowARcXwM());
            RectF rectF5 = this.progressDstRect;
            C7873Wja3o2vx62 wja3o2vx629 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx629);
            C7873Wja3o2vx62 wja3o2vx6210 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx6210);
            float OooO0o3 = (wja3o2vx6210.OooO0o() / 2.0f) + ((float) wja3o2vx629.SJowARcXwM());
            C7873Wja3o2vx62 wja3o2vx6211 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx6211);
            rectF5.right = (wja3o2vx6211.BsUTWEAMAI() * ((float) this.progressWidth)) + OooO0o3;
            this.progressDstRect.bottom = (float) this.progressBottom;
        }
        Bitmap bitmap3 = this.progressBitmap;
        if (bitmap3 == null || bitmap3.isRecycled() || bitmap3.getWidth() <= 0 || bitmap3.getHeight() <= 0) {
            i = 0;
            paint3.setColor(this.progressColor);
            RectF rectF6 = this.progressDstRect;
            float f7 = this.progressRadius;
            canvas2.drawRoundRect(rectF6, f7, f7, paint3);
        } else {
            Rect rect = this.progressSrcRect;
            rect.top = 0;
            Bitmap bitmap4 = this.progressBitmap;
            C8255OooO0o0.OooOO0(bitmap4);
            rect.bottom = bitmap4.getHeight();
            Bitmap bitmap5 = this.progressBitmap;
            C8255OooO0o0.OooOO0(bitmap5);
            int width = bitmap5.getWidth();
            if (this.seekBarMode == 2) {
                Rect rect2 = this.progressSrcRect;
                float f8 = (float) width;
                C7873Wja3o2vx62 wja3o2vx6212 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx6212);
                rect2.left = (int) (wja3o2vx6212.BsUTWEAMAI() * f8);
                Rect rect3 = this.progressSrcRect;
                C7873Wja3o2vx62 wja3o2vx6213 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx6213);
                rect3.right = (int) (wja3o2vx6213.BsUTWEAMAI() * f8);
                i = 0;
            } else {
                Rect rect4 = this.progressSrcRect;
                i = 0;
                rect4.left = 0;
                C7873Wja3o2vx62 wja3o2vx6214 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx6214);
                rect4.right = (int) (wja3o2vx6214.BsUTWEAMAI() * ((float) width));
            }
            Bitmap bitmap6 = this.progressBitmap;
            C8255OooO0o0.OooOO0(bitmap6);
            canvas2.drawBitmap(bitmap6, this.progressSrcRect, this.progressDstRect, (Paint) null);
        }
        Paint paint4 = this.paint;
        C8255OooO0o0.OooOOO0(paint4, "paint");
        if (OyIbF7L6XB()) {
            int i6 = this.progressWidth;
            int i7 = this.steps;
            int i8 = i6 / i7;
            float f9 = (this.stepsHeight - ((float) this.progressHeight)) / 2.0f;
            if (i7 >= 0) {
                while (true) {
                    float f10 = (float) ((i * i8) + this.progressLeft);
                    float f11 = this.stepsWidth;
                    float f12 = f10 - (f11 / 2.0f);
                    this.stepDivRect.set(f12, ((float) this.progressTop) - f9, f11 + f12, ((float) this.progressBottom) + f9);
                    if (this.stepsBitmapLists.isEmpty() || this.stepsBitmapLists.size() <= i) {
                        paint4.setColor(this.stepsColor);
                        RectF rectF7 = this.stepDivRect;
                        float f13 = this.stepsRadius;
                        canvas2.drawRoundRect(rectF7, f13, f13, paint4);
                    } else {
                        Bitmap bitmap7 = this.stepsBitmapLists.get(i);
                        C8255OooO0o0.OooOO0(bitmap7);
                        canvas2.drawBitmap(bitmap7, (Rect) null, this.stepDivRect, paint4);
                    }
                    if (i == i7) {
                        break;
                    }
                    i++;
                }
            }
        }
        C7873Wja3o2vx62 wja3o2vx6215 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx6215);
        if (wja3o2vx6215.cWbN6pumKk() == 3) {
            C7873Wja3o2vx62 wja3o2vx6216 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx6216);
            wja3o2vx6216.OooOOoo(true);
        }
        C7873Wja3o2vx62 wja3o2vx6217 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx6217);
        wja3o2vx6217.eyd3OXAZgV(canvas2);
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx6218 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx6218);
            if (wja3o2vx6218.cWbN6pumKk() == 3) {
                C7873Wja3o2vx62 wja3o2vx6219 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx6219);
                wja3o2vx6219.OooOOoo(true);
            }
            C7873Wja3o2vx62 wja3o2vx6220 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx6220);
            wja3o2vx6220.eyd3OXAZgV(canvas2);
        }
    }

    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == 1073741824) {
            i3 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        } else if (mode == Integer.MIN_VALUE && (getParent() instanceof ViewGroup) && size == -1) {
            ViewParent parent = getParent();
            C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            i3 = View.MeasureSpec.makeMeasureSpec(((ViewGroup) parent).getMeasuredHeight(), Integer.MIN_VALUE);
        } else {
            if (this.gravity != 2) {
                i4 = (int) getRawHeight();
            } else if (this.tickMarkTextArray == null || this.tickMarkLayoutGravity != 1) {
                double d = (double) 2;
                double rawHeight = (double) getRawHeight();
                C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx62);
                double OooO0Oo = (double) wja3o2vx62.OooO0Oo();
                C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx622);
                i4 = (int) ((rawHeight - (Math.max(OooO0Oo, (double) wja3o2vx622.OooO0Oo()) / d)) * d);
            } else {
                i4 = (int) ((getRawHeight() - ((float) getTickMarkRawHeight())) * ((float) 2));
            }
            i3 = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        }
        super.onMeasure(i, i3);
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        try {
            C8255OooO0o0.OooOO0O(parcelable, "null cannot be cast to non-null type com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.SavedState");
            SavedState savedState = (SavedState) parcelable;
            super.onRestoreInstanceState(savedState.getSuperState());
            SJowARcXwM(savedState.R7N8DF4OVS(), savedState.BsUTWEAMAI(), savedState.cWbN6pumKk());
            cWbN6pumKk(savedState.eyd3OXAZgV(), savedState.HISPj7KHQ7());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, com.pdf.read.view.pdfreader.pdfviewer.editor.customviews.seekbar.SavedState] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.OooO0OO(this.minProgress);
        baseSavedState.OooO00o(this.maxProgress);
        baseSavedState.OooO0Oo(this.minInterval);
        C7874eyd3OXAZgV[] rangeSeekBarState = getRangeSeekBarState();
        C7874eyd3OXAZgV eyd3oxazgv = rangeSeekBarState[0];
        C8255OooO0o0.OooOO0(eyd3oxazgv);
        baseSavedState.OyIbF7L6XB(eyd3oxazgv.Wja3o2vx62());
        C7874eyd3OXAZgV eyd3oxazgv2 = rangeSeekBarState[1];
        C8255OooO0o0.OooOO0(eyd3oxazgv2);
        baseSavedState.SJowARcXwM(eyd3oxazgv2.Wja3o2vx62());
        return baseSavedState;
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        float f;
        super.onSizeChanged(i, i2, i3, i4);
        int paddingBottom = (i2 - getPaddingBottom()) - getPaddingTop();
        if (i2 > 0) {
            int i5 = this.gravity;
            if (i5 == 0) {
                C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx62);
                if (wja3o2vx62.cWbN6pumKk() == 1) {
                    C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx622);
                    if (wja3o2vx622.cWbN6pumKk() == 1) {
                        f = 0.0f;
                        C7873Wja3o2vx62 wja3o2vx623 = this.leftSB;
                        C8255OooO0o0.OooOO0(wja3o2vx623);
                        double OooO0Oo = (double) wja3o2vx623.OooO0Oo();
                        C7873Wja3o2vx62 wja3o2vx624 = this.rightSB;
                        C8255OooO0o0.OooOO0(wja3o2vx624);
                        float f2 = (float) this.progressHeight;
                        float max = ((float) Math.max(OooO0Oo, (double) wja3o2vx624.OooO0Oo())) - (f2 / 2.0f);
                        this.progressTop = (int) (((max - f2) / 2.0f) + f);
                        if (this.tickMarkTextArray != null && this.tickMarkLayoutGravity == 0) {
                            this.progressTop = (int) Math.max((double) getTickMarkRawHeight(), (double) (((max - ((float) this.progressHeight)) / 2.0f) + f));
                        }
                        this.progressBottom = this.progressTop + this.progressHeight;
                    }
                }
                C7873Wja3o2vx62 wja3o2vx625 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx625);
                C7873Wja3o2vx62 wja3o2vx626 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx626);
                f = (float) Math.max((double) wja3o2vx625.R7N8DF4OVS(), (double) wja3o2vx626.R7N8DF4OVS());
                C7873Wja3o2vx62 wja3o2vx6232 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx6232);
                double OooO0Oo2 = (double) wja3o2vx6232.OooO0Oo();
                C7873Wja3o2vx62 wja3o2vx6242 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx6242);
                float f22 = (float) this.progressHeight;
                float max2 = ((float) Math.max(OooO0Oo2, (double) wja3o2vx6242.OooO0Oo())) - (f22 / 2.0f);
                this.progressTop = (int) (((max2 - f22) / 2.0f) + f);
                this.progressTop = (int) Math.max((double) getTickMarkRawHeight(), (double) (((max2 - ((float) this.progressHeight)) / 2.0f) + f));
                this.progressBottom = this.progressTop + this.progressHeight;
            } else if (i5 == 1) {
                if (this.tickMarkTextArray == null || this.tickMarkLayoutGravity != 1) {
                    C7873Wja3o2vx62 wja3o2vx627 = this.leftSB;
                    C8255OooO0o0.OooOO0(wja3o2vx627);
                    double OooO0Oo3 = (double) wja3o2vx627.OooO0Oo();
                    C7873Wja3o2vx62 wja3o2vx628 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx628);
                    this.progressBottom = (int) ((((double) paddingBottom) - (Math.max(OooO0Oo3, (double) wja3o2vx628.OooO0Oo()) / ((double) 2.0f))) + ((double) (((float) this.progressHeight) / 2.0f)));
                } else {
                    this.progressBottom = paddingBottom - getTickMarkRawHeight();
                }
                this.progressTop = this.progressBottom - this.progressHeight;
            } else {
                int i6 = this.progressHeight;
                int i7 = (paddingBottom - i6) / 2;
                this.progressTop = i7;
                this.progressBottom = i7 + i6;
            }
            C7873Wja3o2vx62 wja3o2vx629 = this.leftSB;
            C8255OooO0o0.OooOO0(wja3o2vx629);
            C7873Wja3o2vx62 wja3o2vx6210 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx6210);
            int max3 = ((int) Math.max((double) wja3o2vx629.OooO0o(), (double) wja3o2vx6210.OooO0o())) / 2;
            this.progressLeft = getPaddingLeft() + max3;
            int paddingRight = (i - max3) - getPaddingRight();
            this.progressRight = paddingRight;
            int i8 = this.progressLeft;
            this.progressWidth = paddingRight - i8;
            this.progressDefaultDstRect.set((float) i8, (float) this.progressTop, (float) paddingRight, (float) this.progressBottom);
            this.progressPaddingRight = i - this.progressRight;
            if (this.progressRadius <= 0.0f) {
                this.progressRadius = (float) ((int) (((float) (this.progressBottom - this.progressTop)) * 0.45f));
            }
            eyd3OXAZgV();
        }
        SJowARcXwM(this.minProgress, this.maxProgress, this.minInterval);
        int i9 = (this.progressBottom + this.progressTop) / 2;
        C7873Wja3o2vx62 wja3o2vx6211 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx6211);
        wja3o2vx6211.OooOO0(this.progressLeft, i9);
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx6212 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx6212);
            wja3o2vx6212.OooOO0(this.progressLeft, i9);
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C8255OooO0o0.OooOOO0(motionEvent, NotificationCompat.CATEGORY_EVENT);
        boolean z = true;
        if (!this.isEnable) {
            return true;
        }
        int action = motionEvent.getAction();
        float f = 1.0f;
        boolean z2 = false;
        if (action != 0) {
            if (action == 1) {
                if (OyIbF7L6XB() && this.isStepsAutoBonding) {
                    float HISPj7KHQ7 = HISPj7KHQ7(motionEvent.getX());
                    float f2 = 1.0f / ((float) this.steps);
                    int intValue = new BigDecimal((double) (HISPj7KHQ7 / f2)).setScale(0, RoundingMode.HALF_UP).intValue();
                    C7873Wja3o2vx62 wja3o2vx62 = this.currTouchSB;
                    C8255OooO0o0.OooOO0(wja3o2vx62);
                    wja3o2vx62.OooOo0O(((float) intValue) * f2);
                }
                if (this.seekBarMode == 2) {
                    C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx622);
                    wja3o2vx622.OooOOoo(false);
                }
                C7873Wja3o2vx62 wja3o2vx623 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx623);
                wja3o2vx623.OooOOoo(false);
                C7873Wja3o2vx62 wja3o2vx624 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx624);
                wja3o2vx624.OooO();
                BsUTWEAMAI();
                if (this.callback != null) {
                    C7874eyd3OXAZgV[] rangeSeekBarState = getRangeSeekBarState();
                    C7872HISPj7KHQ7 hISPj7KHQ7 = this.callback;
                    C8255OooO0o0.OooOO0(hISPj7KHQ7);
                    C7874eyd3OXAZgV eyd3oxazgv = rangeSeekBarState[0];
                    C8255OooO0o0.OooOO0(eyd3oxazgv);
                    float Wja3o2vx62 = eyd3oxazgv.Wja3o2vx62();
                    C7874eyd3OXAZgV eyd3oxazgv2 = rangeSeekBarState[1];
                    C8255OooO0o0.OooOO0(eyd3oxazgv2);
                    hISPj7KHQ7.onRangeChanged(this, Wja3o2vx62, eyd3oxazgv2.Wja3o2vx62(), false);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                C7872HISPj7KHQ7 hISPj7KHQ72 = this.callback;
                if (hISPj7KHQ72 != null) {
                    C8255OooO0o0.OooOO0(hISPj7KHQ72);
                    if (this.currTouchSB != this.leftSB) {
                        z = false;
                    }
                    hISPj7KHQ72.onStopTrackingTouch(this, z);
                }
                Wja3o2vx62(false);
            } else if (action == 2) {
                float x = motionEvent.getX();
                if (this.seekBarMode == 2) {
                    C7873Wja3o2vx62 wja3o2vx625 = this.leftSB;
                    C8255OooO0o0.OooOO0(wja3o2vx625);
                    float BsUTWEAMAI = wja3o2vx625.BsUTWEAMAI();
                    C7873Wja3o2vx62 wja3o2vx626 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx626);
                    if (BsUTWEAMAI == wja3o2vx626.BsUTWEAMAI()) {
                        C7873Wja3o2vx62 wja3o2vx627 = this.currTouchSB;
                        C8255OooO0o0.OooOO0(wja3o2vx627);
                        wja3o2vx627.OooO();
                        C7872HISPj7KHQ7 hISPj7KHQ73 = this.callback;
                        if (hISPj7KHQ73 != null) {
                            C8255OooO0o0.OooOO0(hISPj7KHQ73);
                            hISPj7KHQ73.onStopTrackingTouch(this, this.currTouchSB == this.leftSB);
                        }
                        if (x - this.touchDownX > 0.0f) {
                            C7873Wja3o2vx62 wja3o2vx628 = this.currTouchSB;
                            if (wja3o2vx628 != this.rightSB) {
                                C8255OooO0o0.OooOO0(wja3o2vx628);
                                wja3o2vx628.OooOOoo(false);
                                BsUTWEAMAI();
                                this.currTouchSB = this.rightSB;
                            }
                        } else {
                            C7873Wja3o2vx62 wja3o2vx629 = this.currTouchSB;
                            if (wja3o2vx629 != this.leftSB) {
                                C8255OooO0o0.OooOO0(wja3o2vx629);
                                wja3o2vx629.OooOOoo(false);
                                BsUTWEAMAI();
                                this.currTouchSB = this.leftSB;
                            }
                        }
                        C7872HISPj7KHQ7 hISPj7KHQ74 = this.callback;
                        if (hISPj7KHQ74 != null) {
                            C8255OooO0o0.OooOO0(hISPj7KHQ74);
                            hISPj7KHQ74.onStartTrackingTouch(this, this.currTouchSB == this.leftSB);
                        }
                    }
                }
                R7N8DF4OVS();
                C7873Wja3o2vx62 wja3o2vx6210 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx6210);
                C7873Wja3o2vx62 wja3o2vx6211 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx6211);
                if (wja3o2vx6211.OyIbF7L6XB() < 1.0f) {
                    C7873Wja3o2vx62 wja3o2vx6212 = this.currTouchSB;
                    C8255OooO0o0.OooOO0(wja3o2vx6212);
                    f = wja3o2vx6212.OyIbF7L6XB() + 0.1f;
                }
                wja3o2vx6210.OooOOo(f);
                this.touchDownX = x;
                C7873Wja3o2vx62 wja3o2vx6213 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx6213);
                wja3o2vx6213.OooOo0O(HISPj7KHQ7(this.touchDownX));
                C7873Wja3o2vx62 wja3o2vx6214 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx6214);
                wja3o2vx6214.OooOOoo(true);
                if (this.callback != null) {
                    C7874eyd3OXAZgV[] rangeSeekBarState2 = getRangeSeekBarState();
                    C7872HISPj7KHQ7 hISPj7KHQ75 = this.callback;
                    C8255OooO0o0.OooOO0(hISPj7KHQ75);
                    C7874eyd3OXAZgV eyd3oxazgv3 = rangeSeekBarState2[0];
                    C8255OooO0o0.OooOO0(eyd3oxazgv3);
                    float Wja3o2vx622 = eyd3oxazgv3.Wja3o2vx62();
                    C7874eyd3OXAZgV eyd3oxazgv4 = rangeSeekBarState2[1];
                    C8255OooO0o0.OooOO0(eyd3oxazgv4);
                    hISPj7KHQ75.onRangeChanged(this, Wja3o2vx622, eyd3oxazgv4.Wja3o2vx62(), true);
                }
                invalidate();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                Wja3o2vx62(true);
            } else if (action == 3) {
                if (this.seekBarMode == 2) {
                    C7873Wja3o2vx62 wja3o2vx6215 = this.rightSB;
                    C8255OooO0o0.OooOO0(wja3o2vx6215);
                    wja3o2vx6215.OooOOoo(false);
                }
                C7873Wja3o2vx62 wja3o2vx6216 = this.currTouchSB;
                if (wja3o2vx6216 == this.leftSB) {
                    BsUTWEAMAI();
                } else if (wja3o2vx6216 == this.rightSB) {
                    BsUTWEAMAI();
                }
                C7873Wja3o2vx62 wja3o2vx6217 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx6217);
                wja3o2vx6217.OooOOoo(false);
                if (this.callback != null) {
                    C7874eyd3OXAZgV[] rangeSeekBarState3 = getRangeSeekBarState();
                    C7872HISPj7KHQ7 hISPj7KHQ76 = this.callback;
                    C8255OooO0o0.OooOO0(hISPj7KHQ76);
                    C7874eyd3OXAZgV eyd3oxazgv5 = rangeSeekBarState3[0];
                    C8255OooO0o0.OooOO0(eyd3oxazgv5);
                    float Wja3o2vx623 = eyd3oxazgv5.Wja3o2vx62();
                    C7874eyd3OXAZgV eyd3oxazgv6 = rangeSeekBarState3[1];
                    C8255OooO0o0.OooOO0(eyd3oxazgv6);
                    hISPj7KHQ76.onRangeChanged(this, Wja3o2vx623, eyd3oxazgv6.Wja3o2vx62(), false);
                }
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                Wja3o2vx62(false);
            }
            return super.onTouchEvent(motionEvent);
        }
        this.touchDownX = motionEvent.getX();
        this.touchDownY = motionEvent.getY();
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx6218 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx6218);
            if (wja3o2vx6218.BsUTWEAMAI() >= 1.0f) {
                C7873Wja3o2vx62 wja3o2vx6219 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx6219);
                if (wja3o2vx6219.Wja3o2vx62(motionEvent.getX(), motionEvent.getY())) {
                    this.currTouchSB = this.leftSB;
                    R7N8DF4OVS();
                }
            }
            C7873Wja3o2vx62 wja3o2vx6220 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx6220);
            if (wja3o2vx6220.Wja3o2vx62(motionEvent.getX(), motionEvent.getY())) {
                this.currTouchSB = this.rightSB;
                R7N8DF4OVS();
            } else {
                float f3 = ((this.touchDownX - ((float) this.progressLeft)) * 1.0f) / ((float) this.progressWidth);
                C7873Wja3o2vx62 wja3o2vx6221 = this.leftSB;
                C8255OooO0o0.OooOO0(wja3o2vx6221);
                float abs = (float) Math.abs((double) (wja3o2vx6221.BsUTWEAMAI() - f3));
                C7873Wja3o2vx62 wja3o2vx6222 = this.rightSB;
                C8255OooO0o0.OooOO0(wja3o2vx6222);
                if (abs < ((float) Math.abs((double) (wja3o2vx6222.BsUTWEAMAI() - f3)))) {
                    this.currTouchSB = this.leftSB;
                } else {
                    this.currTouchSB = this.rightSB;
                }
                float HISPj7KHQ72 = HISPj7KHQ7(this.touchDownX);
                C7873Wja3o2vx62 wja3o2vx6223 = this.currTouchSB;
                C8255OooO0o0.OooOO0(wja3o2vx6223);
                wja3o2vx6223.OooOo0O(HISPj7KHQ72);
            }
        } else {
            this.currTouchSB = this.leftSB;
            R7N8DF4OVS();
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        C7872HISPj7KHQ7 hISPj7KHQ77 = this.callback;
        if (hISPj7KHQ77 != null) {
            C8255OooO0o0.OooOO0(hISPj7KHQ77);
            if (this.currTouchSB == this.leftSB) {
                z2 = true;
            }
            hISPj7KHQ77.onStartTrackingTouch(this, z2);
        }
        Wja3o2vx62(true);
        return true;
    }

    public final void setCurrTouchSB(@Nullable C7873Wja3o2vx62 wja3o2vx62) {
        this.currTouchSB = wja3o2vx62;
    }

    public final void setEnableThumbOverlap(boolean z) {
        this.isEnableThumbOverlap = z;
    }

    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.isEnable = z;
    }

    public final void setGravity(int i) {
        this.gravity = i;
    }

    public final void setIndicatorText(@Nullable String str) {
        C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        C8255OooO0o0.OooOO0(str);
        wja3o2vx62.OooOOOO(str);
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            wja3o2vx622.OooOOOO(str);
        }
    }

    public final void setIndicatorTextDecimalFormat(@Nullable String str) {
        C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        C8255OooO0o0.OooOO0(str);
        wja3o2vx62.OooOOOo(str);
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            wja3o2vx622.OooOOOo(str);
        }
    }

    public final void setIndicatorTextStringFormat(@Nullable String str) {
        C7873Wja3o2vx62 wja3o2vx62 = this.leftSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        C8255OooO0o0.OooOO0(str);
        wja3o2vx62.OooOOo0(str);
        if (this.seekBarMode == 2) {
            C7873Wja3o2vx62 wja3o2vx622 = this.rightSB;
            C8255OooO0o0.OooOO0(wja3o2vx622);
            wja3o2vx622.OooOOo0(str);
        }
    }

    public final void setLeftSB(@Nullable C7873Wja3o2vx62 wja3o2vx62) {
        this.leftSB = wja3o2vx62;
    }

    public final void setOnRangeChangedListener(@Nullable C7872HISPj7KHQ7 hISPj7KHQ7) {
        this.callback = hISPj7KHQ7;
    }

    public final void setPaint(@NotNull Paint paint2) {
        C8255OooO0o0.OooOOO0(paint2, "<set-?>");
        this.paint = paint2;
    }

    public final void setProgress(float f) {
        cWbN6pumKk(f, this.maxProgress);
    }

    public final void setProgressBitmap(@Nullable Bitmap bitmap) {
        this.progressBitmap = bitmap;
    }

    public final void setProgressBottom(int i) {
        this.progressBottom = i;
    }

    public final void setProgressColor(int i) {
        this.progressColor = i;
    }

    public final void setProgressDefaultBitmap(@Nullable Bitmap bitmap) {
        this.progressDefaultBitmap = bitmap;
    }

    public final void setProgressDefaultColor(int i) {
        this.progressDefaultColor = i;
    }

    public final void setProgressDefaultDrawableId(int i) {
        this.progressDefaultDrawableId = i;
        this.progressDefaultBitmap = null;
        eyd3OXAZgV();
    }

    public final void setProgressDefaultDstRect(@NotNull RectF rectF) {
        C8255OooO0o0.OooOOO0(rectF, "<set-?>");
        this.progressDefaultDstRect = rectF;
    }

    public final void setProgressDrawableId(int i) {
        this.progressDrawableId = i;
        this.progressBitmap = null;
        eyd3OXAZgV();
    }

    public final void setProgressDstRect(@NotNull RectF rectF) {
        C8255OooO0o0.OooOOO0(rectF, "<set-?>");
        this.progressDstRect = rectF;
    }

    public final void setProgressHeight(int i) {
        this.progressHeight = i;
    }

    public final void setProgressLeft(int i) {
        this.progressLeft = i;
    }

    public final void setProgressRadius(float f) {
        this.progressRadius = f;
    }

    public final void setProgressRight(int i) {
        this.progressRight = i;
    }

    public final void setProgressSrcRect(@NotNull Rect rect) {
        C8255OooO0o0.OooOOO0(rect, "<set-?>");
        this.progressSrcRect = rect;
    }

    public final void setProgressTop(int i) {
        this.progressTop = i;
    }

    public final void setProgressWidth(int i) {
        this.progressWidth = i;
    }

    public final void setReservePercent(float f) {
        this.reservePercent = f;
    }

    public final void setRightSB(@Nullable C7873Wja3o2vx62 wja3o2vx62) {
        this.rightSB = wja3o2vx62;
    }

    public final void setScaleThumb(boolean z) {
        this.isScaleThumb = z;
    }

    public final void setSeekBarMode(int i) {
        this.seekBarMode = i;
        C7873Wja3o2vx62 wja3o2vx62 = this.rightSB;
        C8255OooO0o0.OooOO0(wja3o2vx62);
        boolean z = true;
        if (i == 1) {
            z = false;
        }
        wja3o2vx62.OooOo0(z);
    }

    public final void setStepDivRect(@NotNull RectF rectF) {
        C8255OooO0o0.OooOOO0(rectF, "<set-?>");
        this.stepDivRect = rectF;
    }

    public final void setSteps(int i) {
        this.steps = i;
    }

    public final void setStepsAutoBonding(boolean z) {
        this.isStepsAutoBonding = z;
    }

    public final void setStepsBitmapLists(@NotNull List<Bitmap> list) {
        C8255OooO0o0.OooOOO0(list, "<set-?>");
        this.stepsBitmapLists = list;
    }

    public final void setStepsBitmaps(@NotNull List<Bitmap> list) {
        C8255OooO0o0.OooOOO0(list, "stepsBitmaps");
        if (list.isEmpty() || list.size() <= this.steps) {
            throw new IllegalArgumentException("stepsBitmaps must > steps !".toString());
        }
        this.stepsBitmapLists.clear();
        this.stepsBitmapLists.addAll(list);
    }

    public final void setStepsColor(int i) {
        this.stepsColor = i;
    }

    public final void setStepsDrawable(@NotNull List<Integer> list) {
        C8255OooO0o0.OooOOO0(list, "stepsDrawableIds");
        if (list.isEmpty() || list.size() <= this.steps) {
            throw new IllegalArgumentException("stepsDrawableIds must > steps !".toString());
        } else if (OyIbF7L6XB()) {
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Integer num = list.get(i);
                C8255OooO0o0.OooOO0(num);
                arrayList.add(C7871DxDJysLV5r.DxDJysLV5r(getContext(), (int) this.stepsWidth, (int) this.stepsHeight, num.intValue()));
            }
            setStepsBitmaps(arrayList);
        } else {
            throw new IllegalArgumentException("stepsWidth must > 0, stepsHeight must > 0,steps must > 0 First!!".toString());
        }
    }

    public final void setStepsDrawableId(int i) {
        this.stepsBitmapLists.clear();
        this.stepsDrawableId = i;
        DxDJysLV5r();
    }

    public final void setStepsHeight(float f) {
        this.stepsHeight = f;
    }

    public final void setStepsRadius(float f) {
        this.stepsRadius = f;
    }

    public final void setStepsWidth(float f) {
        this.stepsWidth = f;
    }

    public final void setTickMarkGravity(int i) {
        this.tickMarkGravity = i;
    }

    public final void setTickMarkInRangeTextColor(int i) {
        this.tickMarkInRangeTextColor = i;
    }

    public final void setTickMarkLayoutGravity(int i) {
        this.tickMarkLayoutGravity = i;
    }

    public final void setTickMarkMode(int i) {
        this.tickMarkMode = i;
    }

    public final void setTickMarkTextArray(@Nullable CharSequence[] charSequenceArr) {
        this.tickMarkTextArray = charSequenceArr;
    }

    public final void setTickMarkTextColor(int i) {
        this.tickMarkTextColor = i;
    }

    public final void setTickMarkTextMargin(int i) {
        this.tickMarkTextMargin = i;
    }

    public final void setTickMarkTextRect(@NotNull Rect rect) {
        C8255OooO0o0.OooOOO0(rect, "<set-?>");
        this.tickMarkTextRect = rect;
    }

    public final void setTickMarkTextSize(int i) {
        this.tickMarkTextSize = i;
    }

    public final void setTouchDownX(float f) {
        this.touchDownX = f;
    }

    public final void setTouchDownY(float f) {
        this.touchDownY = f;
    }

    public final void setTypeface(@Nullable Typeface typeface) {
        this.paint.setTypeface(typeface);
    }
}
