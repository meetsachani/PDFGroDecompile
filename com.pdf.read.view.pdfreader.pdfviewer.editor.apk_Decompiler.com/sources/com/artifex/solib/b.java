package com.artifex.solib;

import android.graphics.Bitmap;
import android.graphics.Rect;

public class b extends SOBitmap {
    public b(int i, int i2) {
        int i3 = SOBitmap.a + 1;
        SOBitmap.a = i3;
        this.f3642b = i3;
        this.bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.rect = new Rect(0, 0, i, i2);
    }
}
