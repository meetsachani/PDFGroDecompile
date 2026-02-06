package io.ktor.utils.io.core.internal;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class MalformedUTF8InputException extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MalformedUTF8InputException(@NotNull String str) {
        super(str);
        C8255OooO0o0.OooOOO0(str, "message");
    }
}
