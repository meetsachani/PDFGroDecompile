package oOOO0O0O.o0o0OOO;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2397OooOo;

/* renamed from: oOOO0O0O.o0o0OOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6284eyd3OXAZgV extends Drawable {
    private final Rect mDrawRect;
    private final Matrix mShaderMatrix;
    @Nullable
    private C6283Wja3o2vx62 mShimmer;
    private final Paint mShimmerPaint;
    private float mStaticAnimationProgress;
    private final ValueAnimator.AnimatorUpdateListener mUpdateListener = new C2397OooOo(this, 3);
    @Nullable
    private ValueAnimator mValueAnimator;

    public C6284eyd3OXAZgV() {
        Paint paint = new Paint();
        this.mShimmerPaint = paint;
        this.mDrawRect = new Rect();
        this.mShaderMatrix = new Matrix();
        this.mStaticAnimationProgress = -1.0f;
        paint.setAntiAlias(true);
    }

    public final void BsUTWEAMAI(float f) {
        if (Float.compare(f, this.mStaticAnimationProgress) == 0) {
            return;
        }
        if (f >= 0.0f || this.mStaticAnimationProgress >= 0.0f) {
            this.mStaticAnimationProgress = Math.min(f, 1.0f);
            invalidateSelf();
        }
    }

    public final void DxDJysLV5r(C6283Wja3o2vx62 wja3o2vx62) {
        boolean z;
        this.mShimmer = wja3o2vx62;
        if (wja3o2vx62 != null) {
            this.mShimmerPaint.setXfermode(new PorterDuffXfermode(this.mShimmer.OooO0oO ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        SJowARcXwM();
        if (this.mShimmer != null) {
            ValueAnimator valueAnimator = this.mValueAnimator;
            if (valueAnimator != null) {
                z = valueAnimator.isStarted();
                this.mValueAnimator.cancel();
                this.mValueAnimator.removeAllUpdateListeners();
            } else {
                z = false;
            }
            C6283Wja3o2vx62 wja3o2vx622 = this.mShimmer;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, ((float) (wja3o2vx622.OooOO0O / wja3o2vx622.OooOO0)) + 1.0f});
            this.mValueAnimator = ofFloat;
            ofFloat.setInterpolator(new LinearInterpolator());
            this.mValueAnimator.setRepeatMode(this.mShimmer.OooO);
            this.mValueAnimator.setStartDelay(this.mShimmer.OooOO0o);
            this.mValueAnimator.setRepeatCount(this.mShimmer.OooO0oo);
            ValueAnimator valueAnimator2 = this.mValueAnimator;
            C6283Wja3o2vx62 wja3o2vx623 = this.mShimmer;
            valueAnimator2.setDuration(wja3o2vx623.OooOO0 + wja3o2vx623.OooOO0O);
            this.mValueAnimator.addUpdateListener(this.mUpdateListener);
            if (z) {
                this.mValueAnimator.start();
            }
        }
        invalidateSelf();
    }

    public final C6283Wja3o2vx62 HISPj7KHQ7() {
        return this.mShimmer;
    }

    public final void R7N8DF4OVS() {
        if (this.mValueAnimator != null && !Wja3o2vx62() && getCallback() != null) {
            this.mValueAnimator.start();
        }
    }

    /* JADX WARNING: type inference failed for: r1v3, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r13v1, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r5v5, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM() {
        /*
            r20 = this;
            r0 = r20
            android.graphics.Rect r1 = r20.getBounds()
            int r2 = r1.width()
            int r1 = r1.height()
            if (r2 == 0) goto L_0x008d
            if (r1 == 0) goto L_0x008d
            oOOO0O0O.o0o0OOO.Wja3o2vx62 r3 = r0.mShimmer
            if (r3 != 0) goto L_0x0018
            goto L_0x008d
        L_0x0018:
            int r4 = r3.cWbN6pumKk
            if (r4 <= 0) goto L_0x001d
            goto L_0x0025
        L_0x001d:
            float r3 = r3.OyIbF7L6XB
            float r2 = (float) r2
            float r3 = r3 * r2
            int r4 = java.lang.Math.round(r3)
        L_0x0025:
            oOOO0O0O.o0o0OOO.Wja3o2vx62 r2 = r0.mShimmer
            int r3 = r2.SJowARcXwM
            if (r3 <= 0) goto L_0x002c
            goto L_0x0034
        L_0x002c:
            float r2 = r2.OooO00o
            float r1 = (float) r1
            float r2 = r2 * r1
            int r3 = java.lang.Math.round(r2)
        L_0x0034:
            oOOO0O0O.o0o0OOO.Wja3o2vx62 r1 = r0.mShimmer
            int r2 = r1.R7N8DF4OVS
            r5 = 1
            if (r2 == r5) goto L_0x005f
            int r1 = r1.eyd3OXAZgV
            r2 = 0
            if (r1 == r5) goto L_0x0045
            r6 = 3
            if (r1 != r6) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r5 = r2
        L_0x0045:
            if (r5 == 0) goto L_0x0048
            r4 = r2
        L_0x0048:
            if (r5 == 0) goto L_0x004b
            goto L_0x004c
        L_0x004b:
            r3 = r2
        L_0x004c:
            android.graphics.LinearGradient r1 = new android.graphics.LinearGradient
            float r8 = (float) r4
            float r9 = (float) r3
            oOOO0O0O.o0o0OOO.Wja3o2vx62 r2 = r0.mShimmer
            int[] r10 = r2.Wja3o2vx62
            float[] r11 = r2.HISPj7KHQ7
            android.graphics.Shader$TileMode r12 = android.graphics.Shader.TileMode.CLAMP
            r6 = 0
            r7 = 0
            r5 = r1
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            goto L_0x0088
        L_0x005f:
            android.graphics.RadialGradient r1 = new android.graphics.RadialGradient
            float r2 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r14 = r2 / r5
            float r2 = (float) r3
            float r15 = r2 / r5
            int r2 = java.lang.Math.max(r4, r3)
            double r2 = (double) r2
            r4 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r4 = java.lang.Math.sqrt(r4)
            double r2 = r2 / r4
            float r2 = (float) r2
            oOOO0O0O.o0o0OOO.Wja3o2vx62 r3 = r0.mShimmer
            int[] r4 = r3.Wja3o2vx62
            float[] r3 = r3.HISPj7KHQ7
            android.graphics.Shader$TileMode r19 = android.graphics.Shader.TileMode.CLAMP
            r13 = r1
            r16 = r2
            r17 = r4
            r18 = r3
            r13.<init>(r14, r15, r16, r17, r18, r19)
        L_0x0088:
            android.graphics.Paint r2 = r0.mShimmerPaint
            r2.setShader(r1)
        L_0x008d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OOO.C6284eyd3OXAZgV.SJowARcXwM():void");
    }

    public final boolean Wja3o2vx62() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        return valueAnimator != null && valueAnimator.isStarted();
    }

    public final void cWbN6pumKk() {
        if (this.mValueAnimator != null && Wja3o2vx62()) {
            this.mValueAnimator.cancel();
        }
    }

    public final void draw(Canvas canvas) {
        float f;
        float Wja3o2vx62;
        if (this.mShimmer != null && this.mShimmerPaint.getShader() != null) {
            float tan = (float) Math.tan(Math.toRadians((double) this.mShimmer.OooO0Oo));
            float width = (((float) this.mDrawRect.width()) * tan) + ((float) this.mDrawRect.height());
            float height = (tan * ((float) this.mDrawRect.height())) + ((float) this.mDrawRect.width());
            float f2 = this.mStaticAnimationProgress;
            float f3 = 0.0f;
            if (f2 < 0.0f) {
                ValueAnimator valueAnimator = this.mValueAnimator;
                f2 = valueAnimator != null ? ((Float) valueAnimator.getAnimatedValue()).floatValue() : 0.0f;
            }
            int i = this.mShimmer.eyd3OXAZgV;
            if (i != 1) {
                if (i == 2) {
                    Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(-height, height, f2, height);
                } else if (i != 3) {
                    float f4 = -height;
                    Wja3o2vx62 = C2371HISPj7KHQ7.Wja3o2vx62(height, f4, f2, f4);
                } else {
                    f = C2371HISPj7KHQ7.Wja3o2vx62(-width, width, f2, width);
                }
                f3 = Wja3o2vx62;
                f = 0.0f;
            } else {
                float f5 = -width;
                f = C2371HISPj7KHQ7.Wja3o2vx62(width, f5, f2, f5);
            }
            this.mShaderMatrix.reset();
            this.mShaderMatrix.setRotate(this.mShimmer.OooO0Oo, ((float) this.mDrawRect.width()) / 2.0f, ((float) this.mDrawRect.height()) / 2.0f);
            this.mShaderMatrix.preTranslate(f3, f);
            this.mShimmerPaint.getShader().setLocalMatrix(this.mShaderMatrix);
            canvas.drawRect(this.mDrawRect, this.mShimmerPaint);
        }
    }

    public final void eyd3OXAZgV() {
        C6283Wja3o2vx62 wja3o2vx62;
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator != null && !valueAnimator.isStarted() && (wja3o2vx62 = this.mShimmer) != null && wja3o2vx62.OooO0o && getCallback() != null) {
            this.mValueAnimator.start();
        }
    }

    public final int getOpacity() {
        C6283Wja3o2vx62 wja3o2vx62 = this.mShimmer;
        return (wja3o2vx62 == null || (!wja3o2vx62.OooO0o0 && !wja3o2vx62.OooO0oO)) ? -1 : -3;
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mDrawRect.set(rect);
        SJowARcXwM();
        eyd3OXAZgV();
    }

    public final void setAlpha(int i) {
    }

    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
