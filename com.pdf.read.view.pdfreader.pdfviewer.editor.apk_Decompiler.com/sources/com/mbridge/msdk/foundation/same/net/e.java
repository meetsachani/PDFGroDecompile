package com.mbridge.msdk.foundation.same.net;

import com.mbridge.msdk.foundation.same.net.exception.a;

public class e<T> {
    public a a = null;

    /* renamed from: b  reason: collision with root package name */
    public com.mbridge.msdk.foundation.same.net.toolbox.a f5577b;
    public T c;

    private e(T t, com.mbridge.msdk.foundation.same.net.toolbox.a aVar) {
        this.c = t;
        this.f5577b = aVar;
    }

    public static <T> e<T> a(T t, com.mbridge.msdk.foundation.same.net.toolbox.a aVar) {
        return new e<>(t, aVar);
    }
}
