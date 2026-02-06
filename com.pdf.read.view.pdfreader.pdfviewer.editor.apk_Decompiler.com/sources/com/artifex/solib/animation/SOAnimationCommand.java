package com.artifex.solib.animation;

public abstract class SOAnimationCommand {

    /* renamed from: b  reason: collision with root package name */
    public int f3659b;

    public SOAnimationCommand(int i) {
        this.f3659b = i;
    }

    public String toString() {
        return String.format("SOAnimationCommand(%d)", new Object[]{Integer.valueOf(this.f3659b)});
    }
}
