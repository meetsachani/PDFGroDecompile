package com.artifex.sonui.editor.b;

import android.graphics.Path;
import android.view.View;
import java.util.Random;

public class e extends h {
    Random a = new Random();

    /* renamed from: b  reason: collision with root package name */
    Path f3949b = new Path();

    public e(String str, View view, View view2, int i) {
        super(str, view, view2, i);
    }

    public void a(float f) {
        int duration = (int) (f * ((float) getDuration()));
        for (int i = 0; i < 40; i++) {
            for (int i2 = 0; i2 < 40; i2++) {
                if (this.a.nextInt((int) getDuration()) <= duration) {
                    int i3 = this.g;
                    float f2 = (float) ((i3 * i2) / 40);
                    float f3 = (float) (((i2 + 1) * i3) / 40);
                    int i4 = this.f;
                    this.f3949b.addRect(f2, (float) ((i4 * i) / 40), f3, (float) (((i + 1) * i4) / 40), Path.Direction.CW);
                }
            }
        }
        this.d.setClipPath(this.f3949b);
        this.d.invalidate();
    }
}
