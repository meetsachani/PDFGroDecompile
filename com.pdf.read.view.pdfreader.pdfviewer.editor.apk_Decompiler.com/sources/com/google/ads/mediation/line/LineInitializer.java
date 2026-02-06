package com.google.ads.mediation.line;

import android.content.Context;
import com.five_corp.ad.NeedChildDirectedTreatment;
import com.google.android.gms.ads.MobileAds;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import oOOO0O0O.o0OO0Ooo.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineInitializer {
    @NotNull
    public static final LineInitializer INSTANCE = new LineInitializer();
    @Nullable
    private static SJowARcXwM fiveAdConfig;

    private LineInitializer() {
    }

    @NotNull
    public final SJowARcXwM getFiveAdConfig(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        if (fiveAdConfig == null) {
            SJowARcXwM createFiveAdConfig = LineSdkFactory.INSTANCE.getDelegate$line_release().createFiveAdConfig(str);
            fiveAdConfig = createFiveAdConfig;
            if (createFiveAdConfig != null) {
                int tagForChildDirectedTreatment = MobileAds.getRequestConfiguration().getTagForChildDirectedTreatment();
                createFiveAdConfig.DxDJysLV5r = tagForChildDirectedTreatment != 0 ? tagForChildDirectedTreatment != 1 ? NeedChildDirectedTreatment.UNSPECIFIED : NeedChildDirectedTreatment.TRUE : NeedChildDirectedTreatment.FALSE;
            }
            SJowARcXwM sJowARcXwM = fiveAdConfig;
            if (sJowARcXwM != null) {
                sJowARcXwM.Wja3o2vx62 = LineMediationAdapter.Companion.isTestMode$line_release();
            }
        }
        SJowARcXwM sJowARcXwM2 = fiveAdConfig;
        C8255OooO0o0.OooOO0O(sJowARcXwM2, "null cannot be cast to non-null type com.five_corp.ad.FiveAdConfig");
        return sJowARcXwM2;
    }

    public final void initialize(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        LineSdkWrapper lineSdkWrapper = LineSdkWrapper.INSTANCE;
        if (!lineSdkWrapper.getDelegate$line_release().isInitialized()) {
            lineSdkWrapper.getDelegate$line_release().initialize(context, getFiveAdConfig(str));
        }
    }

    public final void resetFiveAdConfig$line_release() {
        fiveAdConfig = null;
    }
}
