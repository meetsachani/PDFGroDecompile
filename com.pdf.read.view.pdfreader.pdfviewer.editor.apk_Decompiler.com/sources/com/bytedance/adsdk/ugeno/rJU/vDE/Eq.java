package com.bytedance.adsdk.ugeno.rJU.vDE;

import android.view.View;
import com.bytedance.adsdk.ugeno.Da.Eq;

public class Eq implements Eq.eV {
    final float Is = 0.8f;
    final float vDE = 0.5f;

    public void Is(View view, float f) {
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        float f2 = ((i < 0 ? 0.19999999f : -0.19999999f) * f) + 1.0f;
        float f3 = (f * (i < 0 ? 0.5f : -0.5f)) + 1.0f;
        if (i < 0) {
            view.setPivotX((float) view.getWidth());
            view.setPivotY((float) (view.getHeight() / 2));
        } else {
            view.setPivotX(0.0f);
            view.setPivotY((float) (view.getHeight() / 2));
        }
        view.setScaleX(f2);
        view.setScaleY(f2);
        view.setAlpha(Math.abs(f3));
    }
}
