package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;

public class a extends h {
    public a(String str, View view, View view2, int i) {
        super(str, view, view2, i);
    }

    public void a(float f) {
        float f2;
        float f3;
        float f4;
        Path path = new Path();
        int i = this.g / 10;
        int i2 = this.f / 10;
        for (int i3 = 0; i3 < 10; i3++) {
            float f5 = 0.0f;
            if (this.e.equals("horz")) {
                float f6 = (float) (i3 * i);
                f2 = (float) this.f;
                f3 = (((float) i) * f) + f6;
                f4 = 0.0f;
                f5 = f6;
            } else if (this.e.equals("vert")) {
                float f7 = (float) (i3 * i2);
                f2 = (((float) i2) * f) + f7;
                f3 = (float) this.g;
                f4 = f7;
            }
            path.addRect(f5, f4, f3, f2, Path.Direction.CW);
        }
        this.d.setClipPath(path);
        this.d.invalidate();
    }
}
