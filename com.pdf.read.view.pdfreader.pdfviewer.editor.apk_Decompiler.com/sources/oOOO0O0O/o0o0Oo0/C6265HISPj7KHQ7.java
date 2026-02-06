package oOOO0O0O.o0o0OO0;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function6;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6265HISPj7KHQ7 extends AppOpenAd.AppOpenAdLoadCallback {
    public final /* synthetic */ Context o0000OO;
    public final /* synthetic */ AdDataModel o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ FullScreenLoadListener o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Function0 o0000Oo0;

    public C6265HISPj7KHQ7(AdDataModel adDataModel, Context context, String str, FullScreenLoadListener fullScreenLoadListener, Function0 function0, String str2) {
        this.o0000OO0 = adDataModel;
        this.o0000OO = context;
        this.o0000OOO = str;
        this.o0000OOo = fullScreenLoadListener;
        this.o0000Oo0 = function0;
        this.o0000Oo = str2;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        Object obj;
        C8255OooO0o0.OooOOO0(loadAdError, "loadAdError");
        String str = AppOpenAdManager.TAG + " onAdFailedToLoad: " + loadAdError.getMessage();
        C8255OooO0o0.OooOOO0(str, "message");
        if (C6287DxDJysLV5r.OooO00o()) {
            Log.d("AdLibrary", str);
        }
        Function6 eyd3OXAZgV = C6291HISPj7KHQ7.eyd3OXAZgV();
        AdDataModel adDataModel = this.o0000OO0;
        eyd3OXAZgV.invoke(adDataModel.getEventName(), AppOpenAdManager.FAIL_TO_LOAD, this.o0000OO, this.o0000Oo, null, String.valueOf(loadAdError.getCode()));
        String message = loadAdError.getMessage();
        String valueOf = String.valueOf(loadAdError.getCode());
        AdAutoLogger.INSTANCE.logAdLoadFailure(this.o0000OO, "AppOpen", this.o0000Oo, this.o0000OOO, System.currentTimeMillis() - System.currentTimeMillis(), message, valueOf);
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get(FirebaseAnalytics.Event.APP_OPEN);
        ArrayList<AdDataModel> arrayList2 = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), this.o0000OOO)) {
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
        FullScreenLoadListener fullScreenLoadListener = this.o0000OOo;
        if (fullScreenLoadListener != null) {
            fullScreenLoadListener.onAdFailToLoad();
        }
        this.o0000Oo0.invoke();
    }

    public final void onAdLoaded(Object obj) {
        AppOpenAd appOpenAd = (AppOpenAd) obj;
        C8255OooO0o0.OooOOO0(appOpenAd, "ad");
        AdDataModel adDataModel = this.o0000OO0;
        adDataModel.setMAppOpenAd(appOpenAd);
        adDataModel.setAdLoading(false);
        adDataModel.setLoadedTime(new Date().getTime());
        String str = AppOpenAdManager.TAG + " onAdLoaded.";
        C8255OooO0o0.OooOOO0(str, "message");
        if (C6287DxDJysLV5r.OooO00o()) {
            Log.d("AdLibrary", str);
        }
        C6291HISPj7KHQ7.eyd3OXAZgV().invoke(adDataModel.getEventName(), AppOpenAdManager.LOAD, this.o0000OO, appOpenAd.getAdUnitId(), appOpenAd.getResponseInfo().getMediationAdapterClassName(), null);
        AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
        String adUnitId = appOpenAd.getAdUnitId();
        C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
        adAutoLogger.logAdLoadSuccess(this.o0000OO, "AppOpen", adUnitId, this.o0000OOO, System.currentTimeMillis() - System.currentTimeMillis());
        AppOpenAdManager.INSTANCE.logOpenAdImpressionData(this.o0000OO, adDataModel.getEventName(), appOpenAd);
        FullScreenLoadListener fullScreenLoadListener = this.o0000OOo;
        if (fullScreenLoadListener != null) {
            fullScreenLoadListener.onAdLoad();
        }
        this.o0000Oo0.invoke();
    }
}
