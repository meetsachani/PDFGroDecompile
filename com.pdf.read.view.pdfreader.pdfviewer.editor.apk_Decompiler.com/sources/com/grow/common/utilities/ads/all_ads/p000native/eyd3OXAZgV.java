package com.grow.common.utilities.ads.all_ads.p000native;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.firebase.messaging.Constants;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o0o0OO.C6256HISPj7KHQ7;
import oOOO0O0O.o0o0OO.C6257OooO00o;
import oOOO0O0O.o0o0OO.C6259OyIbF7L6XB;
import oOOO0O0O.o0o0OO.C6263cWbN6pumKk;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.grow.common.utilities.ads.all_ads.native.eyd3OXAZgV  reason: invalid package */
public abstract class eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static Map<String, AdDataModel> preloadedNativeAdMap = new LinkedHashMap();

    public static void BsUTWEAMAI(Context context, String str, boolean z, AdDataModel adDataModel, int i, String str2, Pair pair, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener, boolean z2) {
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        AdDataModel adDataModel2;
        AdDataModel adDataModel3 = adDataModel;
        int i2 = i;
        String str11 = str2;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        if ((adDataModel3 != null ? adDataModel.getMNativeAd() : null) == null) {
            if (adDataModel3 != null) {
                adDataModel3.setMNativeAd((!preloadedNativeAdMap.containsKey(str11) || (adDataModel2 = preloadedNativeAdMap.get(str11)) == null) ? null : adDataModel2.getMNativeAd());
            }
            String OooO0o = (C8255OooO0o0.OooO0o(str11, context.getResources().getString(R.string.ADLIB_CONST_NONE)) || C8255OooO0o0.OooO0o(str11, context.getResources().getString(R.string.ADLIB_CONST_APP))) ? "ads_native" : C0810OooO0o.OooO0o("ads_native_", str11);
            if (z2) {
                str3 = (String) pair.getFirst();
                str4 = "f_request";
                str5 = "f_ftl";
                str6 = "f_load";
                str7 = "f_open";
                str8 = "f_close";
                str9 = "f_impr";
                str10 = "f_click";
            } else {
                str3 = (String) pair.getSecond();
                str4 = "b_request";
                str5 = "b_ftl";
                str6 = "b_load";
                str7 = "b_open";
                str8 = "b_close";
                str9 = "b_impr";
                str10 = "b_click";
            }
            String str12 = str4;
            String str13 = str5;
            String str14 = str6;
            String str15 = str7;
            String str16 = str8;
            String str17 = str9;
            String str18 = str10;
            String str19 = str3;
            if (str19 == null || str19.length() == 0) {
                if (commonAdModelListener2 != null) {
                    commonAdModelListener2.onFailedData(adDataModel3, i2);
                }
                if (nativeAdListener != null) {
                    nativeAdListener.onAdNoIDFound();
                    return;
                }
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            C6287DxDJysLV5r.DxDJysLV5r().invoke(OooO0o, str12, str, str19, adDataModel3 != null ? adDataModel.getOldActName() : null, null, null);
            AdAutoLogger.INSTANCE.logAdLoadStart(context, AdDebugInfo.TYPE_NATIVE, str19, str2, i);
            SingleNativeAdsAllLoader$loadNativeAdInList$1 singleNativeAdsAllLoader$loadNativeAdInList$1 = r0;
            String str20 = OooO0o;
            C8577R7N8DF4OVS HISPj7KHQ72 = C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62());
            SingleNativeAdsAllLoader$loadNativeAdInList$1 singleNativeAdsAllLoader$loadNativeAdInList$12 = new SingleNativeAdsAllLoader$loadNativeAdInList$1(context, str19, adDataModel, str, str2, commonAdModelListener, i, currentTimeMillis, nativeAdListener, str20, str13, z, z2, pair, str18, str14, str16, str15, str17, (C9872eyd3OXAZgV<? super SingleNativeAdsAllLoader$loadNativeAdInList$1>) null);
            HISPj7KHQ7.SJowARcXwM(HISPj7KHQ72, (C9869SJowARcXwM) null, (CoroutineStart) null, singleNativeAdsAllLoader$loadNativeAdInList$1, 3);
            return;
        }
        if (commonAdModelListener2 != null) {
            commonAdModelListener2.onLoadData(adDataModel3, i2);
        }
        if (nativeAdListener != null) {
            nativeAdListener.onAdLoad();
        }
    }

    public static void DxDJysLV5r(Context context, String str, boolean z, boolean z2, boolean z3, boolean z4, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, String str2, Pair pair2, boolean z5, NativeAdListener nativeAdListener) {
        Context context2 = context;
        FrameLayout frameLayout2 = frameLayout;
        ViewGroup viewGroup2 = viewGroup;
        String str3 = str2;
        NativeAdListener nativeAdListener2 = nativeAdListener;
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(frameLayout2, "nativeAdFrameLayout");
        C8255OooO0o0.OooOOO0(viewGroup2, "customAdditionalAdView");
        C8255OooO0o0.OooOOO0(str3, "keyForAdIDFromNativeAdIdModelMap");
        C8255OooO0o0.OooOOO0(pair2, "adUnitId");
        C6256HISPj7KHQ7 hISPj7KHQ7 = new C6256HISPj7KHQ7(context2, viewGroup2, z2);
        frameLayout2.setVisibility(0);
        frameLayout.removeAllViews();
        frameLayout2.addView(hISPj7KHQ7.HISPj7KHQ7());
        hISPj7KHQ7.DxDJysLV5r();
        C6259OyIbF7L6XB oyIbF7L6XB = new C6259OyIbF7L6XB(hISPj7KHQ7, nativeAdListener, frameLayout2, context, pair, 0);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        T adDataModel = preloadedNativeAdMap.containsKey(str3) ? (AdDataModel) preloadedNativeAdMap.get(str3) : new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null);
        ref$ObjectRef.element = adDataModel;
        T t = adDataModel;
        C6257OooO00o oooO00o = new C6257OooO00o(context, str, z, ref$ObjectRef, str2, pair2, oyIbF7L6XB, nativeAdListener);
        if (!z3) {
            if ((t != null ? t.getMNativeAd() : null) == null) {
                oooO00o.invoke();
            } else if (Wja3o2vx62.OooooO0(((AdDataModel) ref$ObjectRef.element).getLoadedTime())) {
                oyIbF7L6XB.invoke(ref$ObjectRef.element);
            } else {
                preloadedNativeAdMap.remove(str3);
                ref$ObjectRef.element = new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null);
                oooO00o.invoke();
            }
        } else if (preloadedNativeAdMap.get(str3) != null) {
            AdDataModel adDataModel2 = preloadedNativeAdMap.get(str3);
            if (Wja3o2vx62.OooooO0(adDataModel2 != null ? adDataModel2.getLoadedTime() : 0)) {
                oyIbF7L6XB.invoke(preloadedNativeAdMap.get(str3));
                return;
            }
            preloadedNativeAdMap.remove(str3);
            if (!z5) {
                R7N8DF4OVS(context, str, z, str2, pair2, z4, new C6263cWbN6pumKk(oyIbF7L6XB, str3, nativeAdListener2));
                Unit unit = Unit.INSTANCE;
            } else if (nativeAdListener2 != null) {
                nativeAdListener.onAdFailToLoad();
            }
        } else if (!z5) {
            oooO00o.invoke();
        } else if (nativeAdListener2 != null) {
            nativeAdListener.onAdFailToLoad();
        }
    }

    public static Unit HISPj7KHQ7(String str, boolean z) {
        Map<String, AdDataModel> map = preloadedNativeAdMap;
        AdDataModel adDataModel = new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null);
        adDataModel.setWantToDestroyObjectAfterImpression(z);
        map.put(str, adDataModel);
        return Unit.INSTANCE;
    }

    public static void R7N8DF4OVS(Context context, String str, boolean z, String str2, Pair pair, boolean z2, NativeAdListener nativeAdListener) {
        String str3 = str2;
        boolean z3 = z2;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        String str4 = str;
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromNativeAdIdModelMap");
        Pair pair2 = pair;
        C8255OooO0o0.OooOOO0(pair, "adUnitId");
        AdDataModel adDataModel = preloadedNativeAdMap.get(str2);
        if (adDataModel == null) {
            HISPj7KHQ7(str2, z2);
        } else if (!Wja3o2vx62.OooooO0(adDataModel.getLoadedTime())) {
            preloadedNativeAdMap.remove(str2);
            HISPj7KHQ7(str2, z2);
        }
        BsUTWEAMAI(context, str, z, preloadedNativeAdMap.get(str2), -1, str2, pair, (CommonAdModelListener) null, nativeAdListener, true);
    }

    public static void cWbN6pumKk(String str) {
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        if (preloadedNativeAdMap.containsKey(str)) {
            AdDataModel adDataModel = preloadedNativeAdMap.get(str);
            if (adDataModel != null) {
                adDataModel.setMNativeAd((NativeAd) null);
            }
            preloadedNativeAdMap.remove(str);
        }
    }

    public static boolean eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, Constants.MessagePayloadKeys.FROM);
        AdDataModel adDataModel = preloadedNativeAdMap.get(str);
        return (adDataModel != null ? adDataModel.getMNativeAd() : null) != null;
    }
}
