package com.inmobi.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.inmobi.media.t8  reason: case insensitive filesystem */
public final class C6019t8 extends View {
    public Bitmap a;

    /* renamed from: b  reason: collision with root package name */
    public Canvas f4570b;
    public RectF c;
    public RectF d;
    public final Rect e = new Rect();
    public long f;
    public final Paint g;
    public final Paint h;
    public final Paint i;
    public final Paint j;
    public final Paint k;
    public float l;
    public long m;
    public ValueAnimator n;
    public C6005s8 o;

    public C6019t8(Context context) {
        super(context);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-723724);
        this.g = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-16777216);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setAntiAlias(true);
        this.k = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(-16777216);
        this.h = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setColor(0);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.i = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setAntiAlias(true);
        paint5.setColor(-16777216);
        this.j = paint5;
    }

    public final void a() {
        C6005s8 s8Var = this.o;
        if (s8Var != null) {
            C5768c8 c8Var = (C5768c8) s8Var;
            X7 x7 = c8Var.a.p;
            if (x7 != null) {
                C5978q8 q8Var = c8Var.f4473b;
                C8255OooO0o0.OooOOO0(q8Var, "timerAsset");
                if (q8Var.j == 1) {
                    x7.f4440b.a();
                }
            }
        }
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.n = null;
    }

    public final void b() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.m = valueAnimator.getCurrentPlayTime();
            valueAnimator.cancel();
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            valueAnimator.setCurrentPlayTime(this.m);
            valueAnimator.start();
        }
    }

    public final void d() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.setDuration(TimeUnit.SECONDS.toMillis(this.f));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new C5991r8(this));
        this.n = ofFloat;
        ofFloat.start();
    }

    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Canvas canvas3;
        C8255OooO0o0.OooOOO0(canvas, "canvas");
        Canvas canvas4 = this.f4570b;
        if (canvas4 != null) {
            canvas4.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int min = Math.min(width, height);
        O3 o3 = N3.a;
        int b2 = (int) (N3.b() * ((float) ((int) (((float) getWidth()) * 7.0f * 0.007f))));
        float f2 = (float) width;
        float f3 = (float) height;
        canvas.drawCircle(f2, f3, (float) min, this.g);
        canvas.drawCircle(f2, f3, (float) (min - b2), this.j);
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            int currentPlayTime = (int) (this.f - (valueAnimator.getCurrentPlayTime() / ((long) 1000)));
            Object animatedValue = valueAnimator.getAnimatedValue();
            C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            if (((double) ((Float) animatedValue).floatValue()) >= 1.0d) {
                currentPlayTime = 0;
            }
            Paint paint = this.k;
            Rect rect = this.e;
            String valueOf = String.valueOf(currentPlayTime);
            paint.getTextBounds(valueOf, 0, valueOf.length(), rect);
            canvas.drawText(valueOf, (float) (getWidth() / 2), ((float) (getHeight() / 2)) + (((paint.descent() - paint.ascent()) / ((float) 2)) - paint.descent()), paint);
            Object animatedValue2 = valueAnimator.getAnimatedValue();
            C8255OooO0o0.OooOO0O(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
            if (((double) ((Float) animatedValue2).floatValue()) >= 1.0d) {
                a();
            }
        }
        float f4 = this.l;
        if (f4 > 0.0f) {
            RectF rectF = this.c;
            if (!(rectF == null || (canvas3 = this.f4570b) == null)) {
                canvas3.drawArc(rectF, 270.0f, f4, true, this.h);
            }
            RectF rectF2 = this.d;
            if (!(rectF2 == null || (canvas2 = this.f4570b) == null)) {
                canvas2.drawOval(rectF2, this.i);
            }
        }
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i2);
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        if (!(i2 == i4 && i3 == i5)) {
            Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
            createBitmap.eraseColor(0);
            this.a = createBitmap;
            this.f4570b = new Canvas(createBitmap);
        }
        super.onSizeChanged(i2, i3, i4, i5);
        O3 o3 = N3.a;
        float b2 = (float) ((int) (N3.b() * ((float) ((int) (((float) getWidth()) * 4.0f * 0.007f)))));
        float b3 = N3.b();
        float b4 = (float) ((int) (N3.b() * ((float) ((int) (((float) getWidth()) * 5.0f * 0.007f)))));
        float b5 = N3.b();
        RectF rectF = new RectF(b4, b4, ((float) getWidth()) - b4, ((float) getHeight()) - b4);
        this.c = rectF;
        this.d = new RectF(rectF.left + b2, rectF.top + b2, rectF.right - b2, rectF.bottom - b2);
        this.j.setStrokeWidth((float) ((int) (b5 * ((float) ((int) (((float) getWidth()) * 1.5f * 0.007f))))));
        this.k.setTextSize((float) ((int) (b3 * ((float) ((int) (((float) getWidth()) * 14.0f * 0.007f))))));
        invalidate();
    }

    public final void setTimerEventsListener(@Nullable C6005s8 s8Var) {
        this.o = s8Var;
    }

    public final void setTimerValue(long j2) {
        this.f = j2;
    }
}
