package oOOO0O0O.o0o0OO0O;

import android.content.Context;
import android.widget.FrameLayout;
import com.facebook.login.cWbN6pumKk;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.all_ads.banner.BannerAdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.ironsource.d9;
import java.util.Date;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0O.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C6271OyIbF7L6XB extends AdListener {
    public final /* synthetic */ String o000;
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ FrameLayout o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ Context o0000Oo;
    public final /* synthetic */ AdView o0000Oo0;
    public final /* synthetic */ String o0000OoO;
    public final /* synthetic */ boolean o0000o;
    public final /* synthetic */ BannerAdDataModel o0000o0;
    public final /* synthetic */ BannerAdListener o0000o0O;
    public final /* synthetic */ String o0000o0o;
    public final /* synthetic */ boolean o0000oO0;
    public final /* synthetic */ Pair o0000oOO;
    public final /* synthetic */ String o0000oOo;
    public final /* synthetic */ boolean o0000oo0;
    public final /* synthetic */ boolean o0000ooO;
    public final /* synthetic */ String o000O000;
    public final /* synthetic */ String o000O0o;
    public final /* synthetic */ String o000OoO;

    public C6271OyIbF7L6XB(FrameLayout frameLayout, String str, String str2, String str3, AdView adView, Context context, String str4, BannerAdDataModel bannerAdDataModel, BannerAdListener bannerAdListener, String str5, boolean z, boolean z2, Pair pair, String str6, boolean z3, boolean z4, String str7, String str8, String str9, String str10) {
        this.o0000OO0 = frameLayout;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = str3;
        this.o0000Oo0 = adView;
        this.o0000Oo = context;
        this.o0000OoO = str4;
        this.o0000o0 = bannerAdDataModel;
        this.o0000o0O = bannerAdListener;
        this.o0000o0o = str5;
        this.o0000o = z;
        this.o0000oO0 = z2;
        this.o0000oOO = pair;
        this.o0000oOo = str6;
        this.o0000oo0 = z3;
        this.o0000ooO = z4;
        this.o000 = str7;
        this.o000O000 = str8;
        this.o000OoO = str9;
        this.o000O0o = str10;
    }

    public final void onAdClicked() {
        super.onAdClicked();
        C6291HISPj7KHQ7.cWbN6pumKk(false);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000Oo0;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO, this.o000, this.o0000OOo, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId2 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
        adAutoLogger.logAdClick(this.o0000Oo, "Banner", adUnitId2, this.o0000OoO);
    }

    public final void onAdClosed() {
        super.onAdClosed();
        C6291HISPj7KHQ7.cWbN6pumKk(true);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000Oo0;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO, this.o000OoO, this.o0000OOo, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        C8255OooO0o0.OooOOO0(loadAdError, "error");
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000Oo0;
        DxDJysLV5r.invoke(this.o0000OO, this.o0000o0o, this.o0000OOo, adView.getAdUnitId(), "", null, String.valueOf(loadAdError.getCode()));
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
        String message = loadAdError.getMessage();
        String valueOf = String.valueOf(loadAdError.getCode());
        String str = this.o0000OoO;
        adAutoLogger.logAdLoadFailure(this.o0000Oo, "Banner", adUnitId, str, System.currentTimeMillis() - System.currentTimeMillis(), message, valueOf);
        BannerAdDataModel bannerAdDataModel = this.o0000o0;
        bannerAdDataModel.setLoadedTime(0);
        bannerAdDataModel.setAdStatus(2);
        bannerAdDataModel.setAdLoading(false);
        bannerAdDataModel.setMBannerAdView((AdView) null);
        if (!this.o0000o || !this.o0000oO0) {
            Map eyd3OXAZgV = C6270OooO00o.mBannersAdMap;
            String str2 = this.o0000OoO;
            if (eyd3OXAZgV.containsKey(str2)) {
                BannerAdDataModel bannerAdDataModel2 = (BannerAdDataModel) C6270OooO00o.mBannersAdMap.get(str2);
                if (bannerAdDataModel2 != null) {
                    bannerAdDataModel2.setMBannerAdView((AdView) null);
                }
                C6270OooO00o.mBannersAdMap.remove(str2);
            }
            BannerAdListener bannerAdListener = this.o0000o0O;
            if (bannerAdListener != null) {
                bannerAdListener.onAdFailToLoad();
                return;
            }
            return;
        }
        int i = C6270OooO00o.HISPj7KHQ7;
        C6270OooO00o.BsUTWEAMAI(this.o0000Oo, this.o0000OOo, this.o0000OoO, this.o0000oOO, this.o0000oOo, this.o0000oo0, this.o0000OO0, true, this.o0000ooO, false, this.o0000o0O);
    }

    public final void onAdImpression() {
        super.onAdImpression();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000Oo0;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO, this.o000O000, this.o0000OOo, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId2 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
        AdAutoLogger.logAdEventAuto$default(adAutoLogger, "Banner", adUnitId2, this.o0000OoO, "Impression", this.o0000Oo, 0, 0, (String) null, 224, (Object) null);
        BannerAdListener bannerAdListener = this.o0000o0O;
        if (bannerAdListener != null) {
            bannerAdListener.onAdImpression();
        }
    }

    public final void onAdLoaded() {
        super.onAdLoaded();
        FrameLayout frameLayout = this.o0000OO0;
        if (frameLayout != null) {
            frameLayout.setTag(Boolean.TRUE);
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000Oo0;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO, this.o0000OOO, this.o0000OOo, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId2 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId2, "getAdUnitId(...)");
        AdAutoLogger adAutoLogger2 = adAutoLogger;
        adAutoLogger2.logAdLoadSuccess(this.o0000Oo, "Banner", adUnitId2, this.o0000OoO, System.currentTimeMillis() - System.currentTimeMillis());
        String adUnitId3 = adView.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId3, "getAdUnitId(...)");
        Context context = this.o0000Oo;
        adAutoLogger.logAdShow(context, "Banner", adUnitId3, this.o0000OoO);
        BannerAdDataModel bannerAdDataModel = this.o0000o0;
        bannerAdDataModel.setAdStatus(1);
        bannerAdDataModel.setAdLoading(false);
        bannerAdDataModel.setMBannerAdView(adView);
        bannerAdDataModel.setLoadedTime(new Date().getTime());
        C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(16);
        C8255OooO0o0.OooOOO0(context, "context");
        String str = this.o0000OO;
        C8255OooO0o0.OooOOO0(str, d9.h.j0);
        adView.setOnPaidEventListener(new cWbN6pumKk((Object) str, (Object) context, (Object) adView, (Object) oooo0o0));
        BannerAdListener bannerAdListener = this.o0000o0O;
        if (bannerAdListener != null) {
            bannerAdListener.onAdLoad();
        }
        bannerAdDataModel.setOldActName(this.o0000OOo);
    }

    public final void onAdOpened() {
        super.onAdOpened();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdView adView = this.o0000Oo0;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OO, this.o000O0o, this.o0000OOo, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
    }
}
