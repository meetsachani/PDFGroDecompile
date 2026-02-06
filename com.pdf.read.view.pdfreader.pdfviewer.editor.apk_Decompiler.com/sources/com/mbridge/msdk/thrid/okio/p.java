package com.mbridge.msdk.thrid.okio;

import androidx.annotation.Nullable;

final class p {
    @Nullable
    static o a;

    /* renamed from: b  reason: collision with root package name */
    static long f6000b;

    private p() {
    }

    public static o a() {
        synchronized (p.class) {
            try {
                o oVar = a;
                if (oVar == null) {
                    return new o();
                }
                a = oVar.f;
                oVar.f = null;
                f6000b -= 8192;
                return oVar;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public static void a(o oVar) {
        if (oVar.f != null || oVar.g != null) {
            throw new IllegalArgumentException();
        } else if (!oVar.d) {
            synchronized (p.class) {
                try {
                    long j = f6000b + 8192;
                    if (j <= 65536) {
                        f6000b = j;
                        oVar.f = a;
                        oVar.c = 0;
                        oVar.f5999b = 0;
                        a = oVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
