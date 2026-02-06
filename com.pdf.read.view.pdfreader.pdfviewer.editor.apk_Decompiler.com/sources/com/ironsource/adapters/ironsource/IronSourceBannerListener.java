package com.ironsource.adapters.ironsource;

import android.widget.FrameLayout;
import com.ironsource.bh;
import com.ironsource.dh;
import com.ironsource.lp;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.sdk.BannerSmashListener;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.zj;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

class IronSourceBannerListener implements lp {
    private WeakReference<IronSourceAdapter> mAdapter;
    private final String mDemandSourceName;
    private final BannerSmashListener mListener;

    public IronSourceBannerListener(IronSourceAdapter ironSourceAdapter, BannerSmashListener bannerSmashListener, String str) {
        this.mDemandSourceName = str;
        this.mListener = bannerSmashListener;
        this.mAdapter = new WeakReference<>(ironSourceAdapter);
    }

    public void onBannerClick() {
        C5436HISPj7KHQ7.OooOO0o(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
        this.mListener.onBannerAdClicked();
    }

    public void onBannerInitFailed(String str) {
        C5436HISPj7KHQ7.OooOO0o(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
    }

    public void onBannerInitSuccess() {
        C5436HISPj7KHQ7.OooOO0o(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
    }

    public void onBannerLoadFail(String str) {
        C5436HISPj7KHQ7.OooOO0o(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
        BannerSmashListener bannerSmashListener = this.mListener;
        bannerSmashListener.onBannerAdLoadFailed(ErrorBuilder.buildLoadFailedError("load failed - error = " + str));
    }

    public void onBannerLoadSuccess(zj zjVar, dh dhVar) {
        C5436HISPj7KHQ7.OooOO0o(new StringBuilder(), this.mDemandSourceName, " bannerListener", IronLog.ADAPTER_CALLBACK);
        if (this.mAdapter.get() == null) {
            return;
        }
        if (dhVar == null) {
            this.mListener.onBannerAdLoadFailed(ErrorBuilder.adContainerIsNull(this.mAdapter.get().getProviderName()));
            return;
        }
        ConcurrentHashMap<String, ArrayList<zj>> concurrentHashMap = this.mAdapter.get().mDemandSourceToBnAd;
        if (concurrentHashMap.get(this.mDemandSourceName) == null) {
            concurrentHashMap.put(this.mDemandSourceName, new ArrayList());
        }
        concurrentHashMap.get(this.mDemandSourceName).add(zjVar);
        bh size = dhVar.getSize();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(size.c(), size.a());
        layoutParams.gravity = 17;
        this.mListener.onBannerAdLoaded(dhVar, layoutParams);
    }

    public void onBannerShowSuccess() {
        C5436HISPj7KHQ7.OooOO0o(new StringBuilder(), this.mDemandSourceName, " onBannerShowSuccess", IronLog.ADAPTER_CALLBACK);
        BannerSmashListener bannerSmashListener = this.mListener;
        if (bannerSmashListener != null) {
            bannerSmashListener.onBannerAdShown();
        }
    }
}
