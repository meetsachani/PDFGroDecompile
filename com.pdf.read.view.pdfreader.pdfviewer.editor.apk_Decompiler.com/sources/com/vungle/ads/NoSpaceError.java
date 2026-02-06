package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class NoSpaceError extends VungleError {
    public NoSpaceError() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NoSpaceError(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "No space left on device" : str);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NoSpaceError(@NotNull String str) {
        super(Sdk$SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE, str, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, "msg");
    }
}
