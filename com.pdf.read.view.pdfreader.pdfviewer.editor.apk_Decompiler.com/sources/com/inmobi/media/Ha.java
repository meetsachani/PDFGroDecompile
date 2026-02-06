package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Ha extends Lambda implements Function0 {
    public static final Ha a = new Ha();

    public Ha() {
        super(0);
    }

    public final Object invoke() {
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        Context d = Kb.d();
        C8255OooO0o0.OooOO0(d);
        return Boolean.valueOf(C5781d6.a(d, "default").a.getBoolean("enableImraidLogs", false));
    }
}
