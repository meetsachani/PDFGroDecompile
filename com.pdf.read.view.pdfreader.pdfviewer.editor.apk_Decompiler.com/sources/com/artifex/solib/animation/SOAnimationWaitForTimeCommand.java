package com.artifex.solib.animation;

public class SOAnimationWaitForTimeCommand extends SOAnimationCommand {
    public float a;

    public SOAnimationWaitForTimeCommand(int i, float f) {
        super(i);
        this.a = f;
    }

    public String toString() {
        return String.format("SOAnimationWaitForTimeCommand(%s %.2f)", new Object[]{super.toString(), Float.valueOf(this.a)});
    }
}
