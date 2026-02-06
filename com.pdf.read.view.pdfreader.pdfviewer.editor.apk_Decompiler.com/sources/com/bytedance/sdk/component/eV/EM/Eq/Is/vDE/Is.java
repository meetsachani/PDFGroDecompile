package com.bytedance.sdk.component.eV.EM.Eq.Is.vDE;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.eV.EM.Eq.Is.Eq;
import com.bytedance.sdk.component.eV.uQ;

public class Is implements uQ {
    private Eq<String, Bitmap> EM;
    private int Eq;
    private long Is = 4194304;
    private int vDE;

    public Is(int i, int i2) {
        this.vDE = i2;
        this.Eq = i;
        this.EM = new Eq<>(i2);
    }

    public boolean vDE(String str) {
        try {
            return this.EM.Is(str) != null;
        } catch (Throwable unused) {
        }
    }

    public boolean Is(String str, Bitmap bitmap) {
        if (!(str == null || bitmap == null)) {
            try {
                int Is2 = Is(bitmap);
                if (((long) Is2) <= this.Is) {
                    if (Is2 != 0) {
                        this.EM.Is(str, bitmap);
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public Bitmap Is(String str) {
        try {
            return this.EM.Is(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int Is(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
