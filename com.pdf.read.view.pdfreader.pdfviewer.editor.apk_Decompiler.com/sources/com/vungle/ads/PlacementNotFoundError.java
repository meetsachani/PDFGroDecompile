package com.vungle.ads;

import com.ironsource.d9;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class PlacementNotFoundError extends VungleError {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PlacementNotFoundError(@NotNull String str) {
        super(Sdk$SDKError.Reason.INVALID_PLACEMENT_ID, OooOOO0.OooO00o("Placement '", str, "' is invalid"), (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(str, d9.j);
    }
}
