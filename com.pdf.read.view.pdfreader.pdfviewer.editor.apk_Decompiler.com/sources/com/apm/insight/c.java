package com.apm.insight;

import com.apm.insight.b.a;
import com.apm.insight.f.b;
import com.apm.insight.l.g;

public final class c {
    private static a a = new a();

    public static a a() {
        return a;
    }

    public static void a(Throwable th, String str) {
        if (e.i().isEnsureEnable() && !g.a(th)) {
            b.a(th, str, "core_exception_monitor");
        }
    }
}
