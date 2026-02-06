package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class HeartbeatMissingError extends VungleError {
    public HeartbeatMissingError() {
        super(Sdk$SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT, "Ad closed without receiving heartbeat", (C8263OyIbF7L6XB) null);
    }
}
