package com.bytedance.sdk.component.adexpress.Is.Eq;

public class Eq {
    private String Eq;
    private String Is;
    private String vDE;

    public Eq(String str, String str2, String str3) {
        this.Is = str;
        this.vDE = str2;
        this.Eq = str3;
    }

    public String Is() {
        return this.Is;
    }

    public String vDE() {
        return this.vDE;
    }
}
