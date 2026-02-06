package com.artifex.solib.animation;

import android.graphics.PointF;

public class SOAnimationRenderCommand extends SOAnimationCommand {
    public int a;
    public float c;
    public PointF d;
    public float e;
    public float f;
    public float g;
    public float h;

    public SOAnimationRenderCommand(int i, int i2, float f2, PointF pointF, float f3, float f4, float f5, float f6) {
        super(i);
        this.a = i2;
        this.c = f2;
        this.d = pointF;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = f6;
    }

    public String toString() {
        return String.format("SOAnimationRenderCommand(%s, %d, %.2f, (%.2f, %.2f), (%.2f, %.2f, %.2f, %.2f))", new Object[]{super.toString(), Integer.valueOf(this.a), Float.valueOf(this.c), Float.valueOf(this.d.x), Float.valueOf(this.d.y), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g), Float.valueOf(this.h)});
    }
}
