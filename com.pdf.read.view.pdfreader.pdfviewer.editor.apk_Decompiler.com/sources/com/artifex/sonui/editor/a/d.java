package com.artifex.sonui.editor.a;

import android.graphics.Path;
import com.artifex.sonui.editor.SlideShowConductorView;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class d extends k {
    public d(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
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
        int i2 = this.g;
        int i3 = this.f;
        path.addCircle((float) (this.g / 2), (float) (this.f / 2), ((float) Math.sqrt((double) C0810OooO0o.eyd3OXAZgV(i3, i3, 4, (i2 * i2) / 4))) * f, Path.Direction.CW);
        SlideShowConductorView slideShowConductorView = this.e;
        if (slideShowConductorView != null) {
            slideShowConductorView.setClipPath(path);
            this.e.invalidate();
        }
    }
}
