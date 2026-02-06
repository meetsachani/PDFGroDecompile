package com.artifex.solib.animation;

import android.graphics.PointF;

public class SOAnimationPlotCommand extends SOAnimationImmediateCommand {
    public PointF c;
    public int d;

    public SOAnimationPlotCommand(int i, float f, PointF pointF, int i2) {
        super(i, f);
        this.c = pointF;
        this.d = i2;
    }

    public String toString() {
        return String.format("SOAnimationPlotCommand(%s (%.2f, %.2f) %d)", new Object[]{super.toString(), Float.valueOf(this.c.x), Float.valueOf(this.c.y), Integer.valueOf(this.d)});
    }
}
