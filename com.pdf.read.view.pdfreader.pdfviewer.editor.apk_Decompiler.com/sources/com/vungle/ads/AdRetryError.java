package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class AdRetryError extends VungleError {
    public AdRetryError() {
        super(Sdk$SDKError.Reason.AD_RESPONSE_RETRY_AFTER, "Ads retry-after: Server is busy", (C8263OyIbF7L6XB) null);
    }
}
