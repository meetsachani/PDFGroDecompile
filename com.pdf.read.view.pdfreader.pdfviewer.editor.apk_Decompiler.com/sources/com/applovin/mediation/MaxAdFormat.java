package com.applovin.mediation;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.impl.l3;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.logging.type.LogSeverity;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.ironsource.mediationsdk.l;
import com.ironsource.s;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class MaxAdFormat {
    public static final MaxAdFormat APP_OPEN = new MaxAdFormat("APPOPEN", AdDebugInfo.TYPE_APP_OPEN);
    public static final MaxAdFormat BANNER = new MaxAdFormat(l.a, "Banner");
    public static final MaxAdFormat INTERSTITIAL = new MaxAdFormat("INTER", "Interstitial");
    public static final MaxAdFormat LEADER = new MaxAdFormat("LEADER", "Leader");
    public static final MaxAdFormat MREC = new MaxAdFormat("MREC", "MREC");
    public static final MaxAdFormat NATIVE = new MaxAdFormat("NATIVE", AdDebugInfo.TYPE_NATIVE);
    public static final MaxAdFormat REWARDED = new MaxAdFormat("REWARDED", AdDebugInfo.TYPE_REWARDED);
    @Deprecated
    public static final MaxAdFormat REWARDED_INTERSTITIAL = new MaxAdFormat("REWARDED_INTER", "Rewarded Interstitial");
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3594b;

    private MaxAdFormat(String str, String str2) {
        this.a = str;
        this.f3594b = str2;
    }

    public static MaxAdFormat formatFromString(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase("banner")) {
            return BANNER;
        }
        if (str.equalsIgnoreCase("mrec")) {
            return MREC;
        }
        if (str.equalsIgnoreCase("native")) {
            return NATIVE;
        }
        if (str.equalsIgnoreCase("leaderboard") || str.equalsIgnoreCase("leader")) {
            return LEADER;
        }
        if (str.equalsIgnoreCase("interstitial") || str.equalsIgnoreCase("inter")) {
            return INTERSTITIAL;
        }
        if (str.equalsIgnoreCase(C7804OooO0Oo.PLACEMENT_TYPE_APP_OPEN) || str.equalsIgnoreCase(FirebaseAnalytics.Event.APP_OPEN)) {
            return APP_OPEN;
        }
        if (str.equalsIgnoreCase("rewarded") || str.equalsIgnoreCase(s.j)) {
            return REWARDED;
        }
        o.h("AppLovinSdk", "Unknown ad format: ".concat(str));
        return null;
    }

    public AppLovinSdkUtils.Size getAdaptiveSize(Context context) {
        return getAdaptiveSize(-1, context);
    }

    @Deprecated
    public String getDisplayName() {
        return this.f3594b;
    }

    public String getLabel() {
        return this.a;
    }

    public AppLovinSdkUtils.Size getSize() {
        return this == BANNER ? new AppLovinSdkUtils.Size(Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50) : this == LEADER ? new AppLovinSdkUtils.Size(728, 90) : this == MREC ? new AppLovinSdkUtils.Size(LogSeverity.NOTICE_VALUE, 250) : new AppLovinSdkUtils.Size(0, 0);
    }

    public boolean isAdViewAd() {
        return this == BANNER || this == MREC || this == LEADER;
    }

    public boolean isBannerOrLeaderAd() {
        return this == BANNER || this == LEADER;
    }

    public boolean isFullscreenAd() {
        return this == INTERSTITIAL || this == APP_OPEN || this == REWARDED;
    }

    public String toString() {
        return C2371HISPj7KHQ7.OooO0oO(new StringBuilder("MaxAdFormat{label='"), this.a, "'}");
    }

    public AppLovinSdkUtils.Size getAdaptiveSize(int i, Context context) {
        if (this == BANNER || this == LEADER) {
            return l3.a(i, this, context);
        }
        return getSize();
    }
}
