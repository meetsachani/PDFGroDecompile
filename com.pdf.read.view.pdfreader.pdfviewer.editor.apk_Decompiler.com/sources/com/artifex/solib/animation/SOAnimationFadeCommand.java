package com.artifex.solib.animation;

public class SOAnimationFadeCommand extends SOAnimationRunningCommand {
    public int a;
    public int c;
    public float d;
    public float e;
    public int f;

    public SOAnimationFadeCommand(int i, int i2, boolean z, boolean z2, float f2, float f3, int i3, int i4, float f4, float f5, int i5) {
        super(i, i2, z, z2, f2, f3);
        this.a = i3;
        this.c = i4;
        this.d = f4;
        this.e = f5;
        this.f = i5;
    }

    public String toString() {
        return String.format("SOAnimationFadeCommand(%s %d %.2f %.2f %d)", new Object[]{super.toString(), Integer.valueOf(this.a), Float.valueOf(this.d), Float.valueOf(this.e), Integer.valueOf(this.f)});
    }
}
