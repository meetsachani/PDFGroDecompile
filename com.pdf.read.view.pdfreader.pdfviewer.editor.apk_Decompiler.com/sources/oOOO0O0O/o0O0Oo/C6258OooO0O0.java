package oOOO0O0O.o0o0OO;

import android.content.Context;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.all_ads.p000native.eyd3OXAZgV;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.ironsource.d9;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO.OooO0O0  reason: case insensitive filesystem */
public final class C6258OooO0O0 extends AdListener {
    public final /* synthetic */ String o000;
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ String o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ long o0000Oo;
    public final /* synthetic */ AdDataModel o0000Oo0;
    public final /* synthetic */ Context o0000OoO;
    public final /* synthetic */ int o0000o;
    public final /* synthetic */ String o0000o0;
    public final /* synthetic */ boolean o0000o0O;
    public final /* synthetic */ boolean o0000o0o;
    public final /* synthetic */ Pair o0000oO0;
    public final /* synthetic */ CommonAdModelListener o0000oOO;
    public final /* synthetic */ NativeAdListener o0000oOo;
    public final /* synthetic */ String o0000oo0;
    public final /* synthetic */ String o0000ooO;
    public final /* synthetic */ String o000O000;
    public final /* synthetic */ String o000OoO;

    public C6258OooO0O0(String str, String str2, String str3, String str4, AdDataModel adDataModel, long j, Context context, String str5, boolean z, boolean z2, int i, Pair pair, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener, String str6, String str7, String str8, String str9, String str10) {
        this.o0000OO0 = str;
        this.o0000OO = str2;
        this.o0000OOO = str3;
        this.o0000OOo = str4;
        this.o0000Oo0 = adDataModel;
        this.o0000Oo = j;
        this.o0000OoO = context;
        this.o0000o0 = str5;
        this.o0000o0O = z;
        this.o0000o0o = z2;
        this.o0000o = i;
        this.o0000oO0 = pair;
        this.o0000oOO = commonAdModelListener;
        this.o0000oOo = nativeAdListener;
        this.o0000oo0 = str6;
        this.o0000ooO = str7;
        this.o000 = str8;
        this.o000O000 = str9;
        this.o000OoO = str10;
    }

    public final void onAdClicked() {
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        super.onAdClicked();
        NativeAdListener nativeAdListener = this.o0000oOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        String str = null;
        AdDataModel adDataModel = this.o0000Oo0;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        if (!(adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null)) {
            str = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000oo0, this.o0000OOO, this.o0000OOo, oldActName, str, null);
        AdAutoLogger.INSTANCE.logAdClick(this.o0000OoO, AdDebugInfo.TYPE_NATIVE, this.o0000OOo, this.o0000o0);
    }

    public final void onAdClosed() {
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        super.onAdClosed();
        NativeAdListener nativeAdListener = this.o0000oOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClosed();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        String str = null;
        AdDataModel adDataModel = this.o0000Oo0;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        if (!(adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null)) {
            str = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o000, this.o0000OOO, this.o0000OOo, oldActName, str, null);
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        C8255OooO0o0.OooOOO0(loadAdError, "error");
        super.onAdFailedToLoad(loadAdError);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000Oo0;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000OO, this.o0000OOO, this.o0000OOo, oldActName, null, String.valueOf(loadAdError.getCode()));
        AdAutoLogger.INSTANCE.logAdLoadFailure(this.o0000OoO, AdDebugInfo.TYPE_NATIVE, this.o0000OOo, this.o0000o0, System.currentTimeMillis() - this.o0000Oo, loadAdError.getMessage(), String.valueOf(loadAdError.getCode()));
        if (!this.o0000o0O || !this.o0000o0o) {
            CommonAdModelListener commonAdModelListener = this.o0000oOO;
            if (commonAdModelListener != null) {
                commonAdModelListener.onFailedData(adDataModel, this.o0000o);
            }
            NativeAdListener nativeAdListener = this.o0000oOo;
            if (nativeAdListener != null) {
                nativeAdListener.onAdFailToLoad();
                return;
            }
            return;
        }
        int i = eyd3OXAZgV.HISPj7KHQ7;
        eyd3OXAZgV.BsUTWEAMAI(this.o0000OoO, this.o0000OOO, true, this.o0000Oo0, this.o0000o, this.o0000o0, this.o0000oO0, this.o0000oOO, this.o0000oOo, false);
    }

    public final void onAdImpression() {
        AdDataModel adDataModel;
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        super.onAdImpression();
        NativeAdListener nativeAdListener = this.o0000oOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdImpression(Boolean.FALSE);
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        String str = null;
        AdDataModel adDataModel2 = this.o0000Oo0;
        String oldActName = adDataModel2 != null ? adDataModel2.getOldActName() : null;
        if (!(adDataModel2 == null || (mNativeAd = adDataModel2.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null)) {
            str = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o000OoO, this.o0000OOO, this.o0000OOo, oldActName, str, null);
        AdAutoLogger.logAdEventAuto$default(AdAutoLogger.INSTANCE, AdDebugInfo.TYPE_NATIVE, this.o0000OOo, this.o0000o0, "Impression", this.o0000OoO, this.o0000o, 0, (String) null, PsExtractor.AUDIO_STREAM, (Object) null);
        Map Wja3o2vx62 = eyd3OXAZgV.preloadedNativeAdMap;
        String str2 = this.o0000o0;
        if (Wja3o2vx62.containsKey(str2) && (adDataModel = (AdDataModel) eyd3OXAZgV.preloadedNativeAdMap.get(str2)) != null && adDataModel.getWantToDestroyObjectAfterImpression()) {
            eyd3OXAZgV.preloadedNativeAdMap.remove(str2);
        }
    }

    public final void onAdLoaded() {
        NativeAd mNativeAd;
        NativeAd mNativeAd2;
        ResponseInfo responseInfo;
        super.onAdLoaded();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        String str = null;
        AdDataModel adDataModel = this.o0000Oo0;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        if (!(adDataModel == null || (mNativeAd2 = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd2.getResponseInfo()) == null)) {
            str = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000ooO, this.o0000OOO, this.o0000OOo, oldActName, str, null);
        if (adDataModel != null && (mNativeAd = adDataModel.getMNativeAd()) != null) {
            Context context = this.o0000OoO;
            C8255OooO0o0.OooOOO0(context, "context");
            String str2 = this.o0000OO0;
            C8255OooO0o0.OooOOO0(str2, d9.h.j0);
            String str3 = this.o0000OOo;
            C8255OooO0o0.OooOOO0(str3, "adID");
            mNativeAd.setOnPaidEventListener(new C6254BsUTWEAMAI(context, str2, str3, 1));
        }
    }

    public final void onAdOpened() {
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        NativeAdListener nativeAdListener = this.o0000oOo;
        if (nativeAdListener != null) {
            nativeAdListener.onAdOpened();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        String str = null;
        AdDataModel adDataModel = this.o0000Oo0;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        if (!(adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null)) {
            str = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o000O000, this.o0000OOO, this.o0000OOo, oldActName, str, null);
    }
}
