package com.artifex.sonui.editor.a;

import android.graphics.Path;
import com.artifex.sonui.editor.SlideShowConductorView;

public class f extends k {
    public f(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
        this.d = 16;
    }

    public void a(float f) {
        Path path = new Path();
        int i = this.d;
        if (i == 16) {
            f = 1.0f - f;
        }
        int i2 = this.c;
        if ((i2 == 1 && i == 32) || (i2 == 0 && i == 16)) {
            path.addRect(0.0f, 0.0f, (float) this.g, (float) this.f, Path.Direction.CCW);
        }
        int i3 = this.g;
        path.moveTo(((float) (i3 / 2)) - (((float) i3) * f), (float) (this.f / 2));
        int i4 = this.f;
        path.lineTo((float) (this.g / 2), ((float) (i4 / 2)) - (((float) i4) * f));
        int i5 = this.g;
        path.lineTo((((float) i5) * f) + ((float) (i5 / 2)), (float) (this.f / 2));
        int i6 = this.f;
        path.lineTo((float) (this.g / 2), (((float) i6) * f) + ((float) (i6 / 2)));
        path.close();
        SlideShowConductorView slideShowConductorView = this.e;
        if (slideShowConductorView != null) {
            slideShowConductorView.setClipPath(path);
            this.e.invalidate();
        }
    }
}
