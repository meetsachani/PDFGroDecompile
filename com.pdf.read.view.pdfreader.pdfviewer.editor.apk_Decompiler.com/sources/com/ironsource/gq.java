package com.ironsource;

import com.google.firebase.sessions.settings.RemoteSettings;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

public final class gq {
    @NotNull
    private final String a;

    public gq(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "baseControllerUrl");
        this.a = str;
    }

    @NotNull
    public final String a() {
        String str = this.a;
        String substring = str.substring(0, OooOO0.o0000(str, RemoteSettings.FORWARD_SLASH_STRING, 6));
        C8255OooO0o0.OooOO0o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
