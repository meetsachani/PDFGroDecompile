package com.artifex.sonui.editor;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class Slider extends View implements View.OnTouchListener {
    private OnSliderEventListener a = null;

    /* renamed from: b  reason: collision with root package name */
    private float f3931b = 0.0f;
    private float c = 1.0f;
    private float d = 0.5f;
    private final Paint e = new Paint();
    private int f = 0;
    private int g = 1;
    private int h = -1;
    private int i = 10;
    private boolean j = false;
    private float k;
    private float l;
    private float m;

    public interface OnSliderEventListener {
        void onFinished(View view, float f);

        void onSlide(View view, float f);
    }

    public Slider(Context context) {
        super(context);
        a((AttributeSet) null);
    }

    private float a(float f2) {
        if (!this.j) {
            return f2;
        }
        float f3 = this.l;
        return (float) Math.exp((double) C2371HISPj7KHQ7.Wja3o2vx62(this.d, this.k, this.m, f3));
    }

    private float b(float f2) {
        return !this.j ? f2 : ((((float) Math.log((double) f2)) - this.l) / this.m) + this.k;
    }

    public void onDraw(Canvas canvas) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        int i2 = this.f;
        int i3 = this.h;
        if (!isEnabled()) {
            int parseColor = Color.parseColor("#aaaaaa");
            i3 = Color.parseColor("#aaaaaa");
            i2 = parseColor;
        }
        this.e.setStyle(Paint.Style.STROKE);
        this.e.setStrokeWidth((float) this.g);
        this.e.setColor(i2);
        float f2 = (float) (measuredHeight / 2);
        canvas.drawLine(0.0f, f2, (float) measuredWidth, f2, this.e);
        this.e.setStyle(Paint.Style.FILL);
        this.e.setColor(i3);
        int i4 = this.i;
        canvas.drawCircle((float) (((int) ((this.d / (this.c - this.f3931b)) * ((float) (measuredWidth - (i4 * 2))))) + i4), f2, (float) i4, this.e);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        if (r3 != 3) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouch(android.view.View r3, android.view.MotionEvent r4) {
        /*
            r2 = this;
            boolean r3 = r2.isEnabled()
            r0 = 1
            if (r3 != 0) goto L_0x0008
            return r0
        L_0x0008:
            int r3 = r4.getAction()
            if (r3 == 0) goto L_0x0025
            if (r3 == r0) goto L_0x0017
            r1 = 2
            if (r3 == r1) goto L_0x0025
            r4 = 3
            if (r3 == r4) goto L_0x0017
            goto L_0x004c
        L_0x0017:
            com.artifex.sonui.editor.Slider$OnSliderEventListener r3 = r2.a
            if (r3 == 0) goto L_0x004c
            float r4 = r2.d
            float r4 = r2.a((float) r4)
            r3.onFinished(r2, r4)
            goto L_0x004c
        L_0x0025:
            float r3 = r4.getX()
            int r4 = r2.getMeasuredWidth()
            float r4 = (float) r4
            float r3 = r3 / r4
            float r4 = r2.f3931b
            float r1 = r2.c
            float r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.Wja3o2vx62(r1, r4, r3, r4)
            r2.d = r3
            r2.b()
            r2.invalidate()
            com.artifex.sonui.editor.Slider$OnSliderEventListener r3 = r2.a
            if (r3 == 0) goto L_0x004c
            float r4 = r2.d
            float r4 = r2.a((float) r4)
            r3.onSlide(r2, r4)
        L_0x004c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.sonui.editor.Slider.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public void setCurrent(float f2) {
        this.d = b(f2);
        b();
        invalidate();
    }

    public void setLogarithmic(boolean z) {
        this.j = z;
    }

    public void setParameters(float f2, float f3, float f4) {
        this.f3931b = f2;
        this.c = f3;
        this.d = b(f4);
        b();
        a();
    }

    public void setSliderEventListener(OnSliderEventListener onSliderEventListener) {
        this.a = onSliderEventListener;
    }

    public Slider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet);
    }

    private void a() {
        float f2 = this.f3931b;
        this.k = f2;
        float f3 = this.c;
        this.l = (float) Math.log((double) f2);
        this.m = (((float) Math.log((double) this.c)) - this.l) / (f3 - this.k);
    }

    private void b() {
        float f2 = this.d;
        float f3 = this.f3931b;
        if (f2 < f3) {
            this.d = f3;
        }
        float f4 = this.d;
        float f5 = this.c;
        if (f4 > f5) {
            this.d = f5;
        }
    }

    public Slider(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(attributeSet);
    }

    private void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.sodk_editor_Slider, 0, 0);
            this.f = obtainStyledAttributes.getColor(R.styleable.sodk_editor_Slider_trackColor, 0);
            this.h = obtainStyledAttributes.getColor(R.styleable.sodk_editor_Slider_thumbColor, -1);
            this.g = (int) obtainStyledAttributes.getDimension(R.styleable.sodk_editor_Slider_trackWidth, 1.0f);
            this.i = (int) obtainStyledAttributes.getDimension(R.styleable.sodk_editor_Slider_thumbRadius, 10.0f);
            obtainStyledAttributes.recycle();
        }
        a();
        setOnTouchListener(this);
    }
}
