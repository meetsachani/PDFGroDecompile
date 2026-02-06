package com.bytedance.adsdk.vDE.EM;

public enum Eq {
    JSON(".json"),
    ZIP(".zip");
    
    public final String Eq;

    private Eq(String str) {
        this.Eq = str;
    }

    public String Is() {
        return ".temp" + this.Eq;
    }

    public String toString() {
        return this.Eq;
    }
}
