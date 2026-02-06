package com.bytedance.adsdk.ugeno.VH.vDE;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.ugeno.core.vZ;
import java.util.Map;

public class Is extends FrameLayout {
    private EM Is;
    private Map<Integer, vZ> vDE;

    public Is(Context context) {
        super(context);
    }

    public void Is(EM em) {
        this.Is = em;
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
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, vZ> map = this.vDE;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        EM em = this.Is;
        if (em != null) {
            em.rJU();
        }
        super.onLayout(z, i, i2, i3, i4);
        EM em2 = this.Is;
        if (em2 != null) {
            em2.Is(i, i2, i3, i4);
        }
    }

    public void onMeasure(int i, int i2) {
        EM em = this.Is;
        if (em != null) {
            int[] Is2 = em.Is(i, i2);
            super.onMeasure(Is2[0], Is2[1]);
        } else {
            super.onMeasure(i, i2);
        }
        EM em2 = this.Is;
        if (em2 != null) {
            em2.eV();
        }
    }

    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        EM em = this.Is;
        if (em != null) {
            em.vDE(i, i2, i3, i4);
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setEventMap(Map<Integer, vZ> map) {
        this.vDE = map;
    }
}
