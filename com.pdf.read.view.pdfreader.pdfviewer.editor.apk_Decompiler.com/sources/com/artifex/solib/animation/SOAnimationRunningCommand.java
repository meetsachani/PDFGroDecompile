package com.artifex.solib.animation;

public abstract class SOAnimationRunningCommand extends SOAnimationCommand {
    public int g;
    public boolean h;
    public boolean i;
    public float j;
    public float k;

    public SOAnimationRunningCommand(int i2, int i3, boolean z, boolean z2, float f, float f2) {
        super(i2);
        this.g = i3;
        this.h = z;
        this.i = z2;
        this.j = f;
        this.k = f2;
    }

    public String toString() {
        return String.format("SOAnimationRunningCommand(%d %d %b %b %.2f %.2f)", new Object[]{Integer.valueOf(this.f3659b), Integer.valueOf(this.g), Boolean.valueOf(this.h), Boolean.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k)});
    }
}
