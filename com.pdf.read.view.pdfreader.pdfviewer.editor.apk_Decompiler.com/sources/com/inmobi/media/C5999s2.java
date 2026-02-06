package com.inmobi.media;

import com.inmobi.commons.core.configs.RootConfig;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: com.inmobi.media.s2  reason: case insensitive filesystem */
public final class C5999s2 extends Lambda implements Function0 {
    public static final C5999s2 a = new C5999s2();

    public C5999s2() {
        super(0);
    }

    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.a;
        return Boolean.valueOf(!((RootConfig) V4.a("root", "null cannot be cast to non-null type com.inmobi.commons.core.configs.RootConfig", (J2) null)).isMonetizationDisabled());
    }
}
