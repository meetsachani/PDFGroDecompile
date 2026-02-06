package com.bytedance.sdk.component.eV.EM.Eq.Is.vDE;

import android.graphics.Bitmap;
import com.bytedance.sdk.component.eV.EM.Eq.Is.Is;
import com.bytedance.sdk.component.eV.uQ;

public class Eq implements uQ {
    private final uQ Is;
    private final Is vDE;

    public Eq(uQ uQVar) {
        this(uQVar, (Is) null);
    }

    public Eq(uQ uQVar, Is is) {
        this.Is = uQVar;
        this.vDE = is;
    }

    public boolean vDE(String str) {
        return this.Is.vDE(str);
    }

    public boolean Is(String str, Bitmap bitmap) {
        return this.Is.Is(str, bitmap);
    }

    public Bitmap Is(String str) {
        return (Bitmap) this.Is.Is(str);
    }
}
