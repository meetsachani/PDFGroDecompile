package com.vungle.ads;

import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import org.jetbrains.annotations.NotNull;

@C8197BsUTWEAMAI
public enum BannerAdSize {
    VUNGLE_MREC("mrec", LogSeverity.NOTICE_VALUE, 250),
    BANNER("banner", Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50),
    BANNER_SHORT("banner_short", LogSeverity.NOTICE_VALUE, 50),
    BANNER_LEADERBOARD("banner_leaderboard", 728, 90);
    
    private final int height;
    @NotNull
    private final String sizeName;
    private final int width;

    private BannerAdSize(String str, int i, int i2) {
        this.sizeName = str;
        this.width = i;
        this.height = i2;
    }

    public final int getHeight() {
        return this.height;
    }

    @NotNull
    public final String getSizeName() {
        return this.sizeName;
    }

    public final int getWidth() {
        return this.width;
    }
}
