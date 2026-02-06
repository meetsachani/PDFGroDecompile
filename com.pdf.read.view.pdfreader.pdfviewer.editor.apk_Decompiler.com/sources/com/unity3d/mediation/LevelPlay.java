package com.unity3d.mediation;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.a4;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.wm;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import com.unity3d.mediation.segment.LevelPlaySegment;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public final class LevelPlay {
    @NotNull
    public static final LevelPlay INSTANCE = new LevelPlay();

    public enum AdFormat {
        BANNER("banner"),
        INTERSTITIAL("interstitial"),
        REWARDED("rewarded"),
        NATIVE_AD("nativeAd");
        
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

    private LevelPlay() {
    }

    public static final void addImpressionDataListener(@NotNull LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        C8255OooO0o0.OooOOO0(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog.API.info("adding listener: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
        wm.a.a(levelPlayImpressionDataListener);
    }

    @NotNull
    public static final String getSdkVersion() {
        IronLog.API.info("");
        return "8.10.0";
    }

    public static final void init(@NotNull Context context, @NotNull LevelPlayInitRequest levelPlayInitRequest, @NotNull LevelPlayInitListener levelPlayInitListener) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(levelPlayInitRequest, "initRequest");
        C8255OooO0o0.OooOOO0(levelPlayInitListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        wm.a.a(context, levelPlayInitRequest, levelPlayInitListener);
    }

    public static final void launchTestSuite(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        IronLog.API.info("");
        p.j().b(context);
    }

    public static final void removeImpressionDataListener(@NotNull LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        C8255OooO0o0.OooOOO0(levelPlayImpressionDataListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog.API.info("removing listener: ".concat(levelPlayImpressionDataListener.getClass().getSimpleName()));
        wm.a.b(levelPlayImpressionDataListener);
    }

    public static final void setAdaptersDebug(boolean z) {
        IronLog ironLog = IronLog.API;
        ironLog.info("enabled: " + z);
        p.j().setAdaptersDebug(z);
    }

    public static final void setConsent(boolean z) {
        IronLog ironLog = IronLog.API;
        ironLog.info("consent: " + z);
        p.j().a(z);
    }

    public static final boolean setDynamicUserId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, IronSourceConstants.EVENTS_DYNAMIC_USER_ID);
        IronLog.API.info("dynamicUserId: ".concat(str));
        return p.j().setDynamicUserId(str);
    }

    public static final void setMetaData(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        IronLog ironLog = IronLog.API;
        ironLog.info("key = " + str + ", value = " + str2);
        wm.a.a(str, str2);
    }

    public static final void setNetworkData(@NotNull String str, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, "networkKey");
        C8255OooO0o0.OooOOO0(jSONObject, "networkData");
        IronLog ironLog = IronLog.API;
        ironLog.info("networkKey = " + str + ", networkData = " + jSONObject);
        p.j().b(str, jSONObject);
    }

    public static final void setSegment(@NotNull LevelPlaySegment levelPlaySegment) {
        C8255OooO0o0.OooOOO0(levelPlaySegment, a4.i);
        IronLog.API.info("");
        wm.a.b(levelPlaySegment);
    }

    public static final void validateIntegration(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        IronLog.API.info("");
        IntegrationHelper.validateIntegration(context);
    }

    public static final void setMetaData(@NotNull String str, @NotNull List<String> list) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(list, "values");
        IronLog ironLog = IronLog.API;
        ironLog.info("key = " + str + ", values = " + list);
        p.j().a(str, list);
    }
}
