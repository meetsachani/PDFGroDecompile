package com.d.a;

public class i extends RuntimeException {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4057b;
    private final int c;

    public i(String str, int i, int i2, int i3) {
        super(str + " at " + i2 + ":" + i3);
        this.a = i;
        this.f4057b = i2;
        this.c = i3;
    }
}
