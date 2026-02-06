package com.vungle.ads.internal.load;

import android.content.Context;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.InvalidBidPayloadError;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00o0o.OooO0OO;
import org.jetbrains.annotations.NotNull;

public final class RealtimeAdLoader extends BaseAdLoader {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RealtimeAdLoader(@NotNull Context context, @NotNull VungleApiClient vungleApiClient, @NotNull C7768HISPj7KHQ7 hISPj7KHQ7, @NotNull C7506Wja3o2vx62 wja3o2vx62, @NotNull C7406OooO0o0 oooO0o0, @NotNull OooOO0O oooOO0O, @NotNull AdRequest adRequest) {
        super(context, vungleApiClient, hISPj7KHQ7, wja3o2vx62, oooO0o0, oooOO0O, adRequest);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(vungleApiClient, "vungleApiClient");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "sdkExecutors");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "omInjector");
        C8255OooO0o0.OooOOO0(oooO0o0, "downloader");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        C8255OooO0o0.OooOOO0(adRequest, "adRequest");
    }

    /* renamed from: requestAd$lambda-0  reason: not valid java name */
    private static final VungleApiClient m4366requestAd$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (VungleApiClient) sJowARcXwM.getValue();
    }

    private final void sendWinNotification(List<String> list) {
        if (list == null || !list.isEmpty()) {
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new RealtimeAdLoader$sendWinNotification$$inlined$inject$1(getContext()));
            if (list != null) {
                for (String oooO0oO : list) {
                    oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(m4367sendWinNotification$lambda2(HISPj7KHQ7), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.WIN_NOTIFICATION).withLogEntry(getLogEntry$vungle_ads_release()).build(), false, 2, (Object) null);
                }
            }
        }
    }

    /* renamed from: sendWinNotification$lambda-2  reason: not valid java name */
    private static final oOOO0O0O.oO0OoooO.OooOO0O m4367sendWinNotification$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (oOOO0O0O.oO0OoooO.OooOO0O) sJowARcXwM.getValue();
    }

    public void onAdLoadReady() {
        C7449OooOo0 advertisement$vungle_ads_release = getAdvertisement$vungle_ads_release();
        sendWinNotification(advertisement$vungle_ads_release != null ? advertisement$vungle_ads_release.getWinNotifications() : null);
    }

    public void requestAd() {
        BidPayload adMarkup = getAdRequest().getAdMarkup();
        if (adMarkup == null) {
            onAdLoadFailed(new InvalidBidPayloadError().setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
            return;
        }
        if (ConfigManager.INSTANCE.rtaDebuggingEnabled()) {
            try {
                String decodedAdsResponse = adMarkup.getDecodedAdsResponse();
                OooO.Companion.d("RTA_DEBUGGER", String.valueOf(decodedAdsResponse));
                ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
                C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new RealtimeAdLoader$requestAd$$inlined$inject$1(getContext()));
                if (decodedAdsResponse != null) {
                    new OooO0OO(m4366requestAd$lambda0(HISPj7KHQ7)).reportAdMarkup(decodedAdsResponse);
                }
            } catch (Throwable unused) {
            }
        }
        C7449OooOo0 adPayload = adMarkup.getAdPayload();
        Integer version = adMarkup.getVersion();
        if (version == null || version.intValue() != 2 || adPayload == null) {
            onAdLoadFailed(new AdMarkupInvalidError("The ad response did not contain valid ad markup").setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
        } else {
            handleAdMetaData$vungle_ads_release(adPayload, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.CONFIG_LOADED_FROM_ADM_LOAD));
        }
    }
}
