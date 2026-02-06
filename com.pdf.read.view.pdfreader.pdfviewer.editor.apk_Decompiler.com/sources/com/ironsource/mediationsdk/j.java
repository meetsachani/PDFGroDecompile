package com.ironsource.mediationsdk;

import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.bidding.BiddingDataCallback;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public class j extends a<BannerAdListener> implements BannerSmashListener {
    public j(AbstractAdapter abstractAdapter, NetworkSettings networkSettings, UUID uuid) {
        super(abstractAdapter, networkSettings, IronSource.AD_UNIT.BANNER, uuid);
    }

    public void a(JSONObject jSONObject) {
        this.a.destroyBanner(jSONObject);
    }

    public IronSource.AD_UNIT b() {
        return IronSource.AD_UNIT.BANNER;
    }

    public void d(@NotNull JSONObject jSONObject) {
        this.a.onBannerViewBound(jSONObject);
    }

    public void e(@NotNull JSONObject jSONObject) {
        this.a.onBannerViewWillBind(jSONObject);
    }

    public void onBannerAdClicked() {
        IronLog.ADAPTER_CALLBACK.verbose(a());
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdClicked();
        }
    }

    public void onBannerAdLeftApplication() {
        IronLog.ADAPTER_CALLBACK.verbose(a());
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdLeftApplication();
        }
    }

    public void onBannerAdLoadFailed(IronSourceError ironSourceError) {
        IronLog ironLog = IronLog.ADAPTER_CALLBACK;
        ironLog.verbose(a("error = " + ironSourceError));
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdLoadFailed(a(ironSourceError) ? AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL : AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, ironSourceError.getErrorCode(), ironSourceError.getErrorMessage());
        }
    }

    public void onBannerAdLoaded(View view, FrameLayout.LayoutParams layoutParams) {
        IronLog.ADAPTER_CALLBACK.verbose(a());
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdLoadSuccess(view, layoutParams);
        }
    }

    public void onBannerAdScreenDismissed() {
        IronLog.ADAPTER_CALLBACK.verbose(a());
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdScreenDismissed();
        }
    }

    public void onBannerAdScreenPresented() {
        IronLog.ADAPTER_CALLBACK.verbose(a());
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdScreenPresented();
        }
    }

    public void onBannerAdShown() {
        IronLog.ADAPTER_CALLBACK.verbose(a());
        if (this.f4921b.get() != null) {
            ((BannerAdListener) this.f4921b.get()).onAdOpened();
        }
    }

    public void onBannerInitFailed(IronSourceError ironSourceError) {
    }

    public void onBannerInitSuccess() {
    }

    public void a(JSONObject jSONObject, JSONObject jSONObject2, AdData adData) {
        Integer num = adData.getInt("instanceType");
        IronSourceBannerLayout ironSourceBannerLayout = (IronSourceBannerLayout) adData.getAdUnitData().get("bannerLayout");
        if (num == null || num.intValue() != 1) {
            this.a.loadBannerForBidding(jSONObject, jSONObject2, adData.getServerData(), ironSourceBannerLayout, this);
            return;
        }
        this.a.loadBanner(jSONObject, jSONObject2, ironSourceBannerLayout, this);
    }

    public void a(JSONObject jSONObject, JSONObject jSONObject2, @NotNull BiddingDataCallback biddingDataCallback) {
        this.a.collectBannerBiddingData(jSONObject, jSONObject2, biddingDataCallback);
    }

    public boolean a(IronSourceError ironSourceError) {
        return ironSourceError.getErrorCode() == 606;
    }
}
