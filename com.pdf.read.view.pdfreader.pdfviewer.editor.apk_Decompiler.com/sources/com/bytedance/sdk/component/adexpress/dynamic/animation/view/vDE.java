package com.bytedance.sdk.component.adexpress.dynamic.animation.view;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;

public class vDE extends ImageView implements IAnimation {
    private float EM;
    private float Eq;
    Eq Is = new Eq();
    private float eV;
    private bTR rJU;
    private float vDE;

    public vDE(Context context) {
        super(context);
    }

    public bTR getBrickNativeValue() {
        return this.rJU;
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
        bTR btr;
        super.onDraw(canvas);
        this.Is.Is(canvas, (IAnimation) this, (View) this);
        if (getRippleValue() != 0.0f && (btr = this.rJU) != null && btr.vDE() > 0) {
            ((ViewGroup) getParent()).setClipChildren(false);
            ((ViewGroup) getParent().getParent()).setClipChildren(false);
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.Is.Is((View) this, i, i2);
    }

    public void setBrickNativeValue(bTR btr) {
        this.rJU = btr;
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
