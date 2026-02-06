package com.artifex.sonui.editor.a;

import android.graphics.Path;
import com.artifex.sonui.editor.SlideShowConductorView;

public class i extends k {
    public i(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
        this.d = 16;
    }

    public void a(float f) {
        if (this.d == 16) {
            f = 1.0f - f;
        }
        Path path = new Path();
        int i = this.c;
        if ((i == 1 && this.d == 32) || (i == 0 && this.d == 16)) {
            path.addRect(0.0f, 0.0f, (float) this.g, (float) this.f, Path.Direction.CCW);
        }
        int i2 = this.f;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(0.0f, ((float) (i2 / 2)) - (((float) (i2 / 2)) * f), (float) this.g, (((float) (i2 / 2)) * f) + ((float) (i2 / 2)), direction);
        int i3 = this.g;
        path.addRect(((float) (i3 / 2)) - (((float) (i3 / 2)) * f), 0.0f, (((float) (i3 / 2)) * f) + ((float) (i3 / 2)), (float) this.f, direction);
        int i4 = this.g;
        int i5 = this.f;
        float f2 = ((float) (i5 / 2)) * f;
        Path path2 = path;
        path2.addRect(((float) (i4 / 2)) - (((float) (i4 / 2)) * f), ((float) (i5 / 2)) - (((float) (i5 / 2)) * f), ((float) (i4 / 2)) + (((float) (i4 / 2)) * f), f2 + ((float) (i5 / 2)), Path.Direction.CCW);
        SlideShowConductorView slideShowConductorView = this.e;
        if (slideShowConductorView != null) {
            slideShowConductorView.setClipPath(path);
            this.e.invalidate();
        }
    }
}
