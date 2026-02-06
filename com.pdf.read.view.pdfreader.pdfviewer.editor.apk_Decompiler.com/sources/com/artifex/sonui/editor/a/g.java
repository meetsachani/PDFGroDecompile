package com.artifex.sonui.editor.a;

import android.graphics.Path;
import com.artifex.sonui.editor.SlideShowConductorView;
import java.util.Random;

public class g extends k {
    Random a = new Random();

    /* renamed from: b  reason: collision with root package name */
    Path f3947b = null;

    public g(int i, boolean z, int i2, SlideShowConductorView slideShowConductorView) {
        super(i, z, i2, slideShowConductorView);
    }

    private void b() {
        Path path = new Path();
        this.f3947b = path;
        if (this.c == 1) {
            path.addRect(0.0f, 0.0f, (float) this.g, (float) this.f, Path.Direction.CW);
        }
    }

    public void a(float f) {
        Path path;
        Path.Direction direction;
        if (this.f3947b == null) {
            b();
        }
        int duration = (int) (f * ((float) getDuration()));
        for (int i = 0; i < 40; i++) {
            for (int i2 = 0; i2 < 40; i2++) {
                if (this.a.nextInt((int) getDuration()) <= duration) {
                    int i3 = this.g;
                    float f2 = (float) ((i3 * i2) / 40);
                    float f3 = (float) (((i2 + 1) * i3) / 40);
                    int i4 = this.f;
                    float f4 = (float) ((i4 * i) / 40);
                    float f5 = (float) (((i + 1) * i4) / 40);
                    if (this.c == 1) {
                        path = this.f3947b;
                        direction = Path.Direction.CCW;
                    } else {
                        path = this.f3947b;
                        direction = Path.Direction.CW;
                    }
                    path.addRect(f2, f4, f3, f5, direction);
                }
            }
        }
        SlideShowConductorView slideShowConductorView = this.e;
        if (slideShowConductorView != null) {
            slideShowConductorView.setClipPath(this.f3947b);
            this.e.invalidate();
        }
    }
}
