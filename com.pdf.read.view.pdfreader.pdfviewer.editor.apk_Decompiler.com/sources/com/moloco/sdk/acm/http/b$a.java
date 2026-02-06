package com.moloco.sdk.acm.http;

import io.ktor.client.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class b$a extends Lambda implements Function0<eyd3OXAZgV> {
    public static final b$a a = new b$a();

    public b$a() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final eyd3OXAZgV invoke() {
        HISPj7KHQ7 hISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7;
        if (hISPj7KHQ7 != null) {
            String str = HISPj7KHQ7.Wja3o2vx62;
            if (str != null) {
                return new eyd3OXAZgV(hISPj7KHQ7, str);
            }
            C8255OooO0o0.Ooooo00("apiUrl");
            throw null;
        }
        C8255OooO0o0.Ooooo00("httpClient");
        throw null;
    }
}
