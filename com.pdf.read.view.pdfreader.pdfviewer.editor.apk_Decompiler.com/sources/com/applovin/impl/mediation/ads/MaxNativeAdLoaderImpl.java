package com.applovin.impl.mediation.ads;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.a7;
import com.applovin.impl.f6;
import com.applovin.impl.g3;
import com.applovin.impl.h;
import com.applovin.impl.i;
import com.applovin.impl.l2;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.o1;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u2;
import com.applovin.impl.w4;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class MaxNativeAdLoaderImpl extends a implements a.C0016a, i.b {
    public static final String KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE = "ad_request_type";
    /* access modifiers changed from: private */
    public final c a = new c(this, (a) null);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f3382b;
    /* access modifiers changed from: private */
    public String c;
    private h d = h.PUBLISHER_INITIATED;
    /* access modifiers changed from: private */
    public final Object e = new Object();
    /* access modifiers changed from: private */
    public MaxNativeAdListener f;
    private final Map g = new HashMap();
    /* access modifiers changed from: private */
    public final Set h = new HashSet();

    public class a implements Runnable {
        final /* synthetic */ MaxNativeAd a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ List f3383b;
        final /* synthetic */ ViewGroup c;

        public a(MaxNativeAd maxNativeAd, List list, ViewGroup viewGroup) {
            this.a = maxNativeAd;
            this.f3383b = list;
            this.c = viewGroup;
        }

        public void run() {
            if (!this.a.prepareForInteraction(this.f3383b, this.c)) {
                o.h(MaxNativeAdLoaderImpl.this.tag, "Failed to prepare native ad for interaction...");
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ MaxNativeAdView a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ u2 f3384b;
        final /* synthetic */ MaxNativeAd c;

        public b(MaxNativeAdView maxNativeAdView, u2 u2Var, MaxNativeAd maxNativeAd) {
            this.a = maxNativeAdView;
            this.f3384b = u2Var;
            this.c = maxNativeAd;
        }

        public void run() {
            o oVar = MaxNativeAdLoaderImpl.this.logger;
            if (o.a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                o oVar2 = maxNativeAdLoaderImpl.logger;
                String str = maxNativeAdLoaderImpl.tag;
                oVar2.a(str, "Rendering native ad view: " + this.a);
            }
            MaxNativeAdLoaderImpl.this.sdk.z().d(this.f3384b);
            this.a.render(this.f3384b, MaxNativeAdLoaderImpl.this.a, MaxNativeAdLoaderImpl.this.sdk);
            this.c.setNativeAdView(this.a);
            if (!this.c.prepareForInteraction(this.a.getClickableViews(), this.a)) {
                this.c.prepareViewForInteraction(this.a);
            }
        }
    }

    public class c implements a.C0012a {
        private c() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a(MaxAd maxAd) {
            o oVar = MaxNativeAdLoaderImpl.this.logger;
            if (o.a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                maxNativeAdLoaderImpl.logger.a(maxNativeAdLoaderImpl.tag, "Native ad loaded");
            }
            u2 u2Var = (u2) maxAd;
            u2Var.g(MaxNativeAdLoaderImpl.this.f3382b);
            u2Var.f(MaxNativeAdLoaderImpl.this.c);
            synchronized (MaxNativeAdLoaderImpl.this.e) {
                MaxNativeAdLoaderImpl.this.h.add(u2Var);
            }
            MaxNativeAdView a2 = MaxNativeAdLoaderImpl.this.a(u2Var.J());
            if (a2 == null) {
                o oVar2 = MaxNativeAdLoaderImpl.this.logger;
                if (o.a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl2 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl2.logger.a(maxNativeAdLoaderImpl2.tag, "No custom view provided, checking template");
                }
                String o0 = u2Var.o0();
                if (StringUtils.isValidString(o0)) {
                    o oVar3 = MaxNativeAdLoaderImpl.this.logger;
                    if (o.a()) {
                        MaxNativeAdLoaderImpl maxNativeAdLoaderImpl3 = MaxNativeAdLoaderImpl.this;
                        o oVar4 = maxNativeAdLoaderImpl3.logger;
                        String str = maxNativeAdLoaderImpl3.tag;
                        oVar4.a(str, "Using template: " + o0 + "...");
                    }
                    a2 = new MaxNativeAdView(o0, k.o());
                }
            }
            if (a2 == null) {
                o oVar5 = MaxNativeAdLoaderImpl.this.logger;
                if (o.a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl4 = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl4.logger.a(maxNativeAdLoaderImpl4.tag, "No native ad view to render. Returning the native ad to be rendered later.");
                }
                o oVar6 = MaxNativeAdLoaderImpl.this.logger;
                if (o.a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl5 = MaxNativeAdLoaderImpl.this;
                    o oVar7 = maxNativeAdLoaderImpl5.logger;
                    String str2 = maxNativeAdLoaderImpl5.tag;
                    oVar7.a(str2, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=null, nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f);
                }
                l2.a(MaxNativeAdLoaderImpl.this.f, (MaxNativeAdView) null, maxAd, true);
                MaxNativeAdLoaderImpl.this.a(u2Var);
                return;
            }
            a(a2);
            MaxNativeAdLoaderImpl.this.a(a2, u2Var, u2Var.getNativeAd());
            o oVar8 = MaxNativeAdLoaderImpl.this.logger;
            if (o.a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl6 = MaxNativeAdLoaderImpl.this;
                o oVar9 = maxNativeAdLoaderImpl6.logger;
                String str3 = maxNativeAdLoaderImpl6.tag;
                oVar9.a(str3, "MaxNativeAdListener.onNativeAdLoaded(nativeAdView=" + a2 + ", nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f);
            }
            l2.a(MaxNativeAdLoaderImpl.this.f, a2, maxAd, true);
            MaxNativeAdLoaderImpl.this.a(u2Var);
            MaxNativeAdLoaderImpl.this.a(a2);
        }

        public void onAdClicked(MaxAd maxAd) {
            o oVar = MaxNativeAdLoaderImpl.this.logger;
            if (o.a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                o oVar2 = maxNativeAdLoaderImpl.logger;
                String str = maxNativeAdLoaderImpl.tag;
                oVar2.a(str, "MaxNativeAdListener.onNativeAdClicked(nativeAd=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.f);
            }
            l2.a(MaxNativeAdLoaderImpl.this.f, maxAd, true);
        }

        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        public void onAdDisplayed(MaxAd maxAd) {
        }

        public void onAdHidden(MaxAd maxAd) {
        }

        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxNativeAdView unused = MaxNativeAdLoaderImpl.this.a(((MaxErrorImpl) maxError).getLoadTag());
            o oVar = MaxNativeAdLoaderImpl.this.logger;
            if (o.a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                o oVar2 = maxNativeAdLoaderImpl.logger;
                String str2 = maxNativeAdLoaderImpl.tag;
                oVar2.a(str2, "MaxNativeAdListener.onNativeAdLoadFailed(adUnitId=" + str + ", error=" + maxError + "), listener=" + MaxNativeAdLoaderImpl.this.f);
            }
            l2.a(MaxNativeAdLoaderImpl.this.f, str, maxError, true);
        }

        public void onAdLoaded(MaxAd maxAd) {
            AppLovinSdkUtils.runOnUiThread(new HISPj7KHQ7(this, maxAd));
        }

        public void onAdRequestStarted(String str) {
        }

        public void onAdRevenuePaid(MaxAd maxAd) {
            o oVar = MaxNativeAdLoaderImpl.this.logger;
            if (o.a()) {
                MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                o oVar2 = maxNativeAdLoaderImpl.logger;
                String str = maxNativeAdLoaderImpl.tag;
                oVar2.a(str, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxNativeAdLoaderImpl.this.revenueListener);
            }
            l2.a(MaxNativeAdLoaderImpl.this.revenueListener, maxAd, true);
        }

        public /* synthetic */ c(MaxNativeAdLoaderImpl maxNativeAdLoaderImpl, a aVar) {
            this();
        }

        private void a(MaxNativeAdView maxNativeAdView) {
            u2 b2;
            b adViewTracker = maxNativeAdView.getAdViewTracker();
            if (adViewTracker != null && (b2 = adViewTracker.b()) != null) {
                o oVar = MaxNativeAdLoaderImpl.this.logger;
                if (o.a()) {
                    MaxNativeAdLoaderImpl maxNativeAdLoaderImpl = MaxNativeAdLoaderImpl.this;
                    maxNativeAdLoaderImpl.logger.a(maxNativeAdLoaderImpl.tag, "Destroying previous ad");
                }
                MaxNativeAdLoaderImpl.this.destroy(b2);
            }
        }
    }

    public MaxNativeAdLoaderImpl(String str, k kVar) {
        super(str, MaxAdFormat.NATIVE, "MaxNativeAdLoader", kVar);
        kVar.j().a((i.b) this);
        if (o.a()) {
            o oVar = this.logger;
            String str2 = this.tag;
            oVar.a(str2, "Created new MaxNativeAdLoader (" + this + ")");
        }
    }

    public void destroy() {
        this.f = null;
        this.sdk.j().b((i.b) this);
        synchronized (this.e) {
            this.g.clear();
            this.h.clear();
        }
        super.destroy();
    }

    public String getPlacement() {
        return this.f3382b;
    }

    public void handleNativeAdViewRendered(MaxAd maxAd) {
        MaxNativeAd nativeAd = ((u2) maxAd).getNativeAd();
        if (nativeAd != null) {
            b adViewTracker = nativeAd.getAdViewTracker();
            if (adViewTracker != null) {
                adViewTracker.c();
            } else if (o.a()) {
                this.logger.b(this.tag, "Failed to handle native ad rendered. Could not retrieve tracker. Ad might not have been registered via MaxNativeAdLoader.a(...).");
            }
        } else if (o.a()) {
            this.logger.b(this.tag, "Failed to handle native ad rendered. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
        }
    }

    public void loadAd(MaxNativeAdView maxNativeAdView) {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Loading native ad for '" + this.adUnitId + "' into '" + maxNativeAdView + "' and notifying " + this.a + "...");
        }
        this.extraParameters.put("integration_type", maxNativeAdView != null ? "custom_ad_view" : "no_ad_view");
        String lowerCase = UUID.randomUUID().toString().toLowerCase(Locale.US);
        a(lowerCase, maxNativeAdView);
        this.sdk.X().loadAd(this.adUnitId, lowerCase, MaxAdFormat.NATIVE, this.d, this.localExtraParameters, this.extraParameters, k.o(), this.a);
    }

    public void onAdExpired(o1 o1Var) {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Ad expired for ad unit id " + getAdUnitId());
        }
        if (o.a()) {
            o oVar2 = this.logger;
            String str2 = this.tag;
            oVar2.a(str2, "MaxNativeAdListener.onNativeAdExpired(nativeAd=" + o1Var + "), listener=" + this.f);
        }
        l2.b(this.f, (MaxAd) (u2) o1Var, true);
    }

    public void onCreativeIdGenerated(String str, String str2) {
        u2 u2Var;
        Iterator it2 = this.h.iterator();
        while (true) {
            if (!it2.hasNext()) {
                u2Var = null;
                break;
            }
            u2Var = (u2) it2.next();
            if (u2Var.O().equalsIgnoreCase(str)) {
                break;
            }
        }
        if (u2Var != null) {
            u2Var.h(str2);
            l2.b(this.adReviewListener, str2, (MaxAd) u2Var);
            synchronized (this.e) {
                this.h.remove(u2Var);
            }
        }
    }

    public void registerClickableViews(List<View> list, ViewGroup viewGroup, MaxAd maxAd) {
        u2 u2Var = (u2) maxAd;
        MaxNativeAd nativeAd = u2Var.getNativeAd();
        if (nativeAd != null) {
            u2Var.a(viewGroup);
            this.sdk.z().d(u2Var);
            a(u2Var);
            nativeAd.setClickableViews(list);
            nativeAd.setAdViewTracker(new b(u2Var, viewGroup, this.a, this.sdk));
            a aVar = new a(nativeAd, list, viewGroup);
            if (nativeAd.shouldPrepareViewForInteractionOnMainThread()) {
                AppLovinSdkUtils.runOnUiThread(aVar);
            } else {
                this.sdk.q0().a((w4) new f6(this.sdk, "renderMaxNativeAd", aVar), r5.b.MEDIATION);
            }
        } else if (o.a()) {
            this.logger.b(this.tag, "Failed to register native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
        }
    }

    public boolean render(MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (!(maxAd instanceof u2)) {
            o.h(this.tag, "Failed to render native ad. `ad` needs to be of type `MediatedNativeAd` to render.");
            return false;
        } else if (maxNativeAdView == null) {
            o.h(this.tag, "Failed to render native ad. `adView` to render cannot be null.");
            return false;
        } else {
            u2 u2Var = (u2) maxAd;
            MaxNativeAd nativeAd = u2Var.getNativeAd();
            if (nativeAd == null) {
                if (o.a()) {
                    this.logger.b(this.tag, "Failed to render native ad. Could not retrieve MaxNativeAd. The ad may have already been destroyed.");
                }
                return false;
            } else if (!nativeAd.isExpired() || ((Boolean) this.sdk.a(g3.q7)).booleanValue()) {
                a(maxNativeAdView, u2Var, nativeAd);
                a(maxNativeAdView);
                return true;
            } else {
                o.h(this.tag, "Cancelled rendering for expired native ad. Check if an ad is expired before displaying using `MaxAd.getNativeAd().isExpired()`");
                return false;
            }
        }
    }

    public void setCustomData(String str) {
        a7.b(str, this.tag);
        this.c = str;
    }

    public void setLocalExtraParameter(String str, Object obj) {
        super.setLocalExtraParameter(str, obj);
        if (KEY_EXTRA_PARAMETER_AD_REQUEST_TYPE.equalsIgnoreCase(str) && (obj instanceof h)) {
            this.d = (h) obj;
        }
    }

    public void setNativeAdListener(MaxNativeAdListener maxNativeAdListener) {
        if (o.a()) {
            o oVar = this.logger;
            String str = this.tag;
            oVar.a(str, "Setting native ad listener: " + maxNativeAdListener);
        }
        this.f = maxNativeAdListener;
    }

    public void setPlacement(String str) {
        this.f3382b = str;
    }

    public String toString() {
        return "MaxNativeAdLoader{adUnitId='" + this.adUnitId + "', nativeAdListener=" + this.f + ", revenueListener=" + this.revenueListener + '}';
    }

    /* access modifiers changed from: private */
    public void a(u2 u2Var) {
        if (!u2Var.n0().get()) {
            this.sdk.f().a(u2Var, this);
        }
    }

    private void a(String str, MaxNativeAdView maxNativeAdView) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.e) {
                this.g.put(str, maxNativeAdView);
            }
        }
    }

    public void destroy(MaxAd maxAd) {
        b adViewTracker;
        if (maxAd instanceof u2) {
            u2 u2Var = (u2) maxAd;
            if (!u2Var.r0()) {
                synchronized (this.e) {
                    this.h.remove(u2Var);
                }
                MaxNativeAdView l0 = u2Var.l0();
                if (!(l0 == null || (adViewTracker = l0.getAdViewTracker()) == null || !maxAd.equals(adViewTracker.b()))) {
                    l0.recycle();
                }
                MaxNativeAd nativeAd = u2Var.getNativeAd();
                if (!(nativeAd == null || nativeAd.getAdViewTracker() == null)) {
                    nativeAd.getAdViewTracker().a();
                }
                this.sdk.f().a((o1) u2Var);
                this.sdk.X().destroyAd(u2Var);
                if (this.sdk.R() != null) {
                    this.sdk.R().c(this.adUnitId, u2Var.J());
                } else {
                    this.sdk.Q().c(this.adUnitId, u2Var.J());
                }
            } else if (o.a()) {
                o oVar = this.logger;
                String str = this.tag;
                oVar.a(str, "Native ad (" + u2Var + ") has already been destroyed");
            }
        } else if (o.a()) {
            o oVar2 = this.logger;
            String str2 = this.tag;
            oVar2.a(str2, "Destroy failed on non-native ad(" + maxAd + ")");
        }
    }

    /* access modifiers changed from: private */
    public MaxNativeAdView a(String str) {
        MaxNativeAdView maxNativeAdView;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.e) {
            maxNativeAdView = (MaxNativeAdView) this.g.remove(str);
        }
        return maxNativeAdView;
    }

    /* access modifiers changed from: private */
    public void a(MaxNativeAdView maxNativeAdView, u2 u2Var, MaxNativeAd maxNativeAd) {
        u2Var.a(maxNativeAdView);
        a(u2Var);
        b bVar = new b(maxNativeAdView, u2Var, maxNativeAd);
        if (maxNativeAd.shouldPrepareViewForInteractionOnMainThread()) {
            AppLovinSdkUtils.runOnUiThread(bVar);
        } else {
            this.sdk.q0().a((w4) new f6(this.sdk, "renderMaxNativeAd", bVar), r5.b.MEDIATION);
        }
    }

    /* access modifiers changed from: private */
    public void a(MaxNativeAdView maxNativeAdView) {
        b adViewTracker = maxNativeAdView.getAdViewTracker();
        if (adViewTracker != null && maxNativeAdView.isAttachedToWindow()) {
            adViewTracker.c();
        }
    }
}
