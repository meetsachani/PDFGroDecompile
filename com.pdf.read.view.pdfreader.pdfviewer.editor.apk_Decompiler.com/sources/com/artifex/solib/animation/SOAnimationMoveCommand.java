package com.artifex.solib.animation;

import android.graphics.PointF;

public class SOAnimationMoveCommand extends SOAnimationRunningCommand {
    public PointF a;
    public PointF c;
    public int d;

    public SOAnimationMoveCommand(int i, int i2, boolean z, boolean z2, float f, float f2, PointF pointF, PointF pointF2, int i3) {
        super(i, i2, z, z2, f, f2);
        this.a = pointF;
        this.c = pointF2;
        this.d = i3;
    }

    public String toString() {
        return String.format("SOAnimationMoveCommand(%s (%.2f, %.2f) (%.2f, %.2f) %d)", new Object[]{super.toString(), Float.valueOf(this.a.x), Float.valueOf(this.a.y), Float.valueOf(this.c.x), Float.valueOf(this.c.y), Integer.valueOf(this.d)});
    }
}
