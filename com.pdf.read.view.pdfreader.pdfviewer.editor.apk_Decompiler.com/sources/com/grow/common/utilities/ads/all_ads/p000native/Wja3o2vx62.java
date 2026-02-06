package com.grow.common.utilities.ads.all_ads.p000native;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.ads.nativead.AdChoicesView;
import com.google.android.gms.ads.nativead.MediaView;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdView;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import com.grow.common.utilities.debug.auto.AdAutoLogger;
import com.grow.common.utilities.debug.model.AdDebugInfo;
import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0OO.C6255DxDJysLV5r;
import oOOO0O0O.o0o0OO.C6262Wja3o2vx62;
import oOOO0O0O.o0o0OO.C6263cWbN6pumKk;
import oOOO0O0O.o0o0OO.C6264eyd3OXAZgV;
import oOOO0O0O.o0o0OOOO.C6287DxDJysLV5r;
import oOOO0O0O.o0o0OoO0.BsUTWEAMAI;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: com.grow.common.utilities.ads.all_ads.native.Wja3o2vx62  reason: invalid package */
public abstract class Wja3o2vx62 {
    public static void BsUTWEAMAI(Context context, NativeAd nativeAd, String str, String str2, NativeAdView nativeAdView, Pair pair) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        if (nativeAdView != null) {
            if (str.length() > 0) {
                AdAutoLogger.INSTANCE.logAdShow(context, AdDebugInfo.TYPE_NATIVE, str, str2);
            }
            if (!(nativeAd.getHeadline() == null || (textView4 = (TextView) nativeAdView.getHeadlineView()) == null)) {
                textView4.setText(nativeAd.getHeadline());
            }
            if (!(nativeAd.getStore() == null || (textView3 = (TextView) nativeAdView.getStoreView()) == null)) {
                textView3.setText(nativeAd.getStore());
            }
            if (!(nativeAd.getCallToAction() == null || (textView2 = (TextView) nativeAdView.getCallToActionView()) == null)) {
                textView2.setText(nativeAd.getCallToAction());
            }
            if (!(nativeAd.getBody() == null || (textView = (TextView) nativeAdView.getBodyView()) == null)) {
                textView.setText(nativeAd.getBody());
            }
            if (nativeAd.getStarRating() == null) {
                View starRatingView = nativeAdView.getStarRatingView();
                if (starRatingView != null) {
                    starRatingView.setVisibility(8);
                }
            } else {
                TextView textView5 = (TextView) nativeAdView.getStarRatingView();
                if (textView5 != null) {
                    textView5.setText(context.getResources().getString(R.string.ads_lib_rate, new Object[]{String.valueOf(nativeAd.getStarRating())}));
                }
                View starRatingView2 = nativeAdView.getStarRatingView();
                if (starRatingView2 != null) {
                    starRatingView2.setVisibility(0);
                }
            }
            if (nativeAd.getPrice() == null) {
                View priceView = nativeAdView.getPriceView();
                if (priceView != null) {
                    priceView.setVisibility(8);
                }
            } else {
                TextView textView6 = (TextView) nativeAdView.getPriceView();
                if (textView6 != null) {
                    textView6.setText(nativeAd.getPrice());
                }
                View priceView2 = nativeAdView.getPriceView();
                if (priceView2 != null) {
                    priceView2.setVisibility(0);
                }
            }
            NativeAd.Image icon = nativeAd.getIcon();
            if (icon == null) {
                if (C6287DxDJysLV5r.OooO00o()) {
                    Log.w("AdLibrary", "populateNativeAdView:  icon is null");
                }
                View iconView = nativeAdView.getIconView();
                if (iconView != null) {
                    iconView.setVisibility(4);
                }
            } else {
                String str3 = "populateNativeAdView:  icon is not null " + icon;
                C8255OooO0o0.OooOOO0(str3, "message");
                if (C6287DxDJysLV5r.OooO00o()) {
                    Log.w("AdLibrary", str3);
                }
                ImageView imageView = (ImageView) nativeAdView.getIconView();
                if (imageView != null) {
                    imageView.setImageDrawable(icon.getDrawable());
                }
                ImageView imageView2 = (ImageView) nativeAdView.getIconView();
                if (imageView2 != null) {
                    imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                }
                View iconView2 = nativeAdView.getIconView();
                if (iconView2 != null) {
                    iconView2.setVisibility(0);
                }
            }
            if (nativeAd.getAdvertiser() == null) {
                View advertiserView = nativeAdView.getAdvertiserView();
                if (advertiserView != null) {
                    advertiserView.setVisibility(4);
                }
            } else {
                TextView textView7 = (TextView) nativeAdView.getAdvertiserView();
                if (textView7 != null) {
                    textView7.setText(nativeAd.getAdvertiser());
                }
                View advertiserView2 = nativeAdView.getAdvertiserView();
                if (advertiserView2 != null) {
                    advertiserView2.setVisibility(0);
                }
            }
            if (nativeAdView.getMediaView() != null) {
                MediaView mediaView = nativeAdView.getMediaView();
                if (mediaView != null) {
                    mediaView.setImageScaleType(ImageView.ScaleType.FIT_CENTER);
                }
                MediaView mediaView2 = nativeAdView.getMediaView();
                if (mediaView2 != null) {
                    mediaView2.setVisibility(0);
                }
            }
            if (nativeAd.getAdChoicesInfo() != null) {
                nativeAdView.setAdChoicesView(new AdChoicesView(context));
            }
            nativeAdView.setNativeAd(nativeAd);
            if (pair != null) {
                int i = -2;
                int intValue = ((Number) pair.getFirst()).intValue() == -1 ? -2 : ((Number) pair.getFirst()).intValue() == -2 ? -1 : ((Number) pair.getFirst()).intValue();
                if (((Number) pair.getSecond()).intValue() != -1) {
                    i = ((Number) pair.getSecond()).intValue() == -2 ? -1 : ((Number) pair.getSecond()).intValue();
                }
                nativeAdView.setLayoutParams(new FrameLayout.LayoutParams(intValue, i));
            }
        }
    }

    public static void DxDJysLV5r(Context context, String str, String str2, AdDataModel adDataModel, int i, String str3, Function0 function0, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener) {
        String currentActName;
        AdDataModel adDataModel2 = adDataModel;
        int i2 = i;
        String str4 = str3;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        Object systemService = context.getSystemService("connectivity");
        C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0))) {
            if ((adDataModel2 != null ? adDataModel.getMNativeAd() : null) == null) {
                String OooO0o = (C8255OooO0o0.OooO0o(str4, context.getResources().getString(R.string.ADLIB_CONST_NONE)) || C8255OooO0o0.OooO0o(str4, context.getResources().getString(R.string.ADLIB_CONST_APP))) ? "ads_native" : C0810OooO0o.OooO0o("ads_native_", str4);
                if (str2.length() > 0) {
                    long currentTimeMillis = System.currentTimeMillis();
                    C6287DxDJysLV5r.DxDJysLV5r().invoke(OooO0o, "f_request", (adDataModel2 == null || (currentActName = adDataModel.getCurrentActName()) == null) ? str : currentActName, str2, adDataModel2 != null ? adDataModel.getOldActName() : null, null, null);
                    AdAutoLogger.INSTANCE.logAdLoadStart(context, AdDebugInfo.TYPE_NATIVE, str2, str3, i);
                    NativeAdsAllLoader$loadNativeAdInList$1 nativeAdsAllLoader$loadNativeAdInList$1 = r0;
                    NativeAdsAllLoader$loadNativeAdInList$1 nativeAdsAllLoader$loadNativeAdInList$12 = new NativeAdsAllLoader$loadNativeAdInList$1(adDataModel, context, str2, str3, str, currentTimeMillis, commonAdModelListener, i, nativeAdListener, OooO0o, "f_ftl", function0, "f_click", "f_load", "f_close", "f_open", "f_impr", (C9872eyd3OXAZgV<? super NativeAdsAllLoader$loadNativeAdInList$1>) null);
                    HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, nativeAdsAllLoader$loadNativeAdInList$1, 3);
                    return;
                }
                String str5 = "loadNativeAdRecyclerview: Ad id not found for " + str4;
                C8255OooO0o0.OooOOO0(str5, "message");
                if (C6287DxDJysLV5r.OooO00o()) {
                    Log.e("AdLibrary_error", str5);
                }
                if (commonAdModelListener2 != null) {
                    commonAdModelListener2.onFailedData(adDataModel2, i2);
                }
                if (nativeAdListener != null) {
                    nativeAdListener.onAdNoIDFound();
                    return;
                }
                return;
            }
            if (commonAdModelListener2 != null) {
                commonAdModelListener2.onLoadData(adDataModel2, i2);
            }
            if (nativeAdListener != null) {
                nativeAdListener.onAdLoad();
            }
        } else if (nativeAdListener != null) {
            nativeAdListener.onAdNoInternet();
        }
    }

    public static AdDataModel HISPj7KHQ7(String str) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
        T t = null;
        if (arrayList == null) {
            return null;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                break;
            }
        }
        AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
        if (adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null) {
            return null;
        }
        Iterator<T> it3 = cachedAdList.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            T next = it3.next();
            AdDataModel adDataModel = (AdDataModel) next;
            if (Wja3o2vx62(str)) {
                t = next;
                break;
            }
        }
        return (AdDataModel) t;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void R7N8DF4OVS(android.content.Context r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, boolean r23, kotlin.jvm.functions.Function0 r24, com.grow.common.utilities.ads.NativeAdListener r25) {
        /*
            r5 = r22
            java.lang.String r0 = "context"
            r1 = r19
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r0)
            java.lang.String r0 = "actName"
            r2 = r20
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            java.lang.String r0 = "adId"
            r3 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "keyForAdIDFromNativeAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.util.Map r0 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.String r4 = "native"
            java.lang.Object r0 = r0.get(r4)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r6 = 0
            r7 = 0
            if (r0 == 0) goto L_0x0058
            java.util.Iterator r0 = r0.iterator()
        L_0x0030:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L_0x0048
            java.lang.Object r8 = r0.next()
            r9 = r8
            com.grow.common.utilities.ads.model.AdsCachedModel r9 = (com.grow.common.utilities.ads.model.AdsCachedModel) r9
            java.lang.String r9 = r9.getKeyFrom()
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r5)
            if (r9 == 0) goto L_0x0030
            goto L_0x0049
        L_0x0048:
            r8 = r7
        L_0x0049:
            com.grow.common.utilities.ads.model.AdsCachedModel r8 = (com.grow.common.utilities.ads.model.AdsCachedModel) r8
            if (r8 == 0) goto L_0x0058
            java.util.ArrayList r0 = r8.getCachedAdList()
            if (r0 == 0) goto L_0x0058
            int r0 = r0.size()
            goto L_0x0059
        L_0x0058:
            r0 = r6
        L_0x0059:
            java.util.Map r8 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r8 = r8.get(r4)
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            if (r8 == 0) goto L_0x008a
            java.util.Iterator r8 = r8.iterator()
        L_0x0069:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x0081
            java.lang.Object r9 = r8.next()
            r10 = r9
            com.grow.common.utilities.ads.model.AdsCachedModel r10 = (com.grow.common.utilities.ads.model.AdsCachedModel) r10
            java.lang.String r10 = r10.getKeyFrom()
            boolean r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r10, r5)
            if (r10 == 0) goto L_0x0069
            goto L_0x0082
        L_0x0081:
            r9 = r7
        L_0x0082:
            com.grow.common.utilities.ads.model.AdsCachedModel r9 = (com.grow.common.utilities.ads.model.AdsCachedModel) r9
            if (r9 == 0) goto L_0x008a
            int r6 = r9.getAdListSize()
        L_0x008a:
            if (r0 >= r6) goto L_0x00ee
            com.grow.common.utilities.ads.model.AdDataModel r6 = new com.grow.common.utilities.ads.model.AdDataModel
            r15 = 0
            r16 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r17 = 255(0xff, float:3.57E-43)
            r18 = 0
            r8 = r6
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r6.setAdActualPosition(r0)
            r8 = r23
            r6.setWantToDestroyObjectAfterImpression(r8)
            java.util.Map r8 = oOOO0O0O.o0o0OoO0.BsUTWEAMAI.Wja3o2vx62()
            java.lang.Object r4 = r8.get(r4)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            if (r4 == 0) goto L_0x00dc
            java.util.Iterator r4 = r4.iterator()
        L_0x00b7:
            boolean r8 = r4.hasNext()
            if (r8 == 0) goto L_0x00cf
            java.lang.Object r8 = r4.next()
            r9 = r8
            com.grow.common.utilities.ads.model.AdsCachedModel r9 = (com.grow.common.utilities.ads.model.AdsCachedModel) r9
            java.lang.String r9 = r9.getKeyFrom()
            boolean r9 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r9, r5)
            if (r9 == 0) goto L_0x00b7
            r7 = r8
        L_0x00cf:
            com.grow.common.utilities.ads.model.AdsCachedModel r7 = (com.grow.common.utilities.ads.model.AdsCachedModel) r7
            if (r7 == 0) goto L_0x00dc
            java.util.ArrayList r4 = r7.getCachedAdList()
            if (r4 == 0) goto L_0x00dc
            r4.add(r0, r6)
        L_0x00dc:
            r4 = -1
            r7 = 0
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r6
            r5 = r22
            r6 = r24
            r8 = r25
            DxDJysLV5r(r0, r1, r2, r3, r4, r5, r6, r7, r8)
        L_0x00ee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.R7N8DF4OVS(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean, kotlin.jvm.functions.Function0, com.grow.common.utilities.ads.NativeAdListener):void");
    }

    public static boolean Wja3o2vx62(String str) {
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        T next;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
        T t = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel = (AdsCachedModel) obj;
            if (!(adsCachedModel == null || (cachedAdList = adsCachedModel.getCachedAdList()) == null)) {
                Iterator<T> it3 = cachedAdList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    next = it3.next();
                    AdDataModel adDataModel = (AdDataModel) next;
                    if (adDataModel.getMNativeAd() == null || (adDataModel.getWantToDestroyObjectAfterImpression() && adDataModel.isBannerAndNativeInUse())) {
                    }
                }
                t = next;
                t = (AdDataModel) t;
            }
        }
        return t != null && oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(t.getLoadedTime(), C6287DxDJysLV5r.SJowARcXwM());
    }

    public static void cWbN6pumKk(AdDataModel adDataModel, String str) {
        Object obj;
        C8255OooO0o0.OooOOO0(str, "keyForAdIDFromNativeAdIdModelMap");
        ArrayList arrayList = (ArrayList) BsUTWEAMAI.Wja3o2vx62().get("native");
        ArrayList<AdDataModel> arrayList2 = null;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str)) {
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
    }

    public static int eyd3OXAZgV(NativeAdView nativeAdView, NativeAdListener nativeAdListener, String str, Context context, String str2, boolean z, boolean z2, FrameLayout frameLayout, ViewGroup viewGroup, Pair pair, String str3, boolean z3, AdDataModel adDataModel, eyd3OXAZgV eyd3oxazgv) {
        NativeAdListener nativeAdListener2 = nativeAdListener;
        String str4 = str3;
        AdDataModel adDataModel2 = adDataModel;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = adDataModel2 != null ? Integer.valueOf(adDataModel.getAdActualPosition()) : null;
        C6262Wja3o2vx62 wja3o2vx62 = r0;
        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
        C6262Wja3o2vx62 wja3o2vx622 = new C6262Wja3o2vx62(eyd3oxazgv, nativeAdListener, str, frameLayout, context, nativeAdView, pair, str3, ref$ObjectRef, str2, z, z2, viewGroup);
        AdDataModel adDataModel3 = adDataModel;
        C6264eyd3OXAZgV eyd3oxazgv2 = new C6264eyd3OXAZgV(adDataModel3, str4, 0);
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        AdDataModel adDataModel4 = adDataModel3 == null ? new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null) : adDataModel3;
        ref$ObjectRef3.element = adDataModel4;
        C6255DxDJysLV5r dxDJysLV5r = new C6255DxDJysLV5r(eyd3oxazgv2, context, str, str2, ref$ObjectRef3, str3, wja3o2vx62, nativeAdListener);
        if (!z3) {
            C6262Wja3o2vx62 wja3o2vx623 = wja3o2vx62;
            if (adDataModel4.getMNativeAd() == null) {
                dxDJysLV5r.invoke();
            } else if (oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(((AdDataModel) ref$ObjectRef3.element).getLoadedTime(), C6287DxDJysLV5r.SJowARcXwM())) {
                wja3o2vx623.invoke(ref$ObjectRef3.element);
            } else {
                ref$ObjectRef3.element = new AdDataModel((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null);
                dxDJysLV5r.invoke();
            }
        } else if (adDataModel3 == null) {
            dxDJysLV5r.invoke();
        } else if (oOOO0O0O.HISPj7KHQ7.Wja3o2vx62.Ooooo0o(adDataModel.getLoadedTime(), C6287DxDJysLV5r.SJowARcXwM())) {
            wja3o2vx62.invoke(adDataModel3);
        } else {
            C6262Wja3o2vx62 wja3o2vx624 = wja3o2vx62;
            eyd3oxazgv2.invoke();
            Object systemService = context.getSystemService("connectivity");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && (networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0))) {
                R7N8DF4OVS(context, str, str2, str3, z2, new C2490Oooo0o0(7), new C6263cWbN6pumKk(nativeAdListener, str4, wja3o2vx624));
                Unit unit = Unit.INSTANCE;
            } else if (nativeAdListener != null) {
                nativeAdListener.onAdNoInternet();
            }
        }
        Integer num = (Integer) ref$ObjectRef2.element;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
