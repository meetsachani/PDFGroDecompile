package com.vungle.ads.internal.network.converters;

import kotlin.reflect.KType;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oOo00ooO.C9914HISPj7KHQ7;
import oOOO0O0O.oOo00ooO.C9916eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements C9914HISPj7KHQ7 {
    @NotNull
    public static final C9916eyd3OXAZgV Companion = new C9916eyd3OXAZgV((C8263OyIbF7L6XB) null);
    @NotNull
    private static final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(JsonConverter$Companion$json$1.INSTANCE);
    @NotNull
    private final KType kType;

    public HISPj7KHQ7(@NotNull KType kType2) {
        C8255OooO0o0.OooOOO0(kType2, "kType");
        this.kType = kType2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0023, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object convert(@org.jetbrains.annotations.Nullable okhttp3.ResponseBody r6) throws java.io.IOException {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x0027
            java.lang.String r1 = r6.string()     // Catch:{ all -> 0x0020 }
            if (r1 != 0) goto L_0x000a
            goto L_0x0027
        L_0x000a:
            oOOO0O0O.oO0ooO0.Wja3o2vx62 r2 = json     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO0ooO0.HISPj7KHQ7 r3 = oOOO0O0O.oO0ooO0.C8639Wja3o2vx62.HISPj7KHQ7     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO0ooO0o.eyd3OXAZgV r3 = r3.DxDJysLV5r()     // Catch:{ all -> 0x0020 }
            kotlin.reflect.KType r4 = r5.kType     // Catch:{ all -> 0x0020 }
            kotlinx.serialization.KSerializer r3 = oOOO0O0O.oO0oOoO0.C8368OooOo0o.OoooOoo(r3, r4)     // Catch:{ all -> 0x0020 }
            java.lang.Object r1 = r2.HISPj7KHQ7(r1, r3)     // Catch:{ all -> 0x0020 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0)
            return r1
        L_0x0020:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0022 }
        L_0x0022:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0)
            throw r1
        L_0x0027:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r6, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.converters.HISPj7KHQ7.convert(okhttp3.ResponseBody):java.lang.Object");
    }
}
