package com.artifex.solib.animation;

import android.graphics.PointF;

public class SOAnimationRotateCommand extends SOAnimationRunningCommand {
    public PointF a;
    public float c;
    public float d;
    public int e;

    public SOAnimationRotateCommand(int i, int i2, boolean z, boolean z2, float f, float f2, PointF pointF, float f3, float f4, int i3) {
        super(i, i2, z, z2, f, f2);
        this.a = pointF;
        this.c = f3;
        this.d = f4;
        this.e = i3;
    }

    public String toString() {
        return String.format("SOAnimationRotateCommand(%s (%.2f, %.2f), %.2f, %.2f, %d)", new Object[]{super.toString(), Float.valueOf(this.a.x), Float.valueOf(this.a.y), Float.valueOf(this.c), Float.valueOf(this.d), Integer.valueOf(this.e)});
    }
}
