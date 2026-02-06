package oOOO0O0O.oO0OoOoO;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.views.smartrefresh.constant.RefreshState;
import oOOO0O0O.oO000Oo.HISPj7KHQ7;
import oOOO0O0O.oO0OO0oo.C7771BsUTWEAMAI;
import oOOO0O0O.oO0OO0oo.C7776cWbN6pumKk;
import oOOO0O0O.oO0OOo0o.C7877Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OoOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7983eyd3OXAZgV extends C7877Wja3o2vx62 implements C7771BsUTWEAMAI {
    public float o000;
    public int o0000OOo;
    public boolean o0000Oo;
    public int o0000Oo0;
    public boolean o0000OoO;
    public Paint o0000o;
    public boolean o0000o0;
    public boolean o0000o0O;
    public Path o0000o0o;
    public int o0000oO0;
    public int o0000oOO;
    public int o0000oOo;
    public int o0000oo0;
    public float o0000ooO;
    public AnimatorSet o000O00;
    public float o000O000;
    public RectF o000O00O;
    public float o000O0O;
    public int o000O0o;
    public float o000Oo0;
    public float o000OoO;
    public float o000Ooo;

    public final int BsUTWEAMAI(C7776cWbN6pumKk cwbn6pumkk, boolean z) {
        AnimatorSet animatorSet = this.o000O00;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.o000O00.end();
            this.o000O00 = null;
        }
        int width = getWidth();
        int i = this.o0000oo0;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{this.o000Ooo, (float) Math.sqrt((double) ((i * i) + (width * width)))});
        ofFloat.setDuration(400);
        ofFloat.addUpdateListener(new C7982Wja3o2vx62(this, (byte) 3));
        ofFloat.start();
        return 400;
    }

    public final boolean DxDJysLV5r() {
        return this.o0000o0O;
    }

    public final void HISPj7KHQ7(C7776cWbN6pumKk cwbn6pumkk, int i, int i2) {
        this.o0000oO0 = i - 1;
        this.o0000o0 = false;
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(1);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
        ofFloat.setInterpolator(hISPj7KHQ7);
        ofFloat.addUpdateListener(new C7982Wja3o2vx62(this, (byte) 2));
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setInterpolator(hISPj7KHQ7);
        ofFloat2.addUpdateListener(new C7982Wja3o2vx62(this, (byte) 0));
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, 360});
        ofInt.setDuration(720);
        ofInt.setRepeatCount(-1);
        ofInt.setInterpolator(new AccelerateDecelerateInterpolator());
        ofInt.addUpdateListener(new C7982Wja3o2vx62(this, (byte) 4));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(new Animator[]{ofFloat, ofFloat2, ofInt});
        animatorSet.start();
        int i3 = this.o0000oOO;
        float f = (float) i3;
        ValueAnimator ofInt2 = ValueAnimator.ofInt(new int[]{i3, 0, -((int) (0.8f * f)), 0, -((int) (f * 0.4f)), 0});
        ofInt2.addUpdateListener(new C7982Wja3o2vx62(this, (byte) 1));
        ofInt2.setInterpolator(new HISPj7KHQ7(1));
        ofInt2.setDuration(800);
        ofInt2.start();
        this.o000O00 = animatorSet;
    }

    public final void SJowARcXwM(C7776cWbN6pumKk cwbn6pumkk, RefreshState refreshState, RefreshState refreshState2) {
        int i = C7981HISPj7KHQ7.HISPj7KHQ7[refreshState2.ordinal()];
        if (i == 1 || i == 2) {
            this.o0000ooO = 1.0f;
            this.o000Oo0 = 0.0f;
            this.o000OoO = 0.0f;
        }
    }

    public final void cWbN6pumKk(boolean z, float f, int i, int i2, int i3) {
        this.o0000oo0 = i;
        if (z || this.o0000o0) {
            this.o0000o0 = true;
            this.o0000oO0 = Math.min(i2, i);
            this.o0000oOO = (int) (((float) Math.max(0, i - i2)) * 1.9f);
            this.o000 = f;
            invalidate();
        }
    }

    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        int width = getWidth();
        int height = isInEditMode() ? getHeight() : this.o0000oo0;
        Path path = this.o0000o0o;
        path.reset();
        path.lineTo(0.0f, (float) this.o0000oO0);
        int i = this.o0000oOo;
        float f = i >= 0 ? (float) i : ((float) width) / 2.0f;
        int i2 = this.o0000oO0;
        float f2 = (float) width;
        path.quadTo(f, (float) (this.o0000oOO + i2), f2, (float) i2);
        path.lineTo(f2, 0.0f);
        Paint paint = this.o0000o;
        paint.setColor(this.o0000Oo0);
        canvas2.drawPath(path, paint);
        if (this.o0000ooO > 0.0f) {
            paint.setColor(this.o0000OOo);
            float SJowARcXwM = HISPj7KHQ7.SJowARcXwM(height);
            float f3 = (f2 * 1.0f) / 7.0f;
            float f4 = this.o000;
            int i3 = (f4 > 1.0f ? 1 : (f4 == 1.0f ? 0 : -1));
            float f5 = (f3 * f4) - (i3 > 0 ? ((f4 - 1.0f) * f3) / f4 : 0.0f);
            float f6 = (float) height;
            float f7 = f6 - (i3 > 0 ? (((f4 - 1.0f) * f6) / 2.0f) / f4 : 0.0f);
            int i4 = 0;
            while (i4 < 7) {
                float f8 = f7;
                paint.setAlpha((int) ((1.0d - (1.0d / Math.pow((((double) SJowARcXwM) / 800.0d) + 1.0d, 15.0d))) * ((double) (this.o0000ooO * 255.0f))));
                float f9 = (1.0f - (1.0f / ((SJowARcXwM / 10.0f) + 1.0f))) * this.o000O000;
                canvas2.drawCircle((((float) (i4 - 3)) * f5) + ((f2 / 2.0f) - (f9 / 2.0f)), f8 / 2.0f, f9, paint);
                i4++;
                f7 = f8;
            }
            paint.setAlpha(255);
        }
        if (this.o000O00 != null || isInEditMode()) {
            float f10 = this.o000Oo0;
            float f11 = this.o000Ooo * f10;
            float f12 = this.o000O0O * f10;
            paint.setColor(this.o0000OOo);
            Paint.Style style = Paint.Style.FILL;
            paint.setStyle(style);
            float f13 = f2 / 2.0f;
            float f14 = ((float) height) / 2.0f;
            canvas2.drawCircle(f13, f14, f11, paint);
            Paint.Style style2 = Paint.Style.STROKE;
            paint.setStyle(style2);
            float f15 = f11 + f12;
            canvas2.drawCircle(f13, f14, f15, paint);
            paint.setColor((this.o0000Oo0 & 16777215) | 1426063360);
            paint.setStyle(style);
            RectF rectF = this.o000O00O;
            rectF.set(f13 - f11, f14 - f11, f13 + f11, f11 + f14);
            RectF rectF2 = rectF;
            float f16 = f15;
            Paint paint2 = paint;
            canvas.drawArc(rectF, 270.0f, (float) this.o000O0o, true, paint2);
            paint.setStyle(style2);
            rectF2.set(f13 - f16, f14 - f16, f13 + f16, f14 + f16);
            canvas.drawArc(rectF2, 270.0f, (float) this.o000O0o, false, paint2);
            paint.setStyle(style);
        }
        if (this.o000OoO > 0.0f) {
            paint.setColor(this.o0000OOo);
            canvas2.drawCircle(f2 / 2.0f, ((float) height) / 2.0f, this.o000OoO, paint);
        }
        super.dispatchDraw(canvas);
    }

    public final void eyd3OXAZgV(float f, int i, int i2) {
        this.o0000oOo = i;
        invalidate();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.o000O00;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.o000O00.end();
            this.o000O00 = null;
        }
    }

    @Deprecated
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0 && !this.o0000Oo) {
            this.o0000Oo0 = iArr[0];
            this.o0000Oo = false;
        }
        if (iArr.length > 1 && !this.o0000OoO) {
            this.o0000OOo = iArr[1];
            this.o0000OoO = false;
        }
    }
}
