package com.bytedance.adsdk.ugeno.VH.rJU;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.Is.Da;
import com.bytedance.adsdk.ugeno.Is.bTR;
import com.bytedance.adsdk.ugeno.core.IAnimation;

public class Is extends TextView implements bTR, IAnimation {
    private Da Eq = new Da(this);
    private EM Is;
    private float vDE;

    public Is(Context context) {
        super(context);
    }

    public void Is(EM em) {
        this.Is = em;
    }

    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        EM em = this.Is;
        if (em != null) {
            em.vDE(canvas);
        }
    }

    public float getBorderRadius() {
        return this.Eq.Is();
    }

    public float getRipple() {
        return this.vDE;
    }

    public float getRubIn() {
        return this.Eq.getRubIn();
    }

    public float getShine() {
        return this.Eq.getShine();
    }

    public float getStretch() {
        return this.Eq.getStretch();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM em = this.Is;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EM em = this.Is;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        EM em = this.Is;
        if (em != null) {
            em.Is(canvas, (IAnimation) this);
            this.Is.Is(canvas);
        }
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.Is;
        if (em != null) {
            em.Is(i, i2, i3, i4);
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    public void onMeasure(int i, int i2) {
        EM em = this.Is;
        if (em != null) {
            int[] Is2 = em.Is(i, i2);
            super.onMeasure(Is2[0], Is2[1]);
            return;
        }
        super.onMeasure(i, i2);
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.Is;
        if (em != null) {
            em.vDE(i, i2, i3, i3);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setBackgroundColor(int i) {
        this.Eq.Is(i);
    }

    public void setBorderRadius(float f) {
        Da da = this.Eq;
        if (da != null) {
            da.Is(f);
        }
    }

    public void setRipple(float f) {
        this.vDE = f;
        Da da = this.Eq;
        if (da != null) {
            da.vDE(f);
        }
        postInvalidate();
    }

    public void setRubIn(float f) {
        Da da = this.Eq;
        if (da != null) {
            da.eV(f);
        }
    }

    public void setShine(float f) {
        Da da = this.Eq;
        if (da != null) {
            da.Eq(f);
        }
    }

    public void setStretch(float f) {
        Da da = this.Eq;
        if (da != null) {
            da.EM(f);
        }
    }
}
