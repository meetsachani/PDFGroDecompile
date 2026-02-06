package com.artifex.solib.animation;

import android.graphics.PointF;

public class SOAnimationScaleCommand extends SOAnimationRunningCommand {
    public float a;
    public float c;
    public float d;
    public float e;
    public PointF f;
    public int l;

    public SOAnimationScaleCommand(int i, int i2, boolean z, boolean z2, float f2, float f3, float f4, float f5, float f6, float f7, PointF pointF, int i3) {
        super(i, i2, z, z2, f2, f3);
        this.a = f4;
        this.c = f5;
        this.d = f6;
        this.e = f7;
        this.f = pointF;
        this.l = i3;
    }

    public String toString() {
        return String.format("SOAnimationScaleCommand(%s (%.2f, %.2f) (%.2f, %.2f) (%.2f, %.2f) %d)", new Object[]{super.toString(), Float.valueOf(this.a), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f.x), Float.valueOf(this.f.y), Integer.valueOf(this.l)});
    }
}
