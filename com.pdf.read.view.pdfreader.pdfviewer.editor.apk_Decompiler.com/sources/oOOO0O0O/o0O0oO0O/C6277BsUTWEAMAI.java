package oOOO0O0O.o0o0OO0o;

import android.app.Activity;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.grow.common.utilities.ads.FullScreenLoadListener;
import com.grow.common.utilities.ads.FullScreenShowListener;
import com.grow.common.utilities.ads.all_ads.interstitial.InterstitialAdDataModel;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o0o0OO0.C6266Wja3o2vx62;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0o0OO0o.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6277BsUTWEAMAI {
    @NotNull
    private static String ADS_INTERSTITIAL = "ads_inter";
    /* access modifiers changed from: private */
    @NotNull
    public static String CLICK = "f_click";
    /* access modifiers changed from: private */
    @NotNull
    public static String DISMISS = "f_dismiss";
    /* access modifiers changed from: private */
    @NotNull
    public static String FAIL_TO_LOAD = "f_ftl";
    /* access modifiers changed from: private */
    @NotNull
    public static String FAIL_TO_SHOW = "f_fts";
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static String IMPRESSION = "f_impr";
    /* access modifiers changed from: private */
    @NotNull
    public static String LOAD = "f_load";
    @NotNull
    private static String REQUEST = "f_request";
    /* access modifiers changed from: private */
    @NotNull
    public static String SHOW = "f_show";
    private static String TAG = C6277BsUTWEAMAI.class.getSimpleName();
    /* access modifiers changed from: private */
    @NotNull
    public static Map<String, InterstitialAdDataModel> interstitialAdMap = new LinkedHashMap();

    public static void OooO00o(Activity activity, String str, String str2, String str3, FullScreenLoadListener fullScreenLoadListener) {
        Activity activity2 = activity;
        String str4 = str2;
        String str5 = str3;
        C8255OooO0o0.OooOOO0(activity2, "<this>");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str4, "adFrom");
        if (interstitialAdMap.get(str4) == null) {
            interstitialAdMap.put(str4, new InterstitialAdDataModel((String) null, 1, (C8263OyIbF7L6XB) null));
        }
        InterstitialAdDataModel interstitialAdDataModel = interstitialAdMap.get(str4);
        if (interstitialAdDataModel == null) {
            if (fullScreenLoadListener != null) {
                fullScreenLoadListener.onAdException();
            }
        } else if (!interstitialAdDataModel.isAdLoading() && interstitialAdDataModel.getMAdInterstitialAd() == null) {
            interstitialAdDataModel.setAdLoading(true);
            interstitialAdDataModel.setAdStatus(0);
            interstitialAdDataModel.setOldActName((String) null);
            String str6 = ADS_INTERSTITIAL;
            interstitialAdDataModel.setEventName(str6 + "_" + str4);
            if (str5 != null && !OooOO0.o0000Ooo(str3)) {
                C6287DxDJysLV5r.DxDJysLV5r().invoke(interstitialAdDataModel.getEventName(), REQUEST, str, str3, interstitialAdDataModel.getOldActName(), null, null);
                AdRequest build = new AdRequest.Builder().build();
                C8255OooO0o0.OooOO0o(build, "build(...)");
                InterstitialAd.load(activity2, str5, build, new C6278DxDJysLV5r(interstitialAdDataModel, str, str3, fullScreenLoadListener, activity));
            } else if (fullScreenLoadListener != null) {
                fullScreenLoadListener.onAdNoIDFound();
            }
        }
    }

    public static void OooO0O0(Activity activity, String str, String str2, boolean z, FullScreenShowListener fullScreenShowListener) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "adFrom");
        InterstitialAdDataModel interstitialAdDataModel = interstitialAdMap.get(str);
        if (interstitialAdDataModel != null) {
            InterstitialAd mAdInterstitialAd = interstitialAdDataModel.getMAdInterstitialAd();
            if (mAdInterstitialAd != null && !interstitialAdDataModel.isAdLoading() && interstitialAdDataModel.isAdStatus() == 1) {
                String adUnitId = mAdInterstitialAd.getAdUnitId();
                C8255OooO0o0.OooOO0o(adUnitId, "getAdUnitId(...)");
                mAdInterstitialAd.setFullScreenContentCallback(new C6266Wja3o2vx62(interstitialAdDataModel, str, z, str2, activity, adUnitId, fullScreenShowListener));
                mAdInterstitialAd.show(activity);
            } else if (fullScreenShowListener != null) {
                fullScreenShowListener.onAdFailToShow();
            }
        } else if (fullScreenShowListener != null) {
            fullScreenShowListener.onAdFailToShow();
        }
    }

    public static boolean OyIbF7L6XB(String str) {
        C8255OooO0o0.OooOOO0(str, "adFrom");
        InterstitialAdDataModel interstitialAdDataModel = interstitialAdMap.get(str);
        return (interstitialAdDataModel != null ? interstitialAdDataModel.getMAdInterstitialAd() : null) != null;
    }
}
