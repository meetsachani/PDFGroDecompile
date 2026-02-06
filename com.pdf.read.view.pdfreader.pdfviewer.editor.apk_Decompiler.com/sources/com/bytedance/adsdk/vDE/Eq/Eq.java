package com.bytedance.adsdk.vDE.Eq;

import android.graphics.Typeface;

public class Eq {
    private final float EM;
    private final String Eq;
    private final String Is;
    private Typeface eV;
    private final String vDE;

    public Eq(String str, String str2, String str3, float f) {
        this.Is = str;
        this.vDE = str2;
        this.Eq = str3;
        this.EM = f;
    }

    public Typeface EM() {
        return this.eV;
    }

    public String Eq() {
        return this.Eq;
    }

    public String Is() {
        return this.Is;
    }

    public String vDE() {
        return this.vDE;
    }

    public void Is(Typeface typeface) {
        this.eV = typeface;
    }
}
