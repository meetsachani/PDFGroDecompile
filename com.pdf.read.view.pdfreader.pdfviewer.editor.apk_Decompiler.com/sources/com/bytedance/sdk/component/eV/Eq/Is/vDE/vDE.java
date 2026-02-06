package com.bytedance.sdk.component.eV.Eq.Is.vDE;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.eV.Eq.Is.Eq;
import com.bytedance.sdk.component.eV.uQ;

public class vDE implements uQ {
    private Eq<String, Bitmap> Eq;
    private int Is;
    private int vDE;

    public vDE(int i, int i2) {
        this.vDE = i;
        this.Is = i2;
        this.Eq = new Eq<String, Bitmap>(i) {
            /* renamed from: Is */
            public int vDE(String str, Bitmap bitmap) {
                if (bitmap == null) {
                    return 0;
                }
                return vDE.Is(bitmap);
            }
        };
    }

    public boolean vDE(String str) {
        return this.Eq.Is(str) != null;
    }

    public boolean Is(String str, Bitmap bitmap) {
        if (str == null || bitmap == null) {
            return false;
        }
        this.Eq.Is(str, bitmap);
        return true;
    }

    public Bitmap Is(String str) {
        return this.Eq.Is(str);
    }

    public static int Is(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getAllocationByteCount();
    }
}
