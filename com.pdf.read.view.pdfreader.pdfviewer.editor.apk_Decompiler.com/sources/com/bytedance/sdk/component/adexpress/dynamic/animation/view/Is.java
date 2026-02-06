package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.TextView;

public class Is extends TextView implements IAnimation {
    private float EM;
    private float Eq;
    Eq Is = new Eq();
    private float eV;
    private float vDE;

    public Is(Context context) {
        super(context);
    }

    public float getMarqueeValue() {
        return this.EM;
    }

    public float getRippleValue() {
        return this.vDE;
    }

    public float getShineValue() {
        return this.Eq;
    }

    public float getStretchValue() {
        return this.eV;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.Is.Is(canvas, (IAnimation) this, (View) this);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Is.Is((View) this, i, i2);
    }

    public void setMarqueeValue(float f) {
        this.EM = f;
        postInvalidate();
    }

    public void setRippleValue(float f) {
        this.vDE = f;
        postInvalidate();
    }

    public void setShineValue(float f) {
        this.Eq = f;
        postInvalidate();
    }

    public void setStretchValue(float f) {
        this.eV = f;
        this.Is.Is(this, f);
    }
}
