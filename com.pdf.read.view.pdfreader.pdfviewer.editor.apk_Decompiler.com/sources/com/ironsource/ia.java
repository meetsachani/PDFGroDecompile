package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceAES;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ia implements pt<String> {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4837b;

    public ia(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "encryptedResponse");
        C8255OooO0o0.OooOOO0(str2, "descriptionKey");
        this.a = str;
        this.f4837b = str2;
    }

    @NotNull
    /* renamed from: b */
    public String a() {
        String decode = IronSourceAES.decode(this.f4837b, this.a);
        if (decode == null || decode.length() == 0) {
            throw new IllegalArgumentException("Decryption failed");
        }
        C8255OooO0o0.OooOO0o(decode, "value");
        return decode;
    }
}
