package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class c extends h {
    public c(String str, View view, View view2, int i) {
        super(str, view, view2, i);
    }

    public void a(float f) {
        Path path = new Path();
        int i = this.g;
        int i2 = this.f;
        path.addCircle((float) (this.g / 2), (float) (this.f / 2), ((float) Math.sqrt((double) C0810OooO0o.eyd3OXAZgV(i2, i2, 4, (i * i) / 4))) * f, Path.Direction.CW);
        this.d.setClipPath(path);
        this.d.invalidate();
    }
}
