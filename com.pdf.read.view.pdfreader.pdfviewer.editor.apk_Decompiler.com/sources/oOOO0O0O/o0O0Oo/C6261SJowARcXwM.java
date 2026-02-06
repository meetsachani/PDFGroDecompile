package oOOO0O0O.o0o0OO;

import android.content.Context;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.nativead.NativeAd;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o0o0OO.SJowARcXwM  reason: case insensitive filesystem */
public final class C6261SJowARcXwM extends AdListener {
    public final /* synthetic */ String o000;
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ String o0000OO0;
    public final /* synthetic */ AdDataModel o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ long o0000Oo;
    public final /* synthetic */ String o0000Oo0;
    public final /* synthetic */ Context o0000OoO;
    public final /* synthetic */ NativeAdListener o0000o;
    public final /* synthetic */ String o0000o0;
    public final /* synthetic */ CommonAdModelListener o0000o0O;
    public final /* synthetic */ int o0000o0o;
    public final /* synthetic */ Function0 o0000oO0;
    public final /* synthetic */ String o0000oOO;
    public final /* synthetic */ String o0000oOo;
    public final /* synthetic */ String o0000oo0;
    public final /* synthetic */ String o0000ooO;

    public C6261SJowARcXwM(String str, String str2, AdDataModel adDataModel, String str3, String str4, long j, Context context, String str5, CommonAdModelListener commonAdModelListener, int i, NativeAdListener nativeAdListener, Function0 function0, String str6, String str7, String str8, String str9, String str10) {
        this.o0000OO0 = str;
        this.o0000OO = str2;
        this.o0000OOO = adDataModel;
        this.o0000OOo = str3;
        this.o0000Oo0 = str4;
        this.o0000Oo = j;
        this.o0000OoO = context;
        this.o0000o0 = str5;
        this.o0000o0O = commonAdModelListener;
        this.o0000o0o = i;
        this.o0000o = nativeAdListener;
        this.o0000oO0 = function0;
        this.o0000oOO = str6;
        this.o0000oOo = str7;
        this.o0000oo0 = str8;
        this.o0000ooO = str9;
        this.o000 = str10;
    }

    public final void onAdClicked() {
        String str;
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        super.onAdClicked();
        NativeAdListener nativeAdListener = this.o0000o;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClick();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OOO;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000oOO, str, this.o0000Oo0, adDataModel != null ? adDataModel.getOldActName() : null, (adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
        AdAutoLogger.INSTANCE.logAdClick(this.o0000OoO, AdDebugInfo.TYPE_NATIVE, this.o0000Oo0, this.o0000o0);
    }

    public final void onAdClosed() {
        String str;
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        super.onAdClosed();
        C6291HISPj7KHQ7.SJowARcXwM(true);
        NativeAdListener nativeAdListener = this.o0000o;
        if (nativeAdListener != null) {
            nativeAdListener.onAdClosed();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OOO;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000oo0, str, this.o0000Oo0, adDataModel != null ? adDataModel.getOldActName() : null, (adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        String str;
        Function0<Unit> nativeOrBannerAdLoadedCallback;
        Object obj;
        C8255OooO0o0.OooOOO0(loadAdError, "error");
        super.onAdFailedToLoad(loadAdError);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OOO;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        ArrayList<AdDataModel> arrayList = null;
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000OO, str, this.o0000Oo0, adDataModel != null ? adDataModel.getOldActName() : null, null, String.valueOf(loadAdError.getCode()));
        AdAutoLogger.INSTANCE.logAdLoadFailure(this.o0000OoO, AdDebugInfo.TYPE_NATIVE, this.o0000Oo0, this.o0000o0, System.currentTimeMillis() - this.o0000Oo, loadAdError.getMessage(), String.valueOf(loadAdError.getCode()));
        CommonAdModelListener commonAdModelListener = this.o0000o0O;
        if (commonAdModelListener != null) {
            commonAdModelListener.onFailedData(adDataModel, this.o0000o0o);
        }
        ArrayList arrayList2 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000o0)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (adsCachedModel != null) {
                arrayList = adsCachedModel.getCachedAdList();
            }
        }
        if (arrayList != null && OooOO0.o00000(arrayList, adDataModel)) {
            C8259OooOO0O.OyIbF7L6XB(arrayList).remove(adDataModel);
        }
        NativeAdListener nativeAdListener = this.o0000o;
        if (nativeAdListener != null) {
            nativeAdListener.onAdFailToLoad();
        }
        this.o0000oO0.invoke();
        if (adDataModel != null) {
            adDataModel.setAdLoading(false);
        }
        if (adDataModel != null && (nativeOrBannerAdLoadedCallback = adDataModel.getNativeOrBannerAdLoadedCallback()) != null) {
            nativeOrBannerAdLoadedCallback.invoke();
        }
    }

    public final void onAdImpression() {
        String str;
        ArrayList<AdDataModel> arrayList;
        Object obj;
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        super.onAdImpression();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OOO;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        Boolean bool = null;
        DxDJysLV5r.invoke(this.o0000OO0, this.o000, str, this.o0000Oo0, adDataModel != null ? adDataModel.getOldActName() : null, (adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
        AdAutoLogger.logAdEventAuto$default(AdAutoLogger.INSTANCE, AdDebugInfo.TYPE_NATIVE, this.o0000Oo0, this.o0000o0, "Impression", this.o0000OoO, this.o0000o0o, 0, (String) null, PsExtractor.AUDIO_STREAM, (Object) null);
        if (adDataModel != null && adDataModel.getWantToDestroyObjectAfterImpression()) {
            ArrayList arrayList2 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000o0)) {
                        break;
                    }
                }
                AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
                if (adsCachedModel != null) {
                    arrayList = adsCachedModel.getCachedAdList();
                    if (arrayList != null && arrayList.contains(adDataModel)) {
                        arrayList.remove(adDataModel);
                    }
                }
            }
            arrayList = null;
            arrayList.remove(adDataModel);
        }
        NativeAdListener nativeAdListener = this.o0000o;
        if (nativeAdListener != null) {
            if (adDataModel != null) {
                bool = Boolean.valueOf(adDataModel.getWantToDestroyObjectAfterImpression());
            }
            nativeAdListener.onAdImpression(bool);
        }
    }

    public final void onAdLoaded() {
        String str;
        Function0<Unit> nativeOrBannerAdLoadedCallback;
        NativeAd mNativeAd;
        NativeAd mNativeAd2;
        ResponseInfo responseInfo;
        super.onAdLoaded();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OOO;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        String str3 = null;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        if (!(adDataModel == null || (mNativeAd2 = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd2.getResponseInfo()) == null)) {
            str3 = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000oOo, str2, this.o0000Oo0, oldActName, str3, null);
        if (!(adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null)) {
            mNativeAd.setOnPaidEventListener(new C6254BsUTWEAMAI(this.o0000OoO, this.o0000OO0, this.o0000Oo0, 0));
        }
        this.o0000oO0.invoke();
        if (adDataModel != null) {
            adDataModel.setAdLoading(false);
        }
        if (adDataModel != null && (nativeOrBannerAdLoadedCallback = adDataModel.getNativeOrBannerAdLoadedCallback()) != null) {
            nativeOrBannerAdLoadedCallback.invoke();
        }
    }

    public final void onAdOpened() {
        String str;
        Function0<Unit> callback;
        NativeAd mNativeAd;
        ResponseInfo responseInfo;
        NativeAdListener nativeAdListener = this.o0000o;
        if (nativeAdListener != null) {
            nativeAdListener.onAdOpened();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OOO;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        String str3 = null;
        String oldActName = adDataModel != null ? adDataModel.getOldActName() : null;
        if (!(adDataModel == null || (mNativeAd = adDataModel.getMNativeAd()) == null || (responseInfo = mNativeAd.getResponseInfo()) == null)) {
            str3 = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OO0, this.o0000ooO, str2, this.o0000Oo0, oldActName, str3, null);
        if (!(adDataModel == null || (callback = adDataModel.getCallback()) == null)) {
            callback.invoke();
        }
        C6291HISPj7KHQ7.SJowARcXwM(false);
    }
}
