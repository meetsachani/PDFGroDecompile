package com.mbridge.msdk.foundation.controller;

import com.mbridge.msdk.foundation.controller.a;

public class c extends a {
    private static volatile c s;

    private c() {
    }

    public static c m() {
        if (s == null) {
            synchronized (c.class) {
                try {
                    if (s == null) {
                        s = new c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return s;
    }

    public void a(a.e eVar) {
    }
}
