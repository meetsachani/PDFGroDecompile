package com.artifex.solib.animation;

public class SOAnimationSetOpacityCommand extends SOAnimationImmediateCommand {
    public float c;

    public SOAnimationSetOpacityCommand(int i, float f, float f2) {
        super(i, f);
        this.c = f2;
    }

    public String toString() {
        return String.format("SOAnimationSetOpacityCommand(%s %.2f)", new Object[]{super.toString(), Float.valueOf(this.c)});
    }
}
