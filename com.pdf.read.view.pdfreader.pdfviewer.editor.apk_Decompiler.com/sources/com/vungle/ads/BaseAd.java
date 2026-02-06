package com.vungle.ads;

import android.content.Context;
import com.ironsource.d9;
import com.vungle.ads.internal.AdInternal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oOOo.C7524SJowARcXwM;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OOOo0.C7814HISPj7KHQ7;
import oOOO0O0O.oO0OOOo0.C7817OooO0oO;
import oOOO0O0O.oO0OOOo0.C7818OooO0oo;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OOOo0.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class BaseAd implements C7814HISPj7KHQ7 {
    @NotNull
    private final eyd3OXAZgV adConfig;
    @NotNull
    private final C8218SJowARcXwM adInternal$delegate = HISPj7KHQ7.Wja3o2vx62(new BaseAd$adInternal$2(this));
    @Nullable
    private C7818OooO0oo adListener;
    @NotNull
    private final Context context;
    @Nullable
    private String creativeId;
    @NotNull
    private final C7847OoooOO0 displayToClickMetric;
    @Nullable
    private String eventId;
    @NotNull
    private final C7843OoooO leaveApplicationMetric;
    @NotNull
    private final C7753OooO0oO logEntry;
    @NotNull
    private final String placementId;
    @NotNull
    private final C7847OoooOO0 presentToDisplayMetric;
    @NotNull
    private final C7847OoooOO0 requestToResponseMetric;
    @NotNull
    private final C7847OoooOO0 responseToShowMetric;
    @NotNull
    private final C7843OoooO rewardedMetric;
    @NotNull
    private final C7847OoooOO0 showToCloseMetric;
    @NotNull
    private final C7847OoooOO0 showToFailMetric;
    @NotNull
    private final C8218SJowARcXwM signalManager$delegate;
    @Nullable
    private C7524SJowARcXwM signaledAd;

    public BaseAd(@NotNull Context context2, @NotNull String str, @NotNull eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(str, d9.j);
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adConfig");
        this.context = context2;
        this.placementId = str;
        this.adConfig = eyd3oxazgv;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        this.signalManager$delegate = HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new BaseAd$special$$inlined$inject$1(context2));
        C7753OooO0oO oooO0oO = new C7753OooO0oO();
        oooO0oO.setPlacementRefId$vungle_ads_release(str);
        this.logEntry = oooO0oO;
        this.requestToResponseMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.responseToShowMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS);
        this.presentToDisplayMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_PRESENT_TO_DISPLAY_DURATION_MS);
        this.showToFailMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_FAIL_DURATION_MS);
        this.displayToClickMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS);
        this.leaveApplicationMetric = new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_LEAVE_APPLICATION);
        this.rewardedMetric = new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_REWARD_USER);
        this.showToCloseMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_CLOSE_DURATION_MS);
    }

    public static /* synthetic */ void getRequestToResponseMetric$vungle_ads_release$annotations() {
    }

    private final void onLoadEnd() {
        this.requestToResponseMetric.markEnd();
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.requestToResponseMetric, this.logEntry, (String) null, 4, (Object) null);
        this.responseToShowMetric.markStart();
    }

    @NotNull
    public Boolean canPlayAd() {
        boolean z = false;
        if (AdInternal.canPlayAd$default(getAdInternal$vungle_ads_release(), false, 1, (Object) null) == null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @NotNull
    public abstract AdInternal constructAdInternal$vungle_ads_release(@NotNull Context context2);

    @NotNull
    public final eyd3OXAZgV getAdConfig() {
        return this.adConfig;
    }

    @NotNull
    public final AdInternal getAdInternal$vungle_ads_release() {
        return (AdInternal) this.adInternal$delegate.getValue();
    }

    @Nullable
    public final C7818OooO0oo getAdListener() {
        return this.adListener;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final String getCreativeId() {
        return this.creativeId;
    }

    @NotNull
    public final C7847OoooOO0 getDisplayToClickMetric$vungle_ads_release() {
        return this.displayToClickMetric;
    }

    @Nullable
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final C7843OoooO getLeaveApplicationMetric$vungle_ads_release() {
        return this.leaveApplicationMetric;
    }

    @NotNull
    public final C7753OooO0oO getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @NotNull
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    public final C7847OoooOO0 getPresentToDisplayMetric$vungle_ads_release() {
        return this.presentToDisplayMetric;
    }

    @NotNull
    public final C7847OoooOO0 getRequestToResponseMetric$vungle_ads_release() {
        return this.requestToResponseMetric;
    }

    @NotNull
    public final C7847OoooOO0 getResponseToShowMetric$vungle_ads_release() {
        return this.responseToShowMetric;
    }

    @NotNull
    public final C7843OoooO getRewardedMetric$vungle_ads_release() {
        return this.rewardedMetric;
    }

    @NotNull
    public final C7847OoooOO0 getShowToCloseMetric$vungle_ads_release() {
        return this.showToCloseMetric;
    }

    @NotNull
    public final C7847OoooOO0 getShowToFailMetric$vungle_ads_release() {
        return this.showToFailMetric;
    }

    @NotNull
    public final SignalManager getSignalManager$vungle_ads_release() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    @Nullable
    public final C7524SJowARcXwM getSignaledAd$vungle_ads_release() {
        return this.signaledAd;
    }

    public void load(@Nullable String str) {
        this.requestToResponseMetric.markStart();
        getAdInternal$vungle_ads_release().loadAd(this.placementId, str, new C7817OooO0oO(this, str));
    }

    public void onAdLoaded$vungle_ads_release(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        oooOo0.setAdConfig(this.adConfig);
        this.creativeId = oooOo0.getCreativeId();
        String eventId2 = oooOo0.eventId();
        this.eventId = eventId2;
        C7524SJowARcXwM sJowARcXwM = this.signaledAd;
        if (sJowARcXwM != null) {
            sJowARcXwM.setEventId(eventId2);
        }
    }

    public void onLoadFailure$vungle_ads_release(@NotNull BaseAd baseAd, @NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        C8255OooO0o0.OooOOO0(vungleError, "vungleError");
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseAd$onLoadFailure$1(this, vungleError));
        onLoadEnd();
    }

    public void onLoadSuccess$vungle_ads_release(@NotNull BaseAd baseAd, @Nullable String str) {
        C8255OooO0o0.OooOOO0(baseAd, "baseAd");
        C7756OooOOOo.INSTANCE.runOnUiThread(new BaseAd$onLoadSuccess$1(this));
        onLoadEnd();
    }

    public final void setAdListener(@Nullable C7818OooO0oo oooO0oo) {
        this.adListener = oooO0oo;
    }

    public final void setSignaledAd$vungle_ads_release(@Nullable C7524SJowARcXwM sJowARcXwM) {
        this.signaledAd = sJowARcXwM;
    }
}
