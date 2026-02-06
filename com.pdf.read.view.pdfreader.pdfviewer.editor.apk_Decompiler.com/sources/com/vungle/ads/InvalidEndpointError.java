package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class InvalidEndpointError extends VungleError {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public InvalidEndpointError(@NotNull Sdk$SDKError.Reason reason, @NotNull String str) {
        super(reason, str, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(reason, "reason");
        C8255OooO0o0.OooOOO0(str, "msg");
    }
}
