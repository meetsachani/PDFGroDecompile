package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;

public class d extends h {
    public d(String str, View view, View view2, int i) {
        super(str, view, view2, i);
    }

    public void a(float f) {
        Path path = new Path();
        int i = this.g;
        path.moveTo(((float) (i / 2)) - (((float) i) * f), (float) (this.f / 2));
        int i2 = this.f;
        path.lineTo((float) (this.g / 2), ((float) (i2 / 2)) - (((float) i2) * f));
        int i3 = this.g;
        path.lineTo((((float) i3) * f) + ((float) (i3 / 2)), (float) (this.f / 2));
        int i4 = this.f;
        path.lineTo((float) (this.g / 2), (((float) i4) * f) + ((float) (i4 / 2)));
        path.close();
        this.d.setClipPath(path);
        this.d.invalidate();
    }
}
