package com.bytedance.sdk.openadsdk.core.model;

public class Dv {
    private long EM = 20;
    private long Eq = 10;
    private long Is = 10000;
    private String eV = "";
    private long vDE = 10000;

    public long EM() {
        return this.EM;
    }

    public long Eq() {
        return this.Eq;
    }

    public long Is() {
        return this.Is;
    }

    public String eV() {
        return this.eV;
    }

    public long vDE() {
        return this.vDE;
    }

    public void EM(long j) {
        if (j < 0) {
            this.EM = 20;
        } else {
            this.EM = j;
        }
    }

    public void Eq(long j) {
        if (j <= 0) {
            this.Eq = 10;
        } else {
            this.Eq = j;
        }
    }

    public void Is(long j) {
        if (j <= 0) {
            this.Is = 10;
        } else {
            this.Is = j;
        }
    }

    public void vDE(long j) {
        if (j < 0) {
            this.vDE = 20;
        } else {
            this.vDE = j;
        }
    }

    public void Is(String str) {
        this.eV = str;
    }
}
