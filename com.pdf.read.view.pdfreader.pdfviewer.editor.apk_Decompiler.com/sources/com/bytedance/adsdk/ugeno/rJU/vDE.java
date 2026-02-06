package com.bytedance.adsdk.ugeno.rJU;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.vDE.Eq;

public class vDE extends Is<Eq> {
    private EM EM;

    public vDE(Context context) {
        super(context);
    }

    public void Is(EM em) {
        this.EM = em;
    }

    public View nO(int i) {
        return ((Eq) this.Is.get(i)).PLq();
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        EM em = this.EM;
        if (em != null) {
            em.bTR();
        }
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EM em = this.EM;
        if (em != null) {
            em.Da();
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.EM;
        if (em != null) {
            em.rJU();
        }
        super.onLayout(z, i, i2, i3, i4);
        EM em2 = this.EM;
        if (em2 != null) {
            em2.Is(i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        EM em = this.EM;
        if (em != null) {
            int[] Is = em.Is(i, i2);
            super.onMeasure(Is[0], Is[1]);
        } else {
            super.onMeasure(i, i2);
        }
        EM em2 = this.EM;
        if (em2 != null) {
            em2.eV();
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.EM;
        if (em != null) {
            em.vDE(i, i2, i3, i4);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }
}
