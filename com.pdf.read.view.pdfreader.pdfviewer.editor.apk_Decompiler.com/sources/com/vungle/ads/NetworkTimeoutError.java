package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class NetworkTimeoutError extends VungleError {
    public NetworkTimeoutError() {
        super(Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT, "Ads: Network Timeout", (C8263OyIbF7L6XB) null);
    }
}
