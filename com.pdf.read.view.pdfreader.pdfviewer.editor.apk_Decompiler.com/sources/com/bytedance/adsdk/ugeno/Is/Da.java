package com.bytedance.adsdk.ugeno.Is;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;

public class Da implements bTR {
    private float EM;
    private float Eq;
    private View Is;
    private float eV;
    private float rJU;
    private float vDE;

    public Da(View view) {
        this.Is = view;
    }

    public void EM(float f) {
        this.eV = f;
        this.Is.postInvalidate();
    }

    public void Eq(float f) {
        View view = this.Is;
        if (view != null) {
            this.EM = f;
            view.postInvalidate();
        }
    }

    public void Is(float f) {
        View view = this.Is;
        if (view != null) {
            this.vDE = f;
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setCornerRadius(f);
            }
        }
    }

    public void eV(float f) {
        this.rJU = f;
        this.Is.postInvalidate();
    }

    public float getRipple() {
        return this.Eq;
    }

    public float getRubIn() {
        return this.rJU;
    }

    public float getShine() {
        return this.EM;
    }

    public float getStretch() {
        return this.eV;
    }

    public void vDE(float f) {
        View view = this.Is;
        if (view != null) {
            this.Eq = f;
            view.postInvalidate();
        }
    }

    public float Is() {
        return this.vDE;
    }

    public void Is(int i) {
        View view = this.Is;
        if (view != null) {
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(i);
            } else if (background instanceof ColorDrawable) {
                ((ColorDrawable) background.mutate()).setColor(i);
            }
        }
    }
}
