package com.bytedance.adsdk.ugeno.rJU.vDE;

import android.view.View;
import com.bytedance.adsdk.ugeno.Da.Eq;

public class Is implements Eq.eV {
    public void Is(View view, float f) {
        float f2 = 0.0f;
        if (f < 0.0f) {
            f2 = (float) view.getWidth();
        }
        view.setPivotX(f2);
        view.setPivotY(((float) view.getHeight()) * 0.5f);
        view.setRotationY(f * 90.0f);
    }
}
