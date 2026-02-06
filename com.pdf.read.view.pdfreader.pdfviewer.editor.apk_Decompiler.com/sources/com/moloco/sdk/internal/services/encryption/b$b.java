package com.moloco.sdk.internal.services.encryption;

import android.util.Base64;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;

public final class b$b extends Lambda implements Function0<String> {
    public static final b$b a = new b$b();

    public b$b() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final String invoke() {
        byte[] decode = Base64.decode(new byte[]{81, 85, 86, 84, 76, 48, 100, 68, 84, 83, 57, 79, 98, 49, 66, 104, 90, 71, 82, 112, 98, 109, 99, 61}, 0);
        C8255OooO0o0.OooOO0o(decode, "decode(byteArrayOf(81, 8… 99, 61), Base64.DEFAULT)");
        return C8337OooOOo0.o0OoOo0(decode);
    }
}
