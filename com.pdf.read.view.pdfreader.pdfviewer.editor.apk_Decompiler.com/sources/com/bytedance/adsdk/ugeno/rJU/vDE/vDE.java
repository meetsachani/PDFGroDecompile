package com.bytedance.adsdk.ugeno.rJU.vDE;

import android.view.View;
import com.bytedance.adsdk.ugeno.Da.Eq;

public class vDE implements Eq.eV {
    public void Is(View view, float f) {
        int width = view.getWidth();
        if (f < -1.0f || f > 1.0f) {
            view.setAlpha(0.0f);
            return;
        }
        if (f < 0.0f) {
            view.setTranslationX(((float) (-width)) * f);
        } else {
            view.setTranslationX((float) width);
            view.setTranslationX(((float) (-width)) * f);
        }
        view.setAlpha(Math.max(0.0f, 1.0f - Math.abs(f)));
    }
}
