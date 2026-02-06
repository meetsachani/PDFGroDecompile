package com.artifex.solib.animation;

public class SOAnimationWaitForLayerCommand extends SOAnimationCommand {
    public int a;
    public int c;

    public SOAnimationWaitForLayerCommand(int i, int i2, int i3) {
        super(i);
        this.a = i2;
        this.c = i3;
    }

    public String toString() {
        return String.format("SOAnimationWaitForLayerCommand(%s %d %d)", new Object[]{super.toString(), Integer.valueOf(this.a), Integer.valueOf(this.c)});
    }
}
