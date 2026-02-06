package oOOO0O0O.o0o0OoO0;

import android.content.Context;
import com.grow.common.utilities.ads.BannerAdListener;
import com.grow.common.utilities.ads.CommonAdModelListener;
import com.grow.common.utilities.ads.NativeAdListener;
import com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62;
import com.grow.common.utilities.ads.model.AdDataModel;
import com.grow.common.utilities.ads.model.AdsCachedModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o00OoOO0.C2490Oooo0o0;
import oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class BsUTWEAMAI {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    @NotNull
    private static Map<String, ArrayList<AdsCachedModel>> mapOfAdsCache = new LinkedHashMap();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: type inference failed for: r0v16, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00e1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void BsUTWEAMAI(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, int r22, int r23, int r24, boolean r25, com.grow.common.utilities.ads.BannerAdListener r26) {
        /*
            r11 = r19
            r9 = r23
            java.lang.String r0 = "context"
            r12 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "actName"
            r13 = r18
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.lang.String r0 = "keyForAdIDFromMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "bannerAdControl"
            r14 = r20
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "adId"
            r15 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.String r1 = "banner"
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x0039
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.put(r1, r2)
        L_0x0039:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            if (r0 == 0) goto L_0x0064
            java.util.Iterator r0 = r0.iterator()
        L_0x0048:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0060
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r11)
            if (r4 == 0) goto L_0x0048
            goto L_0x0061
        L_0x0060:
            r3 = r2
        L_0x0061:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            goto L_0x0065
        L_0x0064:
            r3 = r2
        L_0x0065:
            if (r3 != 0) goto L_0x007e
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x007e
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = new com.grow.common.utilities.ads.model.AdsCachedModel
            r4.<init>(r9, r11, r3)
            r0.add(r4)
        L_0x007e:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x00b4
            java.util.Iterator r0 = r0.iterator()
        L_0x008d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00a5
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r11)
            if (r4 == 0) goto L_0x008d
            r2 = r3
        L_0x00a5:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x00b4
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x00b4
            int r0 = r0.size()
            goto L_0x00b5
        L_0x00b4:
            r0 = r1
        L_0x00b5:
            int r2 = r9 - r0
            if (r25 == 0) goto L_0x00e1
            oOOO0O0O.oO0oOOoO.SJowARcXwM r0 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r3 = 1
            r0.<init>(r3, r2, r3)
            int r8 = oOOO0O0O.oO0oO0.OooOO0.o00000O0(r0)
            r9 = r1
        L_0x00c4:
            if (r9 >= r8) goto L_0x0111
            oOOO0O0O.o00OoOO0.Oooo0o0 r6 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r0 = 12
            r6.<init>(r0)
            r0 = r17
            r1 = r18
            r2 = r21
            r3 = r20
            r4 = r19
            r5 = r22
            r7 = r26
            oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS.R7N8DF4OVS(r0, r1, r2, r3, r4, r5, r6, r7)
            int r9 = r9 + 1
            goto L_0x00c4
        L_0x00e1:
            r1 = r24
            if (r1 > r2) goto L_0x0111
            oOOO0O0O.o0o0OoO0.DxDJysLV5r r16 = new oOOO0O0O.o0o0OoO0.DxDJysLV5r
            r0 = r16
            r1 = r24
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r26
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = r17
            r1 = r18
            r2 = r21
            r3 = r20
            r4 = r19
            r5 = r22
            r6 = r16
            r7 = r26
            oOOO0O0O.o0o0OO0O.C6272R7N8DF4OVS.R7N8DF4OVS(r0, r1, r2, r3, r4, r5, r6, r7)
        L_0x0111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OoO0.BsUTWEAMAI.BsUTWEAMAI(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, int, int, boolean, com.grow.common.utilities.ads.BannerAdListener):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: type inference failed for: r0v14, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void DxDJysLV5r(android.content.Context r13, java.lang.String r14, java.lang.String r15, int r16, boolean r17, int r18, com.grow.common.utilities.ads.FullScreenLoadListener r19) {
        /*
            r8 = r15
            r6 = r16
            java.lang.String r0 = "context"
            r9 = r13
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.lang.String r0 = "adID"
            r10 = r14
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            java.lang.String r0 = "keyForAdIDFromAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.String r1 = "app_open"
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x0028
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.put(r1, r2)
        L_0x0028:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            if (r0 == 0) goto L_0x0053
            java.util.Iterator r0 = r0.iterator()
        L_0x0037:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x004f
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r15)
            if (r4 == 0) goto L_0x0037
            goto L_0x0050
        L_0x004f:
            r3 = r2
        L_0x0050:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            goto L_0x0054
        L_0x0053:
            r3 = r2
        L_0x0054:
            if (r3 != 0) goto L_0x006d
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x006d
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = new com.grow.common.utilities.ads.model.AdsCachedModel
            r4.<init>(r6, r15, r3)
            r0.add(r4)
        L_0x006d:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x00a3
            java.util.Iterator r0 = r0.iterator()
        L_0x007c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0094
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r15)
            if (r4 == 0) goto L_0x007c
            r2 = r3
        L_0x0094:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x00a3
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x00a3
            int r0 = r0.size()
            goto L_0x00a4
        L_0x00a3:
            r0 = r1
        L_0x00a4:
            int r2 = r6 - r0
            if (r17 == 0) goto L_0x00c9
            oOOO0O0O.oO0oOOoO.SJowARcXwM r0 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r3 = 1
            r0.<init>(r3, r2, r3)
            int r6 = oOOO0O0O.oO0oO0.OooOO0.o00000O0(r0)
            r7 = r1
        L_0x00b3:
            if (r7 >= r6) goto L_0x00e8
            com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager r0 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.INSTANCE
            oOOO0O0O.o00OoOO0.Oooo0o0 r4 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r1 = 24
            r4.<init>(r1)
            r1 = r13
            r2 = r15
            r3 = r14
            r5 = r19
            r0.loadOpenAd(r1, r2, r3, r4, r5)
            int r7 = r7 + 1
            goto L_0x00b3
        L_0x00c9:
            r1 = r18
            if (r1 > r2) goto L_0x00e8
            com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager r11 = com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager.INSTANCE
            oOOO0O0O.o0o0OoO0.HISPj7KHQ7 r12 = new oOOO0O0O.o0o0OoO0.HISPj7KHQ7
            r0 = r12
            r1 = r18
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r19
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r0 = r11
            r1 = r13
            r2 = r15
            r3 = r14
            r4 = r12
            r5 = r19
            r0.loadOpenAd(r1, r2, r3, r4, r5)
        L_0x00e8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OoO0.BsUTWEAMAI.DxDJysLV5r(android.content.Context, java.lang.String, java.lang.String, int, boolean, int, com.grow.common.utilities.ads.FullScreenLoadListener):void");
    }

    public static void HISPj7KHQ7() {
        mapOfAdsCache.clear();
        mapOfAdsCache = new LinkedHashMap();
    }

    public static void OooO00o(AdDataModel adDataModel, AdDataModel adDataModel2) {
        String str;
        if (adDataModel != null) {
            Function0<Unit> function0 = null;
            adDataModel.setMNativeAd(adDataModel2 != null ? adDataModel2.getMNativeAd() : null);
            adDataModel.setMBannerAdView(adDataModel2 != null ? adDataModel2.getMBannerAdView() : null);
            adDataModel.setOldActName(adDataModel2 != null ? adDataModel2.getOldActName() : null);
            boolean z = false;
            if (adDataModel2 != null && adDataModel2.isBannerAndNativeInUse()) {
                z = true;
            }
            adDataModel.setBannerAndNativeInUse(z);
            adDataModel.setLoadedTime(adDataModel2 != null ? adDataModel2.getLoadedTime() : 0);
            adDataModel.setCurrentActName(adDataModel2 != null ? adDataModel2.getCurrentActName() : null);
            int i = -1;
            adDataModel.setAdStatus(adDataModel2 != null ? adDataModel2.isAdStatus() : -1);
            if (adDataModel2 == null || (str = adDataModel2.getEventName()) == null) {
                str = "";
            }
            adDataModel.setEventName(str);
            if (adDataModel2 != null) {
                i = adDataModel2.getAdActualPosition();
            }
            adDataModel.setAdActualPosition(i);
            if (adDataModel2 != null) {
                function0 = adDataModel2.getCallback();
            }
            adDataModel.setCallback(function0);
        }
    }

    public static void OyIbF7L6XB(Context context, String str, String str2, String str3, int i, AdDataModel adDataModel, CommonAdModelListener commonAdModelListener, NativeAdListener nativeAdListener) {
        AdsCachedModel adsCachedModel;
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        ArrayList arrayList;
        Object obj2;
        String str4 = str;
        String str5 = str2;
        AdDataModel adDataModel2 = adDataModel;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str2, "keyForAdIDFromMap");
        C8255OooO0o0.OooOOO0(str3, "adID");
        if (!mapOfAdsCache.containsKey("native")) {
            mapOfAdsCache.put("native", new ArrayList());
        }
        ArrayList arrayList2 = mapOfAdsCache.get("native");
        T t = null;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj2).getKeyFrom(), str2)) {
                    break;
                }
            }
            adsCachedModel = (AdsCachedModel) obj2;
        } else {
            adsCachedModel = null;
        }
        if (adsCachedModel == null && (arrayList = mapOfAdsCache.get("native")) != null) {
            arrayList.add(new AdsCachedModel(1, str2, new ArrayList()));
        }
        C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(23);
        ArrayList arrayList3 = mapOfAdsCache.get("native");
        if (arrayList3 != null) {
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str2)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel2 = (AdsCachedModel) obj;
            if (!(adsCachedModel2 == null || (cachedAdList = adsCachedModel2.getCachedAdList()) == null)) {
                Iterator<T> it4 = cachedAdList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    T next = it4.next();
                    AdDataModel adDataModel3 = (AdDataModel) next;
                    if (adDataModel3.getMNativeAd() != null && !adDataModel3.isBannerAndNativeInUse()) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        if (t != null) {
            t.setBannerAndNativeInUse(true);
            t.setCurrentActName(str);
            OooO00o(adDataModel2, adDataModel2);
            if (commonAdModelListener2 != null) {
                commonAdModelListener2.onLoadData(adDataModel2, i);
            }
            if (nativeAdListener != null) {
                nativeAdListener.onAdLoad();
            }
            Wja3o2vx62.cWbN6pumKk(t, str2);
            return;
        }
        int i2 = i;
        Wja3o2vx62.DxDJysLV5r(context, str, str3, adDataModel, i, str2, oooo0o0, commonAdModelListener, nativeAdListener);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: type inference failed for: r0v15, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void R7N8DF4OVS(int r15, int r16, android.app.Activity r17, com.grow.common.utilities.ads.FullScreenLoadListener r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22) {
        /*
            r7 = r15
            r10 = r20
            r6 = 1
            java.lang.String r0 = "activity"
            r11 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "actName"
            r12 = r19
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "keyForAdIDFromInterstitialAdIdModelMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "adID"
            r13 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.String r1 = "interstitial"
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x0032
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.put(r1, r2)
        L_0x0032:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            if (r0 == 0) goto L_0x005d
            java.util.Iterator r0 = r0.iterator()
        L_0x0041:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0059
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r10)
            if (r4 == 0) goto L_0x0041
            goto L_0x005a
        L_0x0059:
            r3 = r2
        L_0x005a:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            goto L_0x005e
        L_0x005d:
            r3 = r2
        L_0x005e:
            if (r3 != 0) goto L_0x0077
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x0077
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = new com.grow.common.utilities.ads.model.AdsCachedModel
            r4.<init>(r15, r10, r3)
            r0.add(r4)
        L_0x0077:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x00ad
            java.util.Iterator r0 = r0.iterator()
        L_0x0086:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x009e
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r10)
            if (r4 == 0) goto L_0x0086
            r2 = r3
        L_0x009e:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x00ad
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x00ad
            int r0 = r0.size()
            goto L_0x00ae
        L_0x00ad:
            r0 = r1
        L_0x00ae:
            int r2 = r7 - r0
            if (r22 == 0) goto L_0x00d4
            oOOO0O0O.oO0oOOoO.SJowARcXwM r0 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r0.<init>(r6, r2, r6)
            int r7 = oOOO0O0O.oO0oO0.OooOO0.o00000O0(r0)
            r8 = r1
        L_0x00bc:
            if (r8 >= r7) goto L_0x00fa
            oOOO0O0O.o00OoOO0.Oooo0o0 r4 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r0 = 17
            r4.<init>(r0)
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r5 = r18
            oOOO0O0O.o0o0OO0o.C6281eyd3OXAZgV.SJowARcXwM(r0, r1, r2, r3, r4, r5)
            int r8 = r8 + r6
            goto L_0x00bc
        L_0x00d4:
            r1 = r16
            if (r1 > r2) goto L_0x00fa
            oOOO0O0O.o0o0OoO0.Wja3o2vx62 r14 = new oOOO0O0O.o0o0OoO0.Wja3o2vx62
            r9 = 1
            r0 = r14
            r1 = r16
            r3 = r17
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r15
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r14
            r5 = r18
            oOOO0O0O.o0o0OO0o.C6281eyd3OXAZgV.SJowARcXwM(r0, r1, r2, r3, r4, r5)
        L_0x00fa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OoO0.BsUTWEAMAI.R7N8DF4OVS(int, int, android.app.Activity, com.grow.common.utilities.ads.FullScreenLoadListener, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: type inference failed for: r0v15, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void SJowARcXwM(int r15, int r16, android.app.Activity r17, com.grow.common.utilities.ads.FullScreenLoadListener r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, boolean r22) {
        /*
            r7 = r15
            r10 = r20
            java.lang.String r0 = "activity"
            r11 = r17
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r11, r0)
            java.lang.String r0 = "actName"
            r12 = r19
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "keyForAdIDFromMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "adId"
            r13 = r21
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.String r1 = "reward"
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x0031
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.put(r1, r2)
        L_0x0031:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            if (r0 == 0) goto L_0x005c
            java.util.Iterator r0 = r0.iterator()
        L_0x0040:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0058
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r10)
            if (r4 == 0) goto L_0x0040
            goto L_0x0059
        L_0x0058:
            r3 = r2
        L_0x0059:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            goto L_0x005d
        L_0x005c:
            r3 = r2
        L_0x005d:
            if (r3 != 0) goto L_0x0076
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x0076
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = new com.grow.common.utilities.ads.model.AdsCachedModel
            r4.<init>(r15, r10, r3)
            r0.add(r4)
        L_0x0076:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x00ac
            java.util.Iterator r0 = r0.iterator()
        L_0x0085:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x009d
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r10)
            if (r4 == 0) goto L_0x0085
            r2 = r3
        L_0x009d:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x00ac
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x00ac
            int r0 = r0.size()
            goto L_0x00ad
        L_0x00ac:
            r0 = r1
        L_0x00ad:
            int r2 = r7 - r0
            if (r22 == 0) goto L_0x00d5
            oOOO0O0O.oO0oOOoO.SJowARcXwM r0 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r3 = 1
            r0.<init>(r3, r2, r3)
            int r6 = oOOO0O0O.oO0oO0.OooOO0.o00000O0(r0)
            r7 = r1
        L_0x00bc:
            if (r7 >= r6) goto L_0x00fb
            oOOO0O0O.o00OoOO0.Oooo0o0 r4 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r0 = 25
            r4.<init>(r0)
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r5 = r18
            oOOO0O0O.o0o0OOO0.C6286Wja3o2vx62.OooO0O0(r0, r1, r2, r3, r4, r5)
            int r7 = r7 + 1
            goto L_0x00bc
        L_0x00d5:
            r1 = r16
            if (r1 > r2) goto L_0x00fb
            oOOO0O0O.o0o0OoO0.Wja3o2vx62 r14 = new oOOO0O0O.o0o0OoO0.Wja3o2vx62
            r9 = 0
            r0 = r14
            r1 = r16
            r3 = r17
            r4 = r19
            r5 = r20
            r6 = r21
            r7 = r15
            r8 = r18
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r17
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r14
            r5 = r18
            oOOO0O0O.o0o0OOO0.C6286Wja3o2vx62.OooO0O0(r0, r1, r2, r3, r4, r5)
        L_0x00fb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OoO0.BsUTWEAMAI.SJowARcXwM(int, int, android.app.Activity, com.grow.common.utilities.ads.FullScreenLoadListener, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    public static Map Wja3o2vx62() {
        return mapOfAdsCache;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: com.grow.common.utilities.ads.model.AdsCachedModel} */
    /* JADX WARNING: type inference failed for: r0v15, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void cWbN6pumKk(android.content.Context r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, boolean r19, int r20, int r21, boolean r22, com.grow.common.utilities.ads.NativeAdListener r23) {
        /*
            r10 = r17
            r8 = r20
            java.lang.String r0 = "context"
            r11 = r15
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r0)
            java.lang.String r0 = "actName"
            r12 = r16
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "keyForAdIDFromMap"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r10, r0)
            java.lang.String r0 = "adID"
            r13 = r18
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.String r1 = "native"
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L_0x0031
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.put(r1, r2)
        L_0x0031:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r2 = 0
            if (r0 == 0) goto L_0x005c
            java.util.Iterator r0 = r0.iterator()
        L_0x0040:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0058
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r10)
            if (r4 == 0) goto L_0x0040
            goto L_0x0059
        L_0x0058:
            r3 = r2
        L_0x0059:
            com.grow.common.utilities.ads.model.AdsCachedModel r3 = (com.grow.common.utilities.ads.model.AdsCachedModel) r3
            goto L_0x005d
        L_0x005c:
            r3 = r2
        L_0x005d:
            if (r3 != 0) goto L_0x0076
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            if (r0 == 0) goto L_0x0076
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = new com.grow.common.utilities.ads.model.AdsCachedModel
            r4.<init>(r8, r10, r3)
            r0.add(r4)
        L_0x0076:
            java.util.Map<java.lang.String, java.util.ArrayList<com.grow.common.utilities.ads.model.AdsCachedModel>> r0 = mapOfAdsCache
            java.lang.Object r0 = r0.get(r1)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r1 = 0
            if (r0 == 0) goto L_0x00ac
            java.util.Iterator r0 = r0.iterator()
        L_0x0085:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x009d
            java.lang.Object r3 = r0.next()
            r4 = r3
            com.grow.common.utilities.ads.model.AdsCachedModel r4 = (com.grow.common.utilities.ads.model.AdsCachedModel) r4
            java.lang.String r4 = r4.getKeyFrom()
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r10)
            if (r4 == 0) goto L_0x0085
            r2 = r3
        L_0x009d:
            com.grow.common.utilities.ads.model.AdsCachedModel r2 = (com.grow.common.utilities.ads.model.AdsCachedModel) r2
            if (r2 == 0) goto L_0x00ac
            java.util.ArrayList r0 = r2.getCachedAdList()
            if (r0 == 0) goto L_0x00ac
            int r0 = r0.size()
            goto L_0x00ad
        L_0x00ac:
            r0 = r1
        L_0x00ad:
            int r2 = r8 - r0
            if (r22 == 0) goto L_0x00d6
            oOOO0O0O.oO0oOOoO.SJowARcXwM r0 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r3 = 1
            r0.<init>(r3, r2, r3)
            int r7 = oOOO0O0O.oO0oO0.OooOO0.o00000O0(r0)
            r8 = r1
        L_0x00bc:
            if (r8 >= r7) goto L_0x00fe
            oOOO0O0O.o00OoOO0.Oooo0o0 r5 = new oOOO0O0O.o00OoOO0.Oooo0o0
            r0 = 26
            r5.<init>(r0)
            r0 = r15
            r1 = r16
            r2 = r18
            r3 = r17
            r4 = r19
            r6 = r23
            com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.R7N8DF4OVS(r0, r1, r2, r3, r4, r5, r6)
            int r8 = r8 + 1
            goto L_0x00bc
        L_0x00d6:
            r1 = r21
            if (r1 > r2) goto L_0x00fe
            oOOO0O0O.o0o0OoO0.eyd3OXAZgV r14 = new oOOO0O0O.o0o0OoO0.eyd3OXAZgV
            r0 = r14
            r1 = r21
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r0 = r15
            r1 = r16
            r2 = r18
            r3 = r17
            r4 = r19
            r5 = r14
            r6 = r23
            com.grow.common.utilities.ads.all_ads.p000native.Wja3o2vx62.R7N8DF4OVS(r0, r1, r2, r3, r4, r5, r6)
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0OoO0.BsUTWEAMAI.cWbN6pumKk(android.content.Context, java.lang.String, java.lang.String, java.lang.String, boolean, int, int, boolean, com.grow.common.utilities.ads.NativeAdListener):void");
    }

    public static void eyd3OXAZgV(Context context, String str, String str2, String str3, String str4, int i, AdDataModel adDataModel, int i2, CommonAdModelListener commonAdModelListener, BannerAdListener bannerAdListener) {
        AdsCachedModel adsCachedModel;
        Object obj;
        ArrayList<AdDataModel> cachedAdList;
        ArrayList arrayList;
        Object obj2;
        String str5 = str;
        String str6 = str2;
        String str7 = str4;
        AdDataModel adDataModel2 = adDataModel;
        CommonAdModelListener commonAdModelListener2 = commonAdModelListener;
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "actName");
        C8255OooO0o0.OooOOO0(str6, "keyForAdIDFromMap");
        C8255OooO0o0.OooOOO0(str3, "adID");
        C8255OooO0o0.OooOOO0(str7, "bannerAdControl");
        if (!mapOfAdsCache.containsKey("banner")) {
            mapOfAdsCache.put("banner", new ArrayList());
        }
        ArrayList arrayList2 = mapOfAdsCache.get("banner");
        T t = null;
        if (arrayList2 != null) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj2).getKeyFrom(), str6)) {
                    break;
                }
            }
            adsCachedModel = (AdsCachedModel) obj2;
        } else {
            adsCachedModel = null;
        }
        if (adsCachedModel == null && (arrayList = mapOfAdsCache.get("banner")) != null) {
            arrayList.add(new AdsCachedModel(1, str6, new ArrayList()));
        }
        C2490Oooo0o0 oooo0o0 = new C2490Oooo0o0(22);
        ArrayList arrayList3 = mapOfAdsCache.get("banner");
        if (arrayList3 != null) {
            Iterator it3 = arrayList3.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (C8255OooO0o0.OooO0o(((AdsCachedModel) obj).getKeyFrom(), str6)) {
                    break;
                }
            }
            AdsCachedModel adsCachedModel2 = (AdsCachedModel) obj;
            if (!(adsCachedModel2 == null || (cachedAdList = adsCachedModel2.getCachedAdList()) == null)) {
                Iterator<T> it4 = cachedAdList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    T next = it4.next();
                    AdDataModel adDataModel3 = (AdDataModel) next;
                    if (adDataModel3.getMBannerAdView() != null && !adDataModel3.isBannerAndNativeInUse() && C8255OooO0o0.OooO0o(adDataModel3.getBannerAdType(), str7)) {
                        t = next;
                        break;
                    }
                }
                t = (AdDataModel) t;
            }
        }
        if (t != null) {
            t.setBannerAndNativeInUse(true);
            t.setCurrentActName(str);
            OooO00o(adDataModel2, t);
            if (commonAdModelListener2 != null) {
                commonAdModelListener2.onLoadData(adDataModel2, i);
            }
            if (bannerAdListener != null) {
                bannerAdListener.onAdLoad();
            }
            C6272R7N8DF4OVS.cWbN6pumKk(t, str6);
            return;
        }
        C6272R7N8DF4OVS.BsUTWEAMAI(context, str, str2, str3, str4, bannerAdListener, adDataModel, i, Integer.valueOf(i2), oooo0o0, commonAdModelListener);
    }
}
