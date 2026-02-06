package com.bytedance.sdk.component.adexpress.Is.Eq;

public class EM {
    public String EM;
    public String Eq;
    public String Is;
    public String eV;
    public String rJU;
    public String vDE;

    private EM() {
    }

    public static EM Is() {
        return new EM();
    }

    public EM EM(String str) {
        this.EM = str;
        return this;
    }

    public EM Eq(String str) {
        this.Eq = str;
        return this;
    }

    public EM eV(String str) {
        this.eV = str;
        return this;
    }

    public EM rJU(String str) {
        this.rJU = str;
        return this;
    }

    public EM vDE(String str) {
        this.vDE = str;
        return this;
    }

    public EM Is(String str) {
        this.Is = str;
        return this;
    }
}
