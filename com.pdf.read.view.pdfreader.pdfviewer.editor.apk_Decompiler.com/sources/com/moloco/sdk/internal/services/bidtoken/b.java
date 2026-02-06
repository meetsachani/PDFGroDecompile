package com.moloco.sdk.internal.services.bidtoken;

import androidx.media3.common.PlaybackException;

public enum b {
    UNKNOWN(-100),
    HTTP_REQUEST_TIMEOUT(-101),
    UNKNOWN_HOST(PlaybackException.ERROR_CODE_AUTHENTICATION_EXPIRED);
    
    public final int a;

    /* access modifiers changed from: public */
    b(int i) {
        this.a = i;
    }

    public final int b() {
        return this.a;
    }
}
