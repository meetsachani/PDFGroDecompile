package com.ironsource.adqualitysdk.sdk.i;

public final class hr {

    /* renamed from: ｋ  reason: contains not printable characters */
    private static hr f2308;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final hw f2309 = new hw();

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final ho f2310 = new ho();

    private hr() {
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static synchronized hr m3249() {
        hr hrVar;
        synchronized (hr.class) {
            try {
                if (f2308 == null) {
                    f2308 = new hr();
                }
                hrVar = f2308;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hrVar;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static synchronized void m3250() {
        synchronized (hr.class) {
            f2308 = null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final ho m3251() {
        return this.f2310;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final hw m3252() {
        return this.f2309;
    }
}
