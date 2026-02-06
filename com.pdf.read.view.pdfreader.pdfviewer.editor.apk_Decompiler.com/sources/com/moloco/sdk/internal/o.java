package com.moloco.sdk.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public enum o implements HISPj7KHQ7 {
    AD_LOAD_LIMIT_REACHED,
    BID_LOAD_ERROR_CANNOT_PROCESS_BID_RESPONSE,
    BID_LOAD_ERROR_CANNOT_PARSE_BID_RESPONSE,
    AD_SHOW_ERROR_NOT_LOADED,
    AD_SHOW_ERROR_ALREADY_DISPLAYING;

    @NotNull
    public String a() {
        return name();
    }
}
