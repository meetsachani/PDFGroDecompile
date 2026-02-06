package oOOO0O0O.o0o0OO0O;

import android.content.Context;
import com.facebook.login.cWbN6pumKk;
import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.ResponseInfo;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.ironsource.d9;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

/* renamed from: oOOO0O0O.o0o0OO0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6267BsUTWEAMAI extends AdListener {
    public final /* synthetic */ AdView o0000OO;
    public final /* synthetic */ AdDataModel o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ String o0000OOo;
    public final /* synthetic */ CommonAdModelListener o0000Oo;
    public final /* synthetic */ Context o0000Oo0;
    public final /* synthetic */ int o0000OoO;
    public final /* synthetic */ BannerAdListener o0000o0;
    public final /* synthetic */ Function0 o0000o0O;
    public final /* synthetic */ String o0000o0o;

    public C6267BsUTWEAMAI(AdDataModel adDataModel, AdView adView, String str, String str2, Context context, CommonAdModelListener commonAdModelListener, int i, BannerAdListener bannerAdListener, Function0 function0, String str3) {
        this.o0000OO0 = adDataModel;
        this.o0000OO = adView;
        this.o0000OOO = str;
        this.o0000OOo = str2;
        this.o0000Oo0 = context;
        this.o0000Oo = commonAdModelListener;
        this.o0000OoO = i;
        this.o0000o0 = bannerAdListener;
        this.o0000o0O = function0;
        this.o0000o0o = str3;
    }

    public final void onAdClicked() {
        String str;
        Function0<Unit> callback;
        super.onAdClicked();
        BannerAdListener bannerAdListener = this.o0000o0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdClick();
        }
        C6291HISPj7KHQ7.SJowARcXwM(false);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OO0;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        AdView adView = this.o0000OO;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OOO, "f_click", str2, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        if (adDataModel != null && (callback = adDataModel.getCallback()) != null) {
            callback.invoke();
        }
    }

    public final void onAdClosed() {
        String str;
        super.onAdClosed();
        BannerAdListener bannerAdListener = this.o0000o0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdClosed();
        }
        C6291HISPj7KHQ7.SJowARcXwM(true);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OO0;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        AdView adView = this.o0000OO;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OOO, "f_close", str2, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        String str;
        Object obj;
        C8255OooO0o0.OooOOO0(loadAdError, "error");
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OO0;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        AdView adView = this.o0000OO;
        DxDJysLV5r.invoke(this.o0000OOO, "f_ftl", str2, adView.getAdUnitId(), "", null, String.valueOf(loadAdError.getCode()));
        CommonAdModelListener commonAdModelListener = this.o0000Oo;
        if (commonAdModelListener != null) {
            if (adDataModel != null) {
                adDataModel.setMBannerAdView(adView);
            }
            commonAdModelListener.onFailedData(adDataModel, this.o0000OoO);
        }
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("banner");
        ArrayList<AdDataModel> arrayList2 = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000o0o)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (adsCachedModel != null) {
                arrayList2 = adsCachedModel.getCachedAdList();
            }
        }
        if (arrayList2 != null && OooOO0.o00000(arrayList2, adDataModel)) {
            C8259OooOO0O.OyIbF7L6XB(arrayList2).remove(adDataModel);
        }
        BannerAdListener bannerAdListener = this.o0000o0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdFailToLoad();
        }
        this.o0000o0O.invoke();
    }

    public final void onAdImpression() {
        String str;
        Object obj;
        super.onAdImpression();
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OO0;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        AdView adView = this.o0000OO;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        ArrayList<AdDataModel> arrayList = null;
        DxDJysLV5r.invoke(this.o0000OOO, "f_impr", str2, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
        ArrayList arrayList2 = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("banner");
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000o0o)) {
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
        BannerAdListener bannerAdListener = this.o0000o0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdImpression();
        }
    }

    public final void onAdLoaded() {
        String str;
        super.onAdLoaded();
        AdView adView = this.o0000OO;
        AdDataModel adDataModel = this.o0000OO0;
        if (adDataModel != null) {
            adDataModel.setMBannerAdView(adView);
        }
        if (adDataModel != null) {
            adDataModel.setLoadedTime(new Date().getTime());
        }
        String str2 = null;
        if (adDataModel != null) {
            adDataModel.setCallback((Function0<Unit>) null);
        }
        if (adDataModel != null) {
            adDataModel.setCurrentActName((String) null);
        }
        adView.setVisibility(0);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str3 = str;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        if (responseInfo != null) {
            str2 = responseInfo.getMediationAdapterClassName();
        }
        DxDJysLV5r.invoke(this.o0000OOO, "f_load", str3, adUnitId, "", str2, null);
        C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(14);
        Context context = this.o0000Oo0;
        C8255OooO0o0.OooOOO0(context, "context");
        String str4 = this.o0000OOO;
        C8255OooO0o0.OooOOO0(str4, d9.h.j0);
        adView.setOnPaidEventListener(new cWbN6pumKk((Object) str4, (Object) context, (Object) adView, (Object) oooo0o0));
        CommonAdModelListener commonAdModelListener = this.o0000Oo;
        if (commonAdModelListener != null) {
            commonAdModelListener.onLoadData(adDataModel, this.o0000OoO);
        }
        BannerAdListener bannerAdListener = this.o0000o0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdLoad();
        }
        this.o0000o0O.invoke();
    }

    public final void onAdOpened() {
        String str;
        super.onAdOpened();
        BannerAdListener bannerAdListener = this.o0000o0;
        if (bannerAdListener != null) {
            bannerAdListener.onAdOpened();
        }
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OO0;
        if (adDataModel == null || (str = adDataModel.getCurrentActName()) == null) {
            str = this.o0000OOo;
        }
        String str2 = str;
        AdView adView = this.o0000OO;
        String adUnitId = adView.getAdUnitId();
        ResponseInfo responseInfo = adView.getResponseInfo();
        DxDJysLV5r.invoke(this.o0000OOO, "f_open", str2, adUnitId, "", responseInfo != null ? responseInfo.getMediationAdapterClassName() : null, null);
    }
}
