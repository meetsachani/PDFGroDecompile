package com.bytedance.sdk.component.vDE.Is;

public final class rJU {
    private final String[] Is;

    public rJU(String[] strArr) {
        this.Is = strArr;
    }

    public int Is() {
        return this.Is.length / 2;
    }

    public String vDE(int i) {
        return this.Is[(i * 2) + 1];
    }

    public String Is(int i) {
        return this.Is[i * 2];
    }
}
