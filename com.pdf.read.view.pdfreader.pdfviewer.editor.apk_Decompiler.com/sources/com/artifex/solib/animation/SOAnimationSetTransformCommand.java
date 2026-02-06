package com.artifex.solib.animation;

public class SOAnimationSetTransformCommand extends SOAnimationImmediateCommand {
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;

    public SOAnimationSetTransformCommand(int i, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        super(i, f2);
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.h = f8;
    }

    public String toString() {
        return String.format("SOAnimationSetTransformCommand(%s (%.2f %.2f %.2f %.2f %.2f %.2f)", new Object[]{super.toString(), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e), Float.valueOf(this.f), Float.valueOf(this.g), Float.valueOf(this.h)});
    }
}
