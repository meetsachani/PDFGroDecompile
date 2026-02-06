package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.Nullable;

public final class AdMarkupJsonError extends VungleError {
    public AdMarkupJsonError(@Nullable String str) {
        super(Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD, C0810OooO0o.OooO0o("Unable to decode payload into BidPayload object. Error: ", str), (C8263OyIbF7L6XB) null);
    }
}
