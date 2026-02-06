package com.bytedance.adsdk.vDE.Eq;

public class rJU {
    private final String Eq;
    public final float Is;
    public final float vDE;

    public rJU(String str, float f, float f2) {
        this.Eq = str;
        this.vDE = f2;
        this.Is = f;
    }

    public boolean Is(String str) {
        if (this.Eq.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.Eq.endsWith("\r")) {
            String str2 = this.Eq;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
