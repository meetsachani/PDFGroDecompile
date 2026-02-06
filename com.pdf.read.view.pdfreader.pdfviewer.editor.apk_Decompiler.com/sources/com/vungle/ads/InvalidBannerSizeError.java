package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class InvalidBannerSizeError extends VungleError {
    public InvalidBannerSizeError() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InvalidBannerSizeError(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str);
    }

    public InvalidBannerSizeError(@Nullable String str) {
        super(Sdk$SDKError.Reason.BANNER_VIEW_INVALID_SIZE, C0810OooO0o.OooO0o("Invalidate size for banner ad: ", str), (C8263OyIbF7L6XB) null);
    }
}
