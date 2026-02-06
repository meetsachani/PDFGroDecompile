package com.mbridge.msdk.foundation.same;

public class b {

    /* renamed from: b  reason: collision with root package name */
    private static volatile b f5564b;
    private Boolean a = null;

    private b() {
    }

    public static b b() {
        if (f5564b == null) {
            synchronized (b.class) {
                try {
                    if (f5564b == null) {
                        f5564b = new b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5564b;
    }

    public Boolean a() {
        return this.a;
    }
}
