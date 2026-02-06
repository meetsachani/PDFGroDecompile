package oOOO0O0O.o0o0OO0o;

import android.app.Activity;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0O.C6211OooO0o;
import oOOO0O0O.o0o0OO.C6264eyd3OXAZgV;
import oOOO0O0O.o0o0OOO0.C6286Wja3o2vx62;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OOOo.C6291HISPj7KHQ7;
import oOOO0O0O.o0oooo.C7094OooOOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0o0OO0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6280Wja3o2vx62 extends FullScreenContentCallback {
    public final /* synthetic */ AdDataModel o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;
    public final /* synthetic */ String o0000OOO;
    public final /* synthetic */ boolean o0000OOo;
    public final /* synthetic */ String o0000Oo;
    public final /* synthetic */ Activity o0000Oo0;
    public final /* synthetic */ String o0000OoO;
    public final /* synthetic */ Function0 o0000o0;
    public final /* synthetic */ Object o0000o0O;

    public C6280Wja3o2vx62(AdDataModel adDataModel, String str, boolean z, Activity activity, String str2, String str3, C6264eyd3OXAZgV eyd3oxazgv, C6211OooO0o oooO0o) {
        this.o0000OO = adDataModel;
        this.o0000OOO = str;
        this.o0000OOo = z;
        this.o0000Oo0 = activity;
        this.o0000Oo = str2;
        this.o0000OoO = str3;
        this.o0000o0 = eyd3oxazgv;
        this.o0000o0O = oooO0o;
    }

    public final void onAdClicked() {
        String adUnitId;
        ResponseInfo responseInfo;
        String adUnitId2;
        ResponseInfo responseInfo2;
        switch (this.o0000OO0) {
            case 0:
                super.onAdClicked();
                FullScreenShowListener fullScreenShowListener = (FullScreenShowListener) this.o0000o0O;
                if (fullScreenShowListener != null) {
                    fullScreenShowListener.onAdClick();
                }
                Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel = this.o0000OO;
                String eventName = adDataModel.getEventName();
                String str = "";
                if (eventName == null) {
                    eventName = str;
                }
                String HISPj7KHQ7 = C6281eyd3OXAZgV.CLICK;
                InterstitialAd mAdInterstitialAd = adDataModel.getMAdInterstitialAd();
                String adUnitId3 = mAdInterstitialAd != null ? mAdInterstitialAd.getAdUnitId() : null;
                String oldActName = adDataModel.getOldActName();
                InterstitialAd mAdInterstitialAd2 = adDataModel.getMAdInterstitialAd();
                DxDJysLV5r.invoke(eventName, HISPj7KHQ7, this.o0000OOO, adUnitId3, oldActName, (mAdInterstitialAd2 == null || (responseInfo = mAdInterstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
                AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
                InterstitialAd mAdInterstitialAd3 = adDataModel.getMAdInterstitialAd();
                if (!(mAdInterstitialAd3 == null || (adUnitId = mAdInterstitialAd3.getAdUnitId()) == null)) {
                    str = adUnitId;
                }
                adAutoLogger.logAdClick(this.o0000Oo0, "Interstitial", str, this.o0000Oo);
                return;
            default:
                super.onAdClicked();
                Function7 DxDJysLV5r2 = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel2 = this.o0000OO;
                String eventName2 = adDataModel2.getEventName();
                String str2 = "";
                if (eventName2 == null) {
                    eventName2 = str2;
                }
                String Wja3o2vx62 = C6286Wja3o2vx62.CLICK;
                RewardedAd mRewardedAd = adDataModel2.getMRewardedAd();
                String adUnitId4 = mRewardedAd != null ? mRewardedAd.getAdUnitId() : null;
                RewardedAd mRewardedAd2 = adDataModel2.getMRewardedAd();
                DxDJysLV5r2.invoke(eventName2, Wja3o2vx62, this.o0000OOO, adUnitId4, null, (mRewardedAd2 == null || (responseInfo2 = mRewardedAd2.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName(), null);
                AdAutoLogger adAutoLogger2 = AdAutoLogger.INSTANCE;
                RewardedAd mRewardedAd3 = adDataModel2.getMRewardedAd();
                if (!(mRewardedAd3 == null || (adUnitId2 = mRewardedAd3.getAdUnitId()) == null)) {
                    str2 = adUnitId2;
                }
                adAutoLogger2.logAdClick(this.o0000Oo0, AdDebugInfo.TYPE_REWARDED, str2, this.o0000Oo);
                return;
        }
    }

    public final void onAdDismissedFullScreenContent() {
        ResponseInfo responseInfo;
        ResponseInfo responseInfo2;
        switch (this.o0000OO0) {
            case 0:
                super.onAdDismissedFullScreenContent();
                Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel = this.o0000OO;
                String eventName = adDataModel.getEventName();
                if (eventName == null) {
                    eventName = "";
                }
                String str = eventName;
                String Wja3o2vx62 = C6281eyd3OXAZgV.DISMISS;
                InterstitialAd mAdInterstitialAd = adDataModel.getMAdInterstitialAd();
                String adUnitId = mAdInterstitialAd != null ? mAdInterstitialAd.getAdUnitId() : null;
                String oldActName = adDataModel.getOldActName();
                InterstitialAd mAdInterstitialAd2 = adDataModel.getMAdInterstitialAd();
                DxDJysLV5r.invoke(str, Wja3o2vx62, this.o0000OOO, adUnitId, oldActName, (mAdInterstitialAd2 == null || (responseInfo = mAdInterstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
                C6291HISPj7KHQ7.SJowARcXwM(true);
                this.o0000o0.invoke();
                if (this.o0000OOo) {
                    C6281eyd3OXAZgV eyd3oxazgv = C6281eyd3OXAZgV.HISPj7KHQ7;
                    String str2 = this.o0000OoO;
                    Activity activity = this.o0000Oo0;
                    String str3 = this.o0000OOO;
                    String str4 = this.o0000Oo;
                    C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(17);
                    eyd3oxazgv.getClass();
                    C6281eyd3OXAZgV.SJowARcXwM(activity, str3, str4, str2, oooo0o0, (FullScreenLoadListener) null);
                }
                FullScreenShowListener fullScreenShowListener = (FullScreenShowListener) this.o0000o0O;
                if (fullScreenShowListener != null) {
                    fullScreenShowListener.onAdDismissed();
                    return;
                }
                return;
            default:
                super.onAdDismissedFullScreenContent();
                C6291HISPj7KHQ7.SJowARcXwM(true);
                Function7 DxDJysLV5r2 = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel2 = this.o0000OO;
                String eventName2 = adDataModel2.getEventName();
                if (eventName2 == null) {
                    eventName2 = "";
                }
                String eyd3OXAZgV = C6286Wja3o2vx62.DISMISS;
                RewardedAd mRewardedAd = adDataModel2.getMRewardedAd();
                String adUnitId2 = mRewardedAd != null ? mRewardedAd.getAdUnitId() : null;
                RewardedAd mRewardedAd2 = adDataModel2.getMRewardedAd();
                DxDJysLV5r2.invoke(eventName2, eyd3OXAZgV, this.o0000OOO, adUnitId2, null, (mRewardedAd2 == null || (responseInfo2 = mRewardedAd2.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName(), null);
                if (this.o0000OOo) {
                    C6286Wja3o2vx62.OooO0O0(this.o0000Oo0, this.o0000OOO, this.o0000Oo, this.o0000OoO, new C2490Oooo0o0(20), (FullScreenLoadListener) null);
                }
                this.o0000o0.invoke();
                boolean OyIbF7L6XB = C6286Wja3o2vx62.wantToGiveRewardAfterFullAdViewed;
                C6211OooO0o oooO0o = (C6211OooO0o) this.o0000o0O;
                if (!OyIbF7L6XB) {
                    ((C7094OooOOo0) oooO0o).onAdDismissed();
                } else {
                    ((C7094OooOOo0) oooO0o).o0000OO0.invoke(4);
                }
                C6286Wja3o2vx62.wantToGiveRewardAfterFullAdViewed = true;
                return;
        }
    }

    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        String adUnitId;
        ResponseInfo responseInfo;
        String adUnitId2;
        ResponseInfo responseInfo2;
        Object obj = this.o0000o0O;
        boolean z = this.o0000OOo;
        Function0 function0 = this.o0000o0;
        String str = null;
        AdDataModel adDataModel = this.o0000OO;
        int i = this.o0000OO0;
        C8255OooO0o0.OooOOO0(adError, "p0");
        switch (i) {
            case 0:
                super.onAdFailedToShowFullScreenContent(adError);
                adDataModel.setAdStatus(4);
                Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
                String eventName = adDataModel.getEventName();
                String str2 = eventName == null ? "" : eventName;
                String DxDJysLV5r2 = C6281eyd3OXAZgV.FAIL_TO_SHOW;
                InterstitialAd mAdInterstitialAd = adDataModel.getMAdInterstitialAd();
                String adUnitId3 = mAdInterstitialAd != null ? mAdInterstitialAd.getAdUnitId() : null;
                String oldActName = adDataModel.getOldActName();
                InterstitialAd mAdInterstitialAd2 = adDataModel.getMAdInterstitialAd();
                if (!(mAdInterstitialAd2 == null || (responseInfo = mAdInterstitialAd2.getResponseInfo()) == null)) {
                    str = responseInfo.getMediationAdapterClassName();
                }
                DxDJysLV5r.invoke(str2, DxDJysLV5r2, this.o0000OOO, adUnitId3, oldActName, str, String.valueOf(adError.getCode()));
                AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
                InterstitialAd mAdInterstitialAd3 = adDataModel.getMAdInterstitialAd();
                adAutoLogger.logAdShowFailure(this.o0000Oo0, "Interstitial", (mAdInterstitialAd3 == null || (adUnitId = mAdInterstitialAd3.getAdUnitId()) == null) ? "" : adUnitId, this.o0000Oo, 0, C0810OooO0o.OooO0o("Failed to show: ", adError.getMessage()), String.valueOf(adError.getCode()));
                C6291HISPj7KHQ7.SJowARcXwM(true);
                if (z) {
                    C6281eyd3OXAZgV.SJowARcXwM(this.o0000Oo0, this.o0000OOO, this.o0000Oo, this.o0000OoO, new C2490Oooo0o0(18), (FullScreenLoadListener) null);
                }
                function0.invoke();
                FullScreenShowListener fullScreenShowListener = (FullScreenShowListener) obj;
                if (fullScreenShowListener != null) {
                    fullScreenShowListener.onAdFailToShow();
                    return;
                }
                return;
            default:
                super.onAdFailedToShowFullScreenContent(adError);
                Function7 DxDJysLV5r3 = C6287DxDJysLV5r.DxDJysLV5r();
                String eventName2 = adDataModel.getEventName();
                String str3 = eventName2 == null ? "" : eventName2;
                String BsUTWEAMAI = C6286Wja3o2vx62.FAIL_TO_SHOW;
                RewardedAd mRewardedAd = adDataModel.getMRewardedAd();
                String adUnitId4 = mRewardedAd != null ? mRewardedAd.getAdUnitId() : null;
                RewardedAd mRewardedAd2 = adDataModel.getMRewardedAd();
                if (!(mRewardedAd2 == null || (responseInfo2 = mRewardedAd2.getResponseInfo()) == null)) {
                    str = responseInfo2.getMediationAdapterClassName();
                }
                DxDJysLV5r3.invoke(str3, BsUTWEAMAI, this.o0000OOO, adUnitId4, null, str, String.valueOf(adError.getCode()));
                AdAutoLogger adAutoLogger2 = AdAutoLogger.INSTANCE;
                RewardedAd mRewardedAd3 = adDataModel.getMRewardedAd();
                adAutoLogger2.logAdShowFailure(this.o0000Oo0, AdDebugInfo.TYPE_REWARDED, (mRewardedAd3 == null || (adUnitId2 = mRewardedAd3.getAdUnitId()) == null) ? "" : adUnitId2, this.o0000Oo, 0, C0810OooO0o.OooO0o("Failed to show: ", adError.getMessage()), String.valueOf(adError.getCode()));
                C6291HISPj7KHQ7.SJowARcXwM(true);
                function0.invoke();
                if (z) {
                    C6286Wja3o2vx62.OooO0O0(this.o0000Oo0, this.o0000OOO, this.o0000Oo, this.o0000OoO, new C2490Oooo0o0(21), (FullScreenLoadListener) null);
                }
                ((C7094OooOOo0) ((C6211OooO0o) obj)).onAdFailToShow();
                return;
        }
    }

    public final void onAdImpression() {
        String adUnitId;
        ResponseInfo responseInfo;
        String adUnitId2;
        ResponseInfo responseInfo2;
        switch (this.o0000OO0) {
            case 0:
                super.onAdImpression();
                Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel = this.o0000OO;
                String eventName = adDataModel.getEventName();
                if (eventName == null) {
                    eventName = "";
                }
                String BsUTWEAMAI = C6281eyd3OXAZgV.IMPRESSION;
                InterstitialAd mAdInterstitialAd = adDataModel.getMAdInterstitialAd();
                String adUnitId3 = mAdInterstitialAd != null ? mAdInterstitialAd.getAdUnitId() : null;
                String oldActName = adDataModel.getOldActName();
                InterstitialAd mAdInterstitialAd2 = adDataModel.getMAdInterstitialAd();
                DxDJysLV5r.invoke(eventName, BsUTWEAMAI, this.o0000OOO, adUnitId3, oldActName, (mAdInterstitialAd2 == null || (responseInfo = mAdInterstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
                AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
                InterstitialAd mAdInterstitialAd3 = adDataModel.getMAdInterstitialAd();
                AdAutoLogger.logAdEventAuto$default(adAutoLogger, "Interstitial", (mAdInterstitialAd3 == null || (adUnitId = mAdInterstitialAd3.getAdUnitId()) == null) ? "" : adUnitId, this.o0000Oo, "Impression", this.o0000Oo0, 0, 0, (String) null, 224, (Object) null);
                FullScreenShowListener fullScreenShowListener = (FullScreenShowListener) this.o0000o0O;
                if (fullScreenShowListener != null) {
                    fullScreenShowListener.onAdImpression();
                    return;
                }
                return;
            default:
                super.onAdImpression();
                Function7 DxDJysLV5r2 = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel2 = this.o0000OO;
                String eventName2 = adDataModel2.getEventName();
                if (eventName2 == null) {
                    eventName2 = "";
                }
                String R7N8DF4OVS = C6286Wja3o2vx62.IMPRESSION;
                RewardedAd mRewardedAd = adDataModel2.getMRewardedAd();
                String adUnitId4 = mRewardedAd != null ? mRewardedAd.getAdUnitId() : null;
                RewardedAd mRewardedAd2 = adDataModel2.getMRewardedAd();
                DxDJysLV5r2.invoke(eventName2, R7N8DF4OVS, this.o0000OOO, adUnitId4, null, (mRewardedAd2 == null || (responseInfo2 = mRewardedAd2.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName(), null);
                AdAutoLogger adAutoLogger2 = AdAutoLogger.INSTANCE;
                RewardedAd mRewardedAd3 = adDataModel2.getMRewardedAd();
                AdAutoLogger.logAdEventAuto$default(adAutoLogger2, AdDebugInfo.TYPE_REWARDED, (mRewardedAd3 == null || (adUnitId2 = mRewardedAd3.getAdUnitId()) == null) ? "" : adUnitId2, this.o0000Oo, "Impression", this.o0000Oo0, 0, 0, (String) null, 224, (Object) null);
                return;
        }
    }

    public final void onAdShowedFullScreenContent() {
        String adUnitId;
        ResponseInfo responseInfo;
        String adUnitId2;
        ResponseInfo responseInfo2;
        switch (this.o0000OO0) {
            case 0:
                super.onAdShowedFullScreenContent();
                C6291HISPj7KHQ7.SJowARcXwM(false);
                FullScreenShowListener fullScreenShowListener = (FullScreenShowListener) this.o0000o0O;
                if (fullScreenShowListener != null) {
                    fullScreenShowListener.onAdShow();
                }
                AdDataModel adDataModel = this.o0000OO;
                adDataModel.setAdStatus(3);
                Function7 DxDJysLV5r = C6287DxDJysLV5r.DxDJysLV5r();
                String eventName = adDataModel.getEventName();
                String str = "";
                String str2 = eventName == null ? str : eventName;
                String cWbN6pumKk = C6281eyd3OXAZgV.SHOW;
                InterstitialAd mAdInterstitialAd = adDataModel.getMAdInterstitialAd();
                String adUnitId3 = mAdInterstitialAd != null ? mAdInterstitialAd.getAdUnitId() : null;
                String oldActName = adDataModel.getOldActName();
                InterstitialAd mAdInterstitialAd2 = adDataModel.getMAdInterstitialAd();
                DxDJysLV5r.invoke(str2, cWbN6pumKk, this.o0000OOO, adUnitId3, oldActName, (mAdInterstitialAd2 == null || (responseInfo = mAdInterstitialAd2.getResponseInfo()) == null) ? null : responseInfo.getMediationAdapterClassName(), null);
                AdAutoLogger adAutoLogger = AdAutoLogger.INSTANCE;
                InterstitialAd mAdInterstitialAd3 = adDataModel.getMAdInterstitialAd();
                if (!(mAdInterstitialAd3 == null || (adUnitId = mAdInterstitialAd3.getAdUnitId()) == null)) {
                    str = adUnitId;
                }
                adAutoLogger.logAdShow(this.o0000Oo0, "Interstitial", str, this.o0000Oo);
                return;
            default:
                super.onAdShowedFullScreenContent();
                C6291HISPj7KHQ7.SJowARcXwM(false);
                Function7 DxDJysLV5r2 = C6287DxDJysLV5r.DxDJysLV5r();
                AdDataModel adDataModel2 = this.o0000OO;
                String eventName2 = adDataModel2.getEventName();
                String str3 = "";
                if (eventName2 == null) {
                    eventName2 = str3;
                }
                String SJowARcXwM = C6286Wja3o2vx62.SHOW;
                RewardedAd mRewardedAd = adDataModel2.getMRewardedAd();
                String adUnitId4 = mRewardedAd != null ? mRewardedAd.getAdUnitId() : null;
                RewardedAd mRewardedAd2 = adDataModel2.getMRewardedAd();
                DxDJysLV5r2.invoke(eventName2, SJowARcXwM, this.o0000OOO, adUnitId4, null, (mRewardedAd2 == null || (responseInfo2 = mRewardedAd2.getResponseInfo()) == null) ? null : responseInfo2.getMediationAdapterClassName(), null);
                AdAutoLogger adAutoLogger2 = AdAutoLogger.INSTANCE;
                RewardedAd mRewardedAd3 = adDataModel2.getMRewardedAd();
                if (!(mRewardedAd3 == null || (adUnitId2 = mRewardedAd3.getAdUnitId()) == null)) {
                    str3 = adUnitId2;
                }
                adAutoLogger2.logAdShow(this.o0000Oo0, AdDebugInfo.TYPE_REWARDED, str3, this.o0000Oo);
                return;
        }
    }

    public C6280Wja3o2vx62(FullScreenShowListener fullScreenShowListener, AdDataModel adDataModel, String str, Activity activity, String str2, C6264eyd3OXAZgV eyd3oxazgv, boolean z, String str3) {
        this.o0000o0O = fullScreenShowListener;
        this.o0000OO = adDataModel;
        this.o0000OOO = str;
        this.o0000Oo0 = activity;
        this.o0000Oo = str2;
        this.o0000o0 = eyd3oxazgv;
        this.o0000OOo = z;
        this.o0000OoO = str3;
    }
}
