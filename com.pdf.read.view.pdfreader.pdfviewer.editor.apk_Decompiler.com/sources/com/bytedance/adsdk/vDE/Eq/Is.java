package com.bytedance.adsdk.vDE.Eq;

import android.graphics.PointF;

public class Is {
    private final PointF Eq;
    private final PointF Is;
    private final PointF vDE;

    public Is() {
        this.Is = new PointF();
        this.vDE = new PointF();
        this.Eq = new PointF();
    }

    public void Eq(float f, float f2) {
        this.Eq.set(f, f2);
    }

    public void Is(float f, float f2) {
        this.Is.set(f, f2);
    }

    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", new Object[]{Float.valueOf(this.Eq.x), Float.valueOf(this.Eq.y), Float.valueOf(this.Is.x), Float.valueOf(this.Is.y), Float.valueOf(this.vDE.x), Float.valueOf(this.vDE.y)});
    }

    public void vDE(float f, float f2) {
        this.vDE.set(f, f2);
    }

    public PointF Eq() {
        return this.Eq;
    }

    public PointF Is() {
        return this.Is;
    }

    public PointF vDE() {
        return this.vDE;
    }

    public Is(PointF pointF, PointF pointF2, PointF pointF3) {
        this.Is = pointF;
        this.vDE = pointF2;
        this.Eq = pointF3;
    }
}
