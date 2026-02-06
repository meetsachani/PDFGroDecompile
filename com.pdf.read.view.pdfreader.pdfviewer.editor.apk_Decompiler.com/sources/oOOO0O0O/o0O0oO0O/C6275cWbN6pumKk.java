package oOOO0O0O.o0o0OO0O;

import android.app.Activity;
import android.widget.FrameLayout;
import com.facebook.login.cWbN6pumKk;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.shimmer.ShimmerFrameLayout;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.ironsource.d9;
import kotlin.Pair;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0O.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6275cWbN6pumKk extends AdListener {
    public final /* synthetic */ Pair o000;
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ String o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ AdView o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Activity o0000Oo0;
    public final /* synthetic */ boolean o0000OoO;
    public final /* synthetic */ String o0000o;
    public final /* synthetic */ ShimmerFrameLayout o0000o0;
    public final /* synthetic */ FrameLayout o0000o0O;
    public final /* synthetic */ BannerAdListener o0000o0o;
    public final /* synthetic */ boolean o0000oO0;
    public final /* synthetic */ boolean o0000oOO;
    public final /* synthetic */ String o0000oOo;
    public final /* synthetic */ boolean o0000oo0;
    public final /* synthetic */ boolean o0000ooO;
    public final /* synthetic */ String o000O000;
    public final /* synthetic */ String o000O0o;
    public final /* synthetic */ String o000OoO;
    public final /* synthetic */ String o000Ooo;

    public C6275cWbN6pumKk(String str, String str2, String str3, AdView adView, Activity activity, String str4, boolean z, ShimmerFrameLayout shimmerFrameLayout, FrameLayout frameLayout, BannerAdListener bannerAdListener, String str5, boolean z2, boolean z3, String str6, boolean z4, boolean z5, Pair pair, String str7, String str8, String str9, String str10) {
        this.o0000OO0 = str;
        this.o0000OO = str2;
        this.o0000OOO = str3;
        this.o0000OOo = adView;
        this.o0000Oo0 = activity;
        this.o0000Oo = str4;
        this.o0000OoO = z;
        this.o0000o0 = shimmerFrameLayout;
        this.o0000o0O = frameLayout;
        this.o0000o0o = bannerAdListener;
        this.o0000o = str5;
        this.o0000oO0 = z2;
        this.o0000oOO = z3;
        this.o0000oOo = str6;
        this.o0000oo0 = z4;
        this.o0000ooO = z5;
        this.o000 = pair;
        this.o000O000 = str7;
        this.o000OoO = str8;
        this.o000O0o = str9;
        this.o000Ooo = str10;
    }

    public final void onAdClicked() {
        super.onAdClicked();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000OOo;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO0, this.o000O000, this.o0000OOO, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId2 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
        adAutoLogger.logAdClick(this.o0000Oo0, "Banner", adUnitId2, this.o0000Oo);
        BannerAdListener bannerAdListener = this.o0000o0o;
        if (bannerAdListener != null) {
            bannerAdListener.onAdClick();
        }
    }

    public final void onAdClosed() {
        super.onAdClosed();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000OOo;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO0, this.o000O0o, this.o0000OOO, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        BannerAdListener bannerAdListener = this.o0000o0o;
        if (bannerAdListener != null) {
            bannerAdListener.onAdClosed();
        }
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        C8255OooO0o0.OooOOO0(loadAdError, "p0");
        super.onAdFailedToLoad(loadAdError);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000OOo;
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000o, this.o0000OOO, adView.getAdUnitId(), "", null, String.valueOf(loadAdError.getCode()));
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
        String message = loadAdError.getMessage();
        String valueOf = String.valueOf(loadAdError.getCode());
        String str = this.o0000Oo;
        adAutoLogger.logAdLoadFailure(this.o0000Oo0, "Banner", adUnitId, str, System.currentTimeMillis() - System.currentTimeMillis(), message, valueOf);
        if (!this.o0000oO0 || !this.o0000oOO) {
            if (this.o0000OoO) {
                ShimmerFrameLayout shimmerFrameLayout = this.o0000o0;
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.DxDJysLV5r();
                }
                if (shimmerFrameLayout != null) {
                    shimmerFrameLayout.setVisibility(8);
                }
            }
            FrameLayout frameLayout = this.o0000o0O;
            frameLayout.removeAllViews();
            frameLayout.setVisibility(8);
            BannerAdListener bannerAdListener = this.o0000o0o;
            if (bannerAdListener != null) {
                bannerAdListener.onAdFailToLoad();
                return;
            }
            return;
        }
        C6273SJowARcXwM.HISPj7KHQ7(this.o0000Oo0, this.o0000OOO, this.o0000oOo, this.o0000oo0, this.o0000ooO, false, this.o0000o0O, this.o0000Oo, this.o000, this.o0000OoO, false, this.o0000o0o);
    }

    public final void onAdImpression() {
        super.onAdImpression();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000OOo;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO0, this.o000OoO, this.o0000OOO, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId2 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
        AdAutoLogger.logAdEventAuto$default(adAutoLogger, "Banner", adUnitId2, this.o0000Oo, "Impression", this.o0000Oo0, 0, 0, (String) null, 224, (Object) null);
        BannerAdListener bannerAdListener = this.o0000o0o;
        if (bannerAdListener != null) {
            bannerAdListener.onAdImpression();
        }
    }

    public final void onAdLoaded() {
        super.onAdLoaded();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000OOo;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000OO, this.o0000OOO, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId2 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
        AdAutoLogger adAutoLogger2 = adAutoLogger;
        adAutoLogger2.logAdLoadSuccess(this.o0000Oo0, "Banner", adUnitId2, this.o0000Oo, System.currentTimeMillis() - System.currentTimeMillis());
        String adUnitId3 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId3, "getAdUnitId(...)");
        Activity activity = this.o0000Oo0;
        adAutoLogger.logAdShow(activity, "Banner", adUnitId3, this.o0000Oo);
        boolean z = this.o0000OoO;
        FrameLayout frameLayout = this.o0000o0O;
        if (z) {
            ShimmerFrameLayout shimmerFrameLayout = this.o0000o0;
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.DxDJysLV5r();
            }
            if (shimmerFrameLayout != null) {
                shimmerFrameLayout.setVisibility(8);
            }
            frameLayout.removeView(shimmerFrameLayout);
        }
        adView.setVisibility(0);
        frameLayout.removeAllViews();
        frameLayout.addView(adView);
        C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(15);
        C8255OooO0o0.OooOOO0(activity, "context");
        String str = this.o0000OO0;
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        adView.setOnPaidEventListener(new cWbN6pumKk((Object) str, (Object) activity, (Object) adView, (Object) oooo0o0));
        BannerAdListener bannerAdListener = this.o0000o0o;
        if (bannerAdListener != null) {
            bannerAdListener.onAdLoad();
        }
    }

    public final void onAdOpened() {
        super.onAdOpened();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000OOo;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO0, this.o000Ooo, this.o0000OOO, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        BannerAdListener bannerAdListener = this.o0000o0o;
        if (bannerAdListener != null) {
            bannerAdListener.onAdOpened();
        }
    }
}
