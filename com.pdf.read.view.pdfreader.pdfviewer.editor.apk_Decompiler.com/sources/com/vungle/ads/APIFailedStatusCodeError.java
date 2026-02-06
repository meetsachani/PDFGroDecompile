package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class APIFailedStatusCodeError extends VungleError {
    public APIFailedStatusCodeError() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ APIFailedStatusCodeError(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str);
    }

    public APIFailedStatusCodeError(@Nullable String str) {
        super(Sdk$SDKError.Reason.API_FAILED_STATUS_CODE, C0810OooO0o.OooO0o("Failed to get a successful response: ", str), (C8263OyIbF7L6XB) null);
    }
}
