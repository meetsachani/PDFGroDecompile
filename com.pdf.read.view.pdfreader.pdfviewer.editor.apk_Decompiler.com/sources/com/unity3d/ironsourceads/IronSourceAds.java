package com.unity3d.ironsourceads;

import android.content.Context;
import com.ironsource.ck;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class IronSourceAds {
    @NotNull
    public static final IronSourceAds INSTANCE = new IronSourceAds();

    public enum AdFormat {
        BANNER("Banner"),
        INTERSTITIAL("Interstitial"),
        REWARDED("RewardedVideo");
        
        @NotNull
        private final String a;

        private AdFormat(String str) {
            this.a = str;
        }

        @NotNull
        public final String getValue() {
            return this.a;
        }
    }

    private IronSourceAds() {
    }

    public static final void enableDebugMode(boolean z) {
        IronLog ironLog = IronLog.API;
        ironLog.info("enabled: " + z);
        p.j().setAdaptersDebug(z);
    }

    @NotNull
    public static final String getSdkVersion() {
        IronLog.API.info("");
        return "8.10.0";
    }

    public static final void init(@NotNull Context context, @NotNull InitRequest initRequest, @NotNull InitListener initListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(initRequest, "initRequest");
        C8255OooO0o0.OooOOO0(initListener, "initializationListener");
        ck.a.a(context, initRequest, initListener);
    }

    public static final void setConsent(boolean z) {
        IronLog ironLog = IronLog.API;
        ironLog.info("consent: " + z);
        p.j().a(z);
    }

    public static final void setMetaData(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        IronLog ironLog = IronLog.API;
        ironLog.info("key = " + str + ", value = " + str2);
        ck.a.a(str, str2);
    }

    public static final void setMetaData(@NotNull String str, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(list, "values");
        IronLog ironLog = IronLog.API;
        ironLog.info("key = " + str + ", values = " + list);
        p.j().a(str, list);
    }
}
