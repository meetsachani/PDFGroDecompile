package oOOO0O0O.o0o0OO0o;

import android.app.Activity;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.o0o00OOO.C4784OyIbF7L6XB;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6278DxDJysLV5r extends InterstitialAdLoadCallback {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ InterstitialAdDataModel o0000OO0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ FullScreenLoadListener o0000OOo;
    public final /* synthetic */ Activity o0000Oo0;

    public C6278DxDJysLV5r(InterstitialAdDataModel interstitialAdDataModel, String str, String str2, FullScreenLoadListener fullScreenLoadListener, Activity activity) {
        this.o0000OO0 = interstitialAdDataModel;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = fullScreenLoadListener;
        this.o0000Oo0 = activity;
    }

    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        C8255OooO0o0.OooOOO0(loadAdError, "p0");
        super.onAdFailedToLoad(loadAdError);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        InterstitialAdDataModel interstitialAdDataModel = this.o0000OO0;
        String eventName = interstitialAdDataModel.getEventName();
        String eyd3OXAZgV = C6277BsUTWEAMAI.FAIL_TO_LOAD;
        String oldActName = interstitialAdDataModel.getOldActName();
        String valueOf = String.valueOf(loadAdError.getCode());
        DxDJysLV5r.invoke(eventName, eyd3OXAZgV, this.o0000OO, this.o0000OOO, oldActName, null, valueOf);
        interstitialAdDataModel.setAdStatus(2);
        interstitialAdDataModel.setAdLoading(false);
        interstitialAdDataModel.setMAdInterstitialAd((InterstitialAd) null);
        FullScreenLoadListener fullScreenLoadListener = this.o0000OOo;
        if (fullScreenLoadListener != null) {
            fullScreenLoadListener.onAdFailToLoad();
        }
    }

    public final void onAdLoaded(Object obj) {
        InterstitialAd interstitialAd = (InterstitialAd) obj;
        C8255OooO0o0.OooOOO0(interstitialAd, "p0");
        super.onAdLoaded(interstitialAd);
        Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
        InterstitialAdDataModel interstitialAdDataModel = this.o0000OO0;
        DxDJysLV5r.invoke(interstitialAdDataModel.getEventName(), C6277BsUTWEAMAI.LOAD, this.o0000OO, interstitialAd.getAdUnitId(), interstitialAdDataModel.getOldActName(), interstitialAd.getResponseInfo().getMediationAdapterClassName(), null);
        interstitialAdDataModel.setAdStatus(1);
        interstitialAdDataModel.setAdLoading(false);
        interstitialAdDataModel.setMAdInterstitialAd(interstitialAd);
        InterstitialAd mAdInterstitialAd = interstitialAdDataModel.getMAdInterstitialAd();
        if (mAdInterstitialAd != null) {
            mAdInterstitialAd.setOnPaidEventListener(new C4784OyIbF7L6XB(6, interstitialAdDataModel, this.o0000Oo0));
        }
        FullScreenLoadListener fullScreenLoadListener = this.o0000OOo;
        if (fullScreenLoadListener != null) {
            fullScreenLoadListener.onAdLoad();
        }
        interstitialAdDataModel.setOldActName(this.o0000OO);
    }
}
