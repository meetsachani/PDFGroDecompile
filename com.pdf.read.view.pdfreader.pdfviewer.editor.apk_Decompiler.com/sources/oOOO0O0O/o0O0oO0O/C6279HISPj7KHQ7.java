package oOOO0O0O.o0o0OO0o;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6279HISPj7KHQ7 extends InterstitialAdLoadCallback {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ AdDataModel o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ long o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Activity o0000Oo0;
    public final /* synthetic */ Function0 o0000OoO;
    public final /* synthetic */ FullScreenLoadListener o0000o0;

    public C6279HISPj7KHQ7(AdDataModel adDataModel, String str, String str2, long j, Activity activity, String str3, Function0 function0, FullScreenLoadListener fullScreenLoadListener) {
        this.o0000OO0 = adDataModel;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = j;
        this.o0000Oo0 = activity;
        this.o0000Oo = str3;
        this.o0000OoO = function0;
        this.o0000o0 = fullScreenLoadListener;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        Object obj;
        C8255OooO0o0.OooOOO0(loadAdError, "p0");
        super.onAdFailedToLoad(loadAdError);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        AdDataModel adDataModel = this.o0000OO0;
        String eventName = adDataModel.getEventName();
        if (eventName == null) {
            eventName = "";
        }
        DxDJysLV5r.invoke(eventName, C6281eyd3OXAZgV.FAIL_TO_LOAD, this.o0000OO, this.o0000OOO, adDataModel.getOldActName(), null, String.valueOf(loadAdError.getCode()));
        AdAutoLogger.INSTANCE.logAdLoadFailure(this.o0000Oo0, "Interstitial", this.o0000OOO, this.o0000Oo, System.currentTimeMillis() - this.o0000OOo, loadAdError.getMessage(), String.valueOf(loadAdError.getCode()));
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("interstitial");
        ArrayList<AdDataModel> arrayList2 = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000Oo)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (adsCachedModel != null) {
                arrayList2 = adsCachedModel.getCachedAdList();
            }
        }
        if (arrayList2 != null && arrayList2.contains(adDataModel)) {
            arrayList2.remove(adDataModel);
        }
        this.o0000OoO.invoke();
        FullScreenLoadListener fullScreenLoadListener = this.o0000o0;
        if (fullScreenLoadListener != null) {
            fullScreenLoadListener.onAdFailToLoad();
        }
    }

    public final void onAdLoaded(Object obj) {
        InterstitialAd interstitialAd = (InterstitialAd) obj;
        C8255OooO0o0.OooOOO0(interstitialAd, "p0");
        super.onAdLoaded(interstitialAd);
        AdDataModel adDataModel = this.o0000OO0;
        adDataModel.setAdStatus(1);
        adDataModel.setAdLoading(false);
        adDataModel.setMAdInterstitialAd(interstitialAd);
        adDataModel.setLoadedTime(new Date().getTime());
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        String eventName = adDataModel.getEventName();
        String str = "";
        DxDJysLV5r.invoke(eventName == null ? str : eventName, C6281eyd3OXAZgV.LOAD, this.o0000OO, interstitialAd.getAdUnitId(), adDataModel.getOldActName(), interstitialAd.getResponseInfo().getMediationAdapterClassName(), null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId = interstitialAd.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
        adAutoLogger.logAdLoadSuccess(this.o0000Oo0, "Interstitial", adUnitId, this.o0000Oo, System.currentTimeMillis() - this.o0000OOo);
        String eventName2 = adDataModel.getEventName();
        if (eventName2 != null) {
            str = eventName2;
        }
        InterstitialAd mAdInterstitialAd = adDataModel.getMAdInterstitialAd();
        C8255OooO0o0.OooOO0(mAdInterstitialAd);
        Activity activity = this.o0000Oo0;
        C8255OooO0o0.OooOOO0(activity, "activity");
        mAdInterstitialAd.setOnPaidEventListener(new OyIbF7L6XB(str, 19, activity, mAdInterstitialAd));
        adDataModel.setOldActName(this.o0000OO);
        this.o0000OoO.invoke();
        FullScreenLoadListener fullScreenLoadListener = this.o0000o0;
        if (fullScreenLoadListener != null) {
            fullScreenLoadListener.onAdLoad();
        }
    }
}
