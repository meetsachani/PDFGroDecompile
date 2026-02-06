package com.artifex.solib.animation;

public class SOAnimationWaitForEventCommand extends SOAnimationCommand {
    public int a;

    public SOAnimationWaitForEventCommand(int i, int i2) {
        super(i);
        this.a = i2;
    }

    public String toString() {
        return String.format("SOAnimationWaitForEventCommand(%s %d)", new Object[]{super.toString(), Integer.valueOf(this.a)});
    }
}
