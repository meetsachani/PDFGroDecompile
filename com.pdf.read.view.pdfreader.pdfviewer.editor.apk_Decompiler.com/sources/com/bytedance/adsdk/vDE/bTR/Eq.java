package com.bytedance.adsdk.vDE.bTR;

public class Eq {
    private float Is;
    private float vDE;

    public Eq(float f, float f2) {
        this.Is = f;
        this.vDE = f2;
    }

    public float Is() {
        return this.Is;
    }

    public String toString() {
        return Is() + "x" + vDE();
    }

    public float vDE() {
        return this.vDE;
    }

    public void Is(float f, float f2) {
        this.Is = f;
        this.vDE = f2;
    }

    public boolean vDE(float f, float f2) {
        return this.Is == f && this.vDE == f2;
    }

    public Eq() {
        this(1.0f, 1.0f);
    }
}
