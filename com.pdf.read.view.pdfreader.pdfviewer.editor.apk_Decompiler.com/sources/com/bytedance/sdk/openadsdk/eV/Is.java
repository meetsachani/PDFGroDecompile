package com.bytedance.sdk.openadsdk.eV;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.hi;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.Is.eV.vDE;
import com.bytedance.sdk.openadsdk.Is.vDE.eV;
import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.PAGRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerSize;
import com.bytedance.sdk.openadsdk.api.factory.IADLoader;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialRequest;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeRequest;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenRequest;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedRequest;
import com.bytedance.sdk.openadsdk.common.rJU;
import com.bytedance.sdk.openadsdk.core.Da.bTR;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.reflect.Method;

public class Is implements IADTypeLoaderFactory {
    public IADLoader<PAGBannerRequest, PAGBannerAdLoadListener> createBannerAdLoader() {
        return new IADLoader<PAGBannerRequest, PAGBannerAdLoadListener>() {
            /* renamed from: Is */
            public void loadAd(String str, PAGBannerRequest pAGBannerRequest, PAGBannerAdLoadListener pAGBannerAdLoadListener) {
                if (!com.bytedance.sdk.openadsdk.Is.Is.Is(str, (PAGRequest) pAGBannerRequest, (PAGLoadListener) pAGBannerAdLoadListener)) {
                    AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                    com.bytedance.sdk.openadsdk.Is.Is.Is(codeId, pAGBannerRequest);
                    if (!TextUtils.isEmpty(pAGBannerRequest.getAdString())) {
                        codeId.withBid(pAGBannerRequest.getAdString());
                    }
                    final PAGBannerSize adSize = pAGBannerRequest.getAdSize();
                    if (adSize != null) {
                        if (adSize.getType() == 3) {
                            codeId.setExpressViewAcceptedSize((float) adSize.getWidth(), (float) adSize.getMaxHeight());
                        } else {
                            codeId.setExpressViewAcceptedSize((float) adSize.getWidth(), (float) adSize.getHeight());
                        }
                        codeId.setBannerType(adSize.getType());
                    }
                    AdSlot build = codeId.setRequestExtraMap(pAGBannerRequest.getExtraInfo()).build();
                    com.bytedance.sdk.openadsdk.Is.Is.Is is = new com.bytedance.sdk.openadsdk.Is.Is.Is(pAGBannerAdLoadListener);
                    final com.bytedance.sdk.openadsdk.Is.Is.Is is2 = is;
                    final PAGBannerRequest pAGBannerRequest2 = pAGBannerRequest;
                    final AdSlot adSlot = build;
                    com.bytedance.sdk.openadsdk.Is.Is.Is((Da) new Da("loadBannerExpressAd") {
                        public void run() {
                            if (!uQ.EM().sWS() && sp.iEF()) {
                                is2.onError(-18, "Blind mode does not allow requesting ads");
                            } else if (!com.bytedance.sdk.openadsdk.Is.Is.Is(is2)) {
                                PAGBannerSize pAGBannerSize = adSize;
                                if (pAGBannerSize != null && ((pAGBannerSize.getType() == 2 || adSize.getType() == 3) && TextUtils.isEmpty(pAGBannerRequest2.getAdString()))) {
                                    int EM2 = Ayh.EM(uQ.Is());
                                    int rJU = Ayh.rJU(uQ.Is());
                                    int height = adSize.getType() == 2 ? adSize.getHeight() : adSize.getMaxHeight();
                                    if (adSize.getWidth() > EM2 || adSize.getWidth() <= 0 || height > rJU || height < 0) {
                                        com.bytedance.sdk.openadsdk.Is.Is.Is is = is2;
                                        is.onError(-19, "The banner size invalid width=" + adSize.getWidth() + ",height=" + height);
                                        return;
                                    }
                                }
                                AdSlot adSlot = adSlot;
                                if (adSlot == null) {
                                    is2.onError(-4, "adslot is null");
                                    return;
                                }
                                adSlot.setNativeAdType(1);
                                adSlot.setDurationSlotType(1);
                                bTR.Is(uQ.Is()).Is(adSlot, 1, (rJU) is2);
                            }
                        }
                    }, (PAGLoadListener) is, build);
                }
            }
        };
    }

    public IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener> createInterstitialAdLoader() {
        return new IADLoader<PAGInterstitialRequest, PAGInterstitialAdLoadListener>() {
            /* renamed from: Is */
            public void loadAd(String str, PAGInterstitialRequest pAGInterstitialRequest, PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
                if (!com.bytedance.sdk.openadsdk.Is.Is.Is(str, (PAGRequest) pAGInterstitialRequest, (PAGLoadListener) pAGInterstitialAdLoadListener)) {
                    AdSlot.Builder codeId = new AdSlot.Builder().setRequestExtraMap(pAGInterstitialRequest.getExtraInfo()).setCodeId(str);
                    com.bytedance.sdk.openadsdk.Is.Is.Is(codeId, pAGInterstitialRequest);
                    if (!TextUtils.isEmpty(pAGInterstitialRequest.getAdString())) {
                        codeId.withBid(pAGInterstitialRequest.getAdString());
                    }
                    final AdSlot build = codeId.build();
                    final com.bytedance.sdk.openadsdk.Is.Eq.Is is = new com.bytedance.sdk.openadsdk.Is.Eq.Is(pAGInterstitialAdLoadListener);
                    com.bytedance.sdk.openadsdk.Is.Is.Is((Da) new Da("loadInterstitialAd") {
                        public void run() {
                            if (!uQ.EM().sWS() && sp.iEF()) {
                                is.onError(-18, "Blind mode does not allow requesting ads");
                            } else if (!com.bytedance.sdk.openadsdk.Is.Is.Is(is)) {
                                if (build == null) {
                                    is.onError(-4, "adslot is null");
                                    return;
                                }
                                try {
                                    Method Is2 = hi.Is("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadFull", Context.class, AdSlot.class, PAGInterstitialAdLoadListener.class);
                                    if (Is2 != null) {
                                        Is2.invoke((Object) null, new Object[]{uQ.Is(), build, is});
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }, (PAGLoadListener) is, build);
                }
            }
        };
    }

    public IADLoader<PAGNativeRequest, PAGNativeAdLoadListener> createNativeAdLoader() {
        return new IADLoader<PAGNativeRequest, PAGNativeAdLoadListener>() {
            /* renamed from: Is */
            public void loadAd(String str, PAGNativeRequest pAGNativeRequest, PAGNativeAdLoadListener pAGNativeAdLoadListener) {
                if (!com.bytedance.sdk.openadsdk.Is.Is.Is(str, (PAGRequest) pAGNativeRequest, (PAGLoadListener) pAGNativeAdLoadListener)) {
                    final eV eVVar = new eV(pAGNativeAdLoadListener);
                    AdSlot.Builder withBid = new AdSlot.Builder().setCodeId(str).withBid(pAGNativeRequest != null ? pAGNativeRequest.getAdString() : null);
                    com.bytedance.sdk.openadsdk.Is.Is.Is(withBid, pAGNativeRequest);
                    final AdSlot build = withBid.setRequestExtraMap(pAGNativeRequest.getExtraInfo()).build();
                    com.bytedance.sdk.openadsdk.Is.Is.Is((Da) new Da("loadFeedAd") {
                        public void run() {
                            if (!uQ.EM().sWS() && sp.iEF()) {
                                eVVar.onError(-18, "Blind mode does not allow requesting ads");
                            } else if (!com.bytedance.sdk.openadsdk.Is.Is.Is(eVVar)) {
                                if (build == null) {
                                    eVVar.onError(-4, "adslot is null");
                                    return;
                                }
                                try {
                                    Method Is2 = hi.Is("com.bytedance.sdk.openadsdk.TTC5Proxy", "loadFeed", Context.class, AdSlot.class, PAGNativeAdLoadListener.class);
                                    if (Is2 != null) {
                                        Is2.invoke((Object) null, new Object[]{uQ.Is(), build, eVVar});
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }, (PAGLoadListener) eVVar, build);
                }
            }
        };
    }

    public IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener> createOpenAdLoader() {
        return new IADLoader<PAGAppOpenRequest, PAGAppOpenAdLoadListener>() {
            /* access modifiers changed from: private */
            public int vDE;

            /* renamed from: Is */
            public void loadAd(String str, PAGAppOpenRequest pAGAppOpenRequest, PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener) {
                if (!com.bytedance.sdk.openadsdk.Is.Is.Is(str, (PAGRequest) pAGAppOpenRequest, (PAGLoadListener) pAGAppOpenAdLoadListener)) {
                    AdSlot.Builder builder = new AdSlot.Builder();
                    com.bytedance.sdk.openadsdk.Is.Is.Is(builder, pAGAppOpenRequest);
                    if (!TextUtils.isEmpty(pAGAppOpenRequest.getAdString())) {
                        builder.withBid(pAGAppOpenRequest.getAdString());
                    }
                    final AdSlot build = builder.setCodeId(str).setRequestExtraMap(pAGAppOpenRequest.getExtraInfo()).build();
                    this.vDE = pAGAppOpenRequest.getTimeout();
                    final com.bytedance.sdk.openadsdk.Is.EM.Is is = new com.bytedance.sdk.openadsdk.Is.EM.Is(pAGAppOpenAdLoadListener);
                    com.bytedance.sdk.openadsdk.Is.Is.Is((Da) new Da("loadSplashAd") {
                        public void run() {
                            try {
                                if (!uQ.EM().sWS() && sp.iEF()) {
                                    is.onError(-18, "Blind mode does not allow requesting ads");
                                } else if (!com.bytedance.sdk.openadsdk.Is.Is.Is(is)) {
                                    if (build == null) {
                                        is.onError(-4, "adslot is null");
                                        return;
                                    }
                                    Method Is2 = hi.Is("com.bytedance.sdk.openadsdk.TTC2Proxy", "load", Context.class, AdSlot.class, PAGAppOpenAdLoadListener.class, Integer.TYPE);
                                    if (Is2 != null) {
                                        Is2.invoke((Object) null, new Object[]{uQ.Is(), build, is, Integer.valueOf(AnonymousClass1.this.vDE)});
                                    }
                                }
                            } catch (Throwable th) {
                                ySz.Is("ADNFactory", "open component maybe not exist, please check", th);
                            }
                        }
                    }, (PAGLoadListener) is, build);
                }
            }
        };
    }

    public IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener> createRewardAdLoader() {
        return new IADLoader<PAGRewardedRequest, PAGRewardedAdLoadListener>() {
            /* renamed from: Is */
            public void loadAd(String str, PAGRewardedRequest pAGRewardedRequest, PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
                if (!com.bytedance.sdk.openadsdk.Is.Is.Is(str, (PAGRequest) pAGRewardedRequest, (PAGLoadListener) pAGRewardedAdLoadListener)) {
                    AdSlot.Builder codeId = new AdSlot.Builder().setCodeId(str);
                    if (!TextUtils.isEmpty(pAGRewardedRequest.getAdString())) {
                        codeId.withBid(pAGRewardedRequest.getAdString());
                    }
                    com.bytedance.sdk.openadsdk.Is.Is.Is(codeId, pAGRewardedRequest);
                    final AdSlot build = codeId.setRequestExtraMap(pAGRewardedRequest.getExtraInfo()).build();
                    final vDE vde = new vDE(pAGRewardedAdLoadListener);
                    com.bytedance.sdk.openadsdk.Is.Is.Is((Da) new Da("loadRewardVideoAd") {
                        public void run() {
                            if (!uQ.EM().sWS() && sp.iEF()) {
                                vde.onError(-18, "Blind mode does not allow requesting ads");
                            } else if (!com.bytedance.sdk.openadsdk.Is.Is.Is(vde)) {
                                if (build == null) {
                                    vde.onError(-4, "adslot is null");
                                    return;
                                }
                                try {
                                    Method Is2 = hi.Is("com.bytedance.sdk.openadsdk.TTC3Proxy", "loadReward", Context.class, AdSlot.class, PAGRewardedAdLoadListener.class);
                                    if (Is2 != null) {
                                        Is2.invoke((Object) null, new Object[]{uQ.Is(), build, vde});
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }, (PAGLoadListener) vde, build);
                }
            }
        };
    }
}
