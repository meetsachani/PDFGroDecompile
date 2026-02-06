package com.artifex.sonui.editor.a;

import android.graphics.Path;
import com.artifex.sonui.editor.SlideShowConductorView;

public class a extends k {
    public a(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
        this.d = 5;
    }

    public void a(float f) {
        float f2;
        float f3;
        float f4;
        Path path = new Path();
        int i = this.g / 10;
        int i2 = this.f / 10;
        if (this.c == 1) {
            f = 1.0f - f;
        }
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = this.d;
            float f5 = 0.0f;
            if (i4 == 5) {
                float f6 = (float) (i3 * i);
                f2 = (float) this.f;
                f3 = (((float) i) * f) + f6;
                f4 = f6;
            } else if (i4 == 10) {
                float f7 = (float) (i3 * i2);
                f2 = (((float) i2) * f) + f7;
                f3 = (float) this.g;
                f4 = 0.0f;
                f5 = f7;
            }
            path.addRect(f4, f5, f3, f2, Path.Direction.CW);
        }
        SlideShowConductorView slideShowConductorView = this.e;
        if (slideShowConductorView != null) {
            slideShowConductorView.setClipPath(path);
            this.e.invalidate();
        }
    }
}
