package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.mediation.ads.MaxNativeAdLoaderImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdLoader;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.LinkedList;
import java.util.Queue;

public class p2 extends MaxNativeAdListener implements MaxAdRevenueListener {
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final MaxNativeAdLoader f3424b;
    private final Queue c = new LinkedList();
    private boolean d = false;
    private final Object e = new Object();
    private a f;

    public interface a {
        void onAdRevenuePaid(MaxAd maxAd);

        void onNativeAdClicked(MaxAd maxAd);

        void onNativeAdLoadFailed(String str, MaxError maxError);

        void onNativeAdLoaded();
    }

    public p2(MaxAdPlacerSettings maxAdPlacerSettings, Context context, a aVar) {
        this.a = maxAdPlacerSettings.getMaxPreloadedAdCount();
        this.f = aVar;
        MaxNativeAdLoader maxNativeAdLoader = new MaxNativeAdLoader(maxAdPlacerSettings.getAdUnitId(), context);
        this.f3424b = maxNativeAdLoader;
        maxNativeAdLoader.setNativeAdListener(this);
        maxNativeAdLoader.setRevenueListener(this);
        maxNativeAdLoader.setPlacement(maxAdPlacerSettings.getPlacement());
        maxNativeAdLoader.setLocalExtraParameter(MaxNativeAdLoaderImpl.KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE, h.NATIVE_AD_PLACER);
    }

    public void a(MaxAd maxAd) {
        this.f3424b.destroy(maxAd);
    }

    public MaxAd b() {
        MaxAd maxAd;
        synchronized (this.e) {
            maxAd = null;
            while (!this.c.isEmpty()) {
                try {
                    if (maxAd != null) {
                        if (!maxAd.getNativeAd().isExpired()) {
                            break;
                        }
                    }
                    maxAd = (MaxAd) this.c.remove();
                } finally {
                }
            }
            e();
        }
        return maxAd;
    }

    public void c() {
        this.f = null;
        a();
        this.f3424b.destroy();
    }

    public boolean d() {
        boolean z;
        synchronized (this.e) {
            z = !this.c.isEmpty();
        }
        return z;
    }

    public void e() {
        synchronized (this.e) {
            try {
                if (!this.d && this.c.size() < this.a) {
                    this.d = true;
                    this.f3424b.loadAd();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onAdRevenuePaid(MaxAd maxAd) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.onAdRevenuePaid(maxAd);
        }
    }

    public void onNativeAdClicked(MaxAd maxAd) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.onNativeAdClicked(maxAd);
        }
    }

    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        a aVar = this.f;
        if (aVar != null) {
            aVar.onNativeAdLoadFailed(str, maxError);
        }
    }

    public void onNativeAdLoaded(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        synchronized (this.e) {
            this.c.add(maxAd);
            this.d = false;
            e();
        }
        a aVar = this.f;
        if (aVar != null) {
            aVar.onNativeAdLoaded();
        }
    }

    public void a() {
        synchronized (this.e) {
            try {
                for (MaxAd a2 : this.c) {
                    a(a2);
                }
                this.c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        return this.f3424b.render(maxNativeAdView, maxAd);
    }
}
