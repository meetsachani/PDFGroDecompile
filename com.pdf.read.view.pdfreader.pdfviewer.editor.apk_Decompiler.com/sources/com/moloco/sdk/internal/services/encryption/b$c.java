package com.moloco.sdk.internal.services.encryption;

import android.util.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class b$c extends Lambda implements Function0<String> {
    public static final b$c a = new b$c();

    public b$c() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        byte[] decode = Base64.decode(new byte[]{85, 108, 78, 66}, 0);
        C8255OooO0o0.OooOO0o(decode, "decode(byteArrayOf(85, 1… 78, 66), Base64.DEFAULT)");
        return C8337OooOOo0.o0OoOo0(decode);
    }
}
