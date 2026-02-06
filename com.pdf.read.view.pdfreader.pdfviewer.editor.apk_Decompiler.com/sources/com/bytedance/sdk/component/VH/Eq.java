package com.bytedance.sdk.component.VH;

import android.content.Context;
import android.view.View;
import android.view.ViewConfiguration;

public abstract class Eq implements View.OnTouchListener {
    private ViewConfiguration Is;
    private int vDE = -1;

    public abstract void Is(View.OnTouchListener onTouchListener);

    public boolean Is(float f, float f2, float f3, float f4, Context context) {
        if (this.Is == null) {
            this.Is = ViewConfiguration.get(context);
        }
        if (this.vDE == -1) {
            this.vDE = this.Is.getScaledTouchSlop();
        }
        return Math.abs(f - f3) <= ((float) this.vDE) && Math.abs(f2 - f4) <= ((float) this.vDE);
    }
}
