package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.m5  reason: case insensitive filesystem */
public final class C5915m5 extends Lambda implements Function0 {
    public static final C5915m5 a = new C5915m5();

    public C5915m5() {
        super(0);
    }

    public final Object invoke() {
        Context d = Kb.d();
        if (d == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        return C5781d6.a(d, "inmobi_store");
    }
}
