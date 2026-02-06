package com.bytedance.adsdk.ugeno.rJU.vDE;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.adsdk.ugeno.Da.Eq;

public class EM implements Eq.eV {
    private String Is;

    public void Is(String str) {
        this.Is = str;
    }

    public void Is(View view, float f) {
        float f2 = 0.0f;
        if (f < -1.0f || f > 1.0f) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(1.0f);
            view.setTranslationX(((float) view.getWidth()) * (-f));
            view.setTranslationY(((float) view.getHeight()) * f);
        }
        if (TextUtils.equals(this.Is, "cube")) {
            if (f < 0.0f) {
                f2 = (float) view.getHeight();
            }
            view.setPivotX(((float) view.getWidth()) * 0.5f);
            view.setPivotY(f2);
            view.setRotationX(f * -90.0f);
        }
    }
}
