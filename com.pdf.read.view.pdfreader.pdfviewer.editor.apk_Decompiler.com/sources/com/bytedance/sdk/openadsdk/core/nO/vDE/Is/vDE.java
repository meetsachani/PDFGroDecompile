package com.bytedance.sdk.openadsdk.core.nO.vDE.Is;

import android.content.Context;
import com.bytedance.adsdk.ugeno.EM;
import com.bytedance.adsdk.vDE.rJU;

public class vDE extends rJU {
    private EM Is;

    public vDE(Context context) {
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
}
