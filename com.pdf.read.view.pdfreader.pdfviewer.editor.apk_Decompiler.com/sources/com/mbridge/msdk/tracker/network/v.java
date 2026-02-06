package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.tracker.network.b;

public class v<T> {
    public final T a;

    /* renamed from: b  reason: collision with root package name */
    public final b.a f6032b;
    public final b0 c;
    public boolean d;

    public interface a {
        void a(b0 b0Var);
    }

    public interface b<T> {
        void a(T t);
    }

    private v(T t, b.a aVar) {
        this.d = false;
        this.a = t;
        this.f6032b = aVar;
        this.c = null;
    }

    public static <T> v<T> a(T t, b.a aVar) {
        return new v<>(t, aVar);
    }

    public static <T> v<T> a(b0 b0Var) {
        return new v<>(b0Var);
    }

    public boolean a() {
        return this.c == null;
    }

    private v(b0 b0Var) {
        this.d = false;
        this.a = null;
        this.f6032b = null;
        this.c = b0Var;
    }
}
