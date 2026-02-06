package com.ironsource;

import org.jetbrains.annotations.NotNull;

public final class xa {
    @NotNull
    public static final xa a = new xa();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5340b = true;
    private static boolean c = true;
    private static boolean d;
    private static int e;

    private xa() {
    }

    public final void a(int i) {
        e = i;
    }

    public final void b(boolean z) {
        c = z;
    }

    public final void c(boolean z) {
        f5340b = z;
    }

    public final int d() {
        return e;
    }

    public final void a(boolean z) {
        d = z;
    }

    public final boolean b() {
        return c;
    }

    public final boolean c() {
        return f5340b;
    }

    public final boolean a() {
        return d;
    }
}
