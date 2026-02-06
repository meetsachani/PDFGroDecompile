package com.bytedance.sdk.openadsdk.api.banner;

import android.content.Context;
import com.bytedance.sdk.openadsdk.utils.Eq;
import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class PAGBannerSize {
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(LogSeverity.NOTICE_VALUE, 250);
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);
    private int EM;
    private int Eq = 1;
    private int Is;
    private int vDE;

    public PAGBannerSize(int i, int i2) {
        this.Is = i;
        this.vDE = i2;
    }

    public static PAGBannerSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(Context context, int i) {
        int Is2 = Eq.Is(context, i, 0);
        if (Is2 == Eq.Is) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, Is2);
        pAGBannerSize.Eq = 2;
        return pAGBannerSize;
    }

    public static PAGBannerSize getCurrentOrientationInlineAdaptiveBannerAdSize(Context context, int i) {
        int Is2 = Eq.Is(context, 0);
        if (Is2 == Eq.Is) {
            return new PAGBannerSize(-1, -1);
        }
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, 0);
        pAGBannerSize.EM = Is2;
        pAGBannerSize.Eq = 3;
        return pAGBannerSize;
    }

    public static PAGBannerSize getInlineAdaptiveBannerAdSize(int i, int i2) {
        PAGBannerSize pAGBannerSize = new PAGBannerSize(i, 0);
        pAGBannerSize.EM = i2;
        pAGBannerSize.Eq = 3;
        return pAGBannerSize;
    }

    public int getHeight() {
        return this.vDE;
    }

    public int getMaxHeight() {
        return this.EM;
    }

    public int getType() {
        return this.Eq;
    }

    public int getWidth() {
        return this.Is;
    }
}
