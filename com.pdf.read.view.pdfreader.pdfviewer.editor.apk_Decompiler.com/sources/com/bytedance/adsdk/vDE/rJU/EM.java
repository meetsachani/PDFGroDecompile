package com.bytedance.adsdk.vDE.rJU;

public class EM {
    private float Is;
    private int vDE;

    public void Is(float f) {
        float f2 = this.Is + f;
        this.Is = f2;
        int i = this.vDE + 1;
        this.vDE = i;
        if (i == Integer.MAX_VALUE) {
            this.Is = f2 / 2.0f;
            this.vDE = i / 2;
        }
    }
}
