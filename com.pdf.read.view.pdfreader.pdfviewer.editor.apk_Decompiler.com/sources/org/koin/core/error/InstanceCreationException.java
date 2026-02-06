package org.koin.core.error;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InstanceCreationException extends Exception {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InstanceCreationException(@NotNull String str, @NotNull Exception exc) {
        super(str, exc);
        C8255OooO0o0.OooOOO0(str, "msg");
        C8255OooO0o0.OooOOO0(exc, "parent");
    }
}
