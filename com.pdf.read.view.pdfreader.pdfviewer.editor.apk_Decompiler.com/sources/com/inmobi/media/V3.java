package com.inmobi.media;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.entity.b;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class V3 extends Lambda implements Function0 {
    public static final V3 a = new V3();

    public V3() {
        super(0);
    }

    public final Object invoke() {
        LinkedHashMap linkedHashMap = K2.a;
        return (AdConfig) V4.a(b.JSON_KEY_ADS, "null cannot be cast to non-null type com.inmobi.commons.core.configs.AdConfig", (J2) null);
    }
}
