package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;

public class f extends h {
    public f(String str, View view, View view2, int i) {
        super(str, view, view2, i);
    }

    public void a(float f) {
        Path path = new Path();
        int i = this.f;
        Path.Direction direction = Path.Direction.CW;
        path.addRect(0.0f, ((float) (i / 2)) - (((float) (i / 2)) * f), (float) this.g, (((float) (i / 2)) * f) + ((float) (i / 2)), direction);
        int i2 = this.g;
        float f2 = ((float) (i2 / 2)) * f;
        path.addRect(((float) (i2 / 2)) - (((float) (i2 / 2)) * f), 0.0f, f2 + ((float) (i2 / 2)), (float) this.f, direction);
        this.d.setClipPath(path);
        this.d.invalidate();
    }
}
