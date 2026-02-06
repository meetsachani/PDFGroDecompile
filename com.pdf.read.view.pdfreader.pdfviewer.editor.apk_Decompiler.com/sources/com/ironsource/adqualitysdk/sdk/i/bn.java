package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.ads.Ad;
import com.facebook.ads.AdListener;
import com.facebook.ads.AdView;
import com.facebook.ads.InterstitialAd;
import com.facebook.ads.InterstitialAdListener;
import com.facebook.ads.internal.adapters.AdAdapter;
import com.facebook.ads.internal.dynamicloading.DynamicLoader;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public final class bn extends bg {

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static int[] f904 = {-430698963, -2003236910, -2029704512, 1951320306, -1215273134, 196410576, 649184828, -1146103415, 1169575746, -1044387006, -1033512969, 439963913, 1979789364, 1515421723, -1870450121, 1762292628, -1169026890, 1037321564};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f905 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f906 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static short[] f907 = null;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int f908 = 376809258;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static byte[] f909 = {-7, 24, -28, 17, 26, -24, 54, -56, 54, 83, -67, 82, -77, 98, 82, -6, 78, 66, 114, -126, -67, 65, 76, -68, 67, 67, -70, 121, Byte.MIN_VALUE, -65, 77, -59, -57, 21, -48, 54, 57, -56, 56, 50, 50, -59, 44, -36, 19, -15, 11, -11, 13, -3, -10, -31, 20, -33, 46, -10, -3, 7, -17, 14, 3, -3, 14, -19, 22, -18, -17, -108, 101, -67, -74, 76, -92, 69, 72, -74, 69, -90, 93, -91, -92, -56, -58, 62, -64, 56, -36, -17, 27, 52, -50, 53, -50, -62, -38, 36, -49, 56, -60, 49, -56, 34, -7, -34, 118, -62, -50, -2, 14, 49, -51, -64, 48, -49, -49, 54, -11, 12, 51, -63, 114, -98, 92, -90, 81, 92, 78, -116, -66, 92, -92, 66, 66, 66, -72, 70, -66, 78, 69, 82, -89, 108, -109, -96, 66, -70, 92, 92, 73, -89, 72, -72, 91, 85, -88, 80, -93, -90, 121, -123, 74, -82, -84, 73, -86, 82, 125, 71, 92, -83, -67, 90, 81, -107, 66, -76, 70, -69, 107, -108, -89, 69, -67, 91, 91, 68, -90, -87, 71, -88, 73, -104, 111, 69, 70, -105, 89, -96, 110, -67, -78, 67, -77, -71, -71, 78, -89, 103, -76, 69, -35, 42, 0, 3, -46, 28, -27, 43, -8, -9, 6, -10, -4, -4, 11, -30, 34, -15, 0, -69, 65, -65, 71, -73, -68, -85, 94, -107, 99, -67, 91, -67, 67, -73, -73, -69, 71, -80, -109, 99, -71, 68, 110, 98, 96, -111, 64, -118, -103, -97, 111, -112, -106, 86, -77, 108, -99, 21, 23, -59, 61, -14, 28, 19, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f910 = -326310726;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f911 = 50;

    public bn(String str) {
        super(str);
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    public static /* synthetic */ DynamicLoader m1302() {
        int i = f905 + 115;
        f906 = i % 128;
        if (i % 2 != 0) {
            return m1305();
        }
        m1305();
        throw null;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static String m1303() {
        f905 = (f906 + 43) % 128;
        String intern = m1310((byte) (-32 - View.MeasureSpec.getMode(0)), (short) View.resolveSizeAndState(0, 0, 0), -42 - ((Process.getThreadPriority(0) + 20) >> 6), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 376808991, 326310844 - View.combineMeasuredStates(0, 0)).intern();
        f905 = (f906 + 17) % 128;
        return intern;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static String m1304() {
        f905 = (f906 + 117) % 128;
        String intern = m1312(new int[]{1207198177, 625223037, -552261088, 1662369656, 468022935, -2056893454, -1948063090, -1876406516, -1333808309, 969285805, -1368876728, -628603570, -18120543, 158410549, -802175160, 400720799, 1263160242, 1604999795}, 34 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern();
        f906 = (f905 + 111) % 128;
        return intern;
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static DynamicLoader m1305() {
        int i = f905 + 31;
        f906 = i % 128;
        if (i % 2 != 0) {
            return DynamicLoaderFactory.getDynamicLoader();
        }
        int i2 = 99 / 0;
        return DynamicLoaderFactory.getDynamicLoader();
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public static /* synthetic */ String m1306() {
        int i = f906 + 99;
        f905 = i % 128;
        if (i % 2 == 0) {
            return m1303();
        }
        m1303();
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ String m1307() {
        f906 = (f905 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String r0 = m1304();
        int i = f905 + 81;
        f906 = i % 128;
        if (i % 2 != 0) {
            return r0;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ WeakHashMap m1308(bn bnVar, WeakHashMap weakHashMap, ch chVar) {
        f905 = (f906 + 99) % 128;
        WeakHashMap<View, WeakReference<Object>> r1 = bnVar.m1316(weakHashMap, chVar);
        f905 = (f906 + 41) % 128;
        return r1;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ void m1313(AdView adView, AdListener adListener) {
        f905 = (f906 + 99) % 128;
        m1309(adView, adListener);
        f905 = (f906 + 31) % 128;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ AdPlacementType m1314(AdAdapter adAdapter) {
        int i = f905 + 99;
        f906 = i % 128;
        if (i % 2 != 0) {
            return m1319(adAdapter);
        }
        m1319(adAdapter);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ void m1318(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        int i = f905 + 13;
        f906 = i % 128;
        int i2 = i % 2;
        m1321(interstitialAd, interstitialAdListener);
        if (i2 != 0) {
            f905 = (f906 + 21) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ String m1320(Ad ad) {
        f905 = (f906 + 107) % 128;
        String r2 = m1317(ad);
        int i = f906 + 73;
        f905 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static void m1309(AdView adView, AdListener adListener) {
        int i = f905 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f906 = i % 128;
        int i2 = i % 2;
        adView.setAdListener(adListener);
        if (i2 == 0) {
            int i3 = 19 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m1315(AdView adView) {
        int i = f906 + 87;
        f905 = i % 128;
        int i2 = i % 2;
        String r2 = m1311(adView);
        if (i2 != 0) {
            int i3 = 31 / 0;
        }
        int i4 = f905 + 117;
        f906 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
        return r2;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m1317(Ad ad) {
        f905 = (f906 + 77) % 128;
        String placementId = ad.getPlacementId();
        f905 = (f906 + 45) % 128;
        return placementId;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1322() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1310((byte) ((ViewConfiguration.getWindowTouchSlop() >> 8) - 69), (short) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) - 27, Color.argb(0, 0, 0, 0) - 376809071, Color.rgb(0, 0, 0) + 343088045).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1330(List<Object> list, ch chVar) {
                return bn.m1315((AdView) list.get(0));
            }
        });
        hashMap.put(m1310((byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 2), (short) (ViewConfiguration.getTouchSlop() >> 8), (ViewConfiguration.getKeyRepeatDelay() >> 16) - 30, Color.red(0) - 376809048, (Process.myPid() >> 22) + 326310829).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1328(List<Object> list, ch chVar) {
                return bn.m1320((Ad) list.get(0));
            }
        });
        hashMap.put(m1312(new int[]{-1861075117, 351407506, -1495300914, -1361763390, -2005380754, 131337817, -458278376, -1074906245}, (ViewConfiguration.getPressedStateDuration() >> 16) + 13).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1329(List<Object> list, ch chVar) {
                bn.m1313((AdView) list.get(0), (AdListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1312(new int[]{-318815349, 1452408044, 916972031, 95267109, -1099077259, -233885232, 1610148717, 265292137, -271549054, -641244792, -1206054019, -1028182396, -630354702, 1158313358, -74295664, -1416545899, 515022916, -24728399, 556655568, 1109276888}, -16777179 - Color.rgb(0, 0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1327(List<Object> list, ch chVar) {
                return bn.m1306();
            }
        });
        hashMap.put(m1312(new int[]{-318815349, 1452408044, 916972031, 95267109, -1099077259, -233885232, 1610148717, 265292137, -271549054, -641244792, -1206054019, -1028182396, -1619139838, -1370766182, -1533346972, -1936936767, -467045401, -160544948, 1814198522, -784110289, -227085412, 991057580}, Color.red(0) + 42).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1325(List<Object> list, ch chVar) {
                return bn.m1307();
            }
        });
        hashMap.put(m1310((byte) (ExpandableListView.getPackedPositionGroup(0) - 74), (short) Color.green(0), TextUtils.lastIndexOf("", '0', 0) - 25, View.MeasureSpec.getSize(0) - 376809029, 326310840 - TextUtils.indexOf("", '0', 0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1331(List<Object> list, ch chVar) {
                bn.m1318((InterstitialAd) list.get(0), (InterstitialAdListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m1310((byte) (99 - View.resolveSizeAndState(0, 0, 0)), (short) (-1 - ImageFormat.getBitsPerPixel(0)), -34 - ((Process.getThreadPriority(0) + 20) >> 6), -376809006 - TextUtils.getCapsMode("", 0, 0), 326310828 - Process.getGidForName("")).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1332(List<Object> list, ch chVar) {
                return bn.m1302();
            }
        });
        hashMap.put(m1312(new int[]{1599751928, 1498067375, 898044856, -2021296126, -551133019, 1705189397, -145177279, -552826620}, AndroidCharacter.getMirror('0') - ' ').intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1326(List<Object> list, ch chVar) {
                return bn.m1314((AdAdapter) list.get(0));
            }
        });
        hashMap.put(m1312(new int[]{1436340282, 1208694166, 1629176647, 850675859, -535135762, -1208643697, 302138615, 1270218642, -594155615, -1430388808, -1392522205, -1719649913, 91392489, -852233752}, ((byte) KeyEvent.getModifierMetaStateMask()) + 28).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1333(List<Object> list, ch chVar) {
                return bn.m1308(bn.this, (WeakHashMap) list.get(0), chVar);
            }
        });
        f905 = (f906 + 87) % 128;
        return hashMap;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:0|(4:2|3|4|5)(3:6|7|8)|9|10|11) */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x007a, code lost:
        return com.ironsource.adqualitysdk.sdk.i.hr.m3249().m3252().m3323(com.facebook.ads.BuildConfig.class, m1312(new int[]{-111118604, 1523175981, 1399725015, 857004947, -1801980406, 1287523742}, (android.view.ViewConfiguration.getEdgeSlop() >> 16) + 11).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007b, code lost:
        return null;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0056 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0041 */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m1324() {
        /*
            r5 = this;
            int r0 = f906
            int r0 = r0 + 75
            int r1 = r0 % 128
            f905 = r1
            int r0 = r0 % 2
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            r2 = 0
            if (r0 != 0) goto L_0x002c
            com.ironsource.adqualitysdk.sdk.i.hr r0 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ all -> 0x0041 }
            com.ironsource.adqualitysdk.sdk.i.ho r0 = r0.m3251()     // Catch:{ all -> 0x0041 }
            java.lang.Class<com.facebook.ads.internal.settings.AdSdkVersion> r3 = com.facebook.ads.internal.settings.AdSdkVersion.class
            java.lang.reflect.Field r0 = r0.m3219((java.lang.Class) r3, r1)     // Catch:{ all -> 0x0041 }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0041 }
            int r1 = f905
            int r1 = r1 + 79
            int r1 = r1 % 128
            f906 = r1
            return r0
        L_0x002c:
            com.ironsource.adqualitysdk.sdk.i.hr r0 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ all -> 0x0041 }
            com.ironsource.adqualitysdk.sdk.i.ho r0 = r0.m3251()     // Catch:{ all -> 0x0041 }
            java.lang.Class<com.facebook.ads.internal.settings.AdSdkVersion> r3 = com.facebook.ads.internal.settings.AdSdkVersion.class
            java.lang.reflect.Field r0 = r0.m3219((java.lang.Class) r3, r1)     // Catch:{ all -> 0x0041 }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0041 }
            throw r2     // Catch:{ all -> 0x0041 }
        L_0x0041:
            com.ironsource.adqualitysdk.sdk.i.hr r0 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ all -> 0x0056 }
            com.ironsource.adqualitysdk.sdk.i.ho r0 = r0.m3251()     // Catch:{ all -> 0x0056 }
            java.lang.Class<com.facebook.ads.internal.settings.AdSdkVersion> r3 = com.facebook.ads.internal.settings.AdSdkVersion.class
            java.lang.reflect.Field r0 = r0.m3219((java.lang.Class) r3, r1)     // Catch:{ all -> 0x0056 }
            java.lang.Object r0 = r0.get(r2)     // Catch:{ all -> 0x0056 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x0056 }
            return r0
        L_0x0056:
            com.ironsource.adqualitysdk.sdk.i.hr r0 = com.ironsource.adqualitysdk.sdk.i.hr.m3249()     // Catch:{ all -> 0x007b }
            com.ironsource.adqualitysdk.sdk.i.hw r0 = r0.m3252()     // Catch:{ all -> 0x007b }
            java.lang.Class<com.facebook.ads.BuildConfig> r1 = com.facebook.ads.BuildConfig.class
            r3 = 6
            int[] r3 = new int[r3]     // Catch:{ all -> 0x007b }
            r3 = {-111118604, 1523175981, 1399725015, 857004947, -1801980406, 1287523742} // fill-array     // Catch:{ all -> 0x007b }
            int r4 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x007b }
            int r4 = r4 >> 16
            int r4 = r4 + 11
            java.lang.String r3 = m1312((int[]) r3, (int) r4)     // Catch:{ all -> 0x007b }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x007b }
            java.lang.String r0 = r0.m3323(r1, r3)     // Catch:{ all -> 0x007b }
            return r0
        L_0x007b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bn.m1324():java.lang.String");
    }

    public class b extends WeakHashMap<View, WeakReference<Object>> implements hg<WeakHashMap<View, WeakReference<Object>>> {

        /* renamed from: ﻛ  reason: contains not printable characters */
        private static int f921 = 0;

        /* renamed from: ｋ  reason: contains not printable characters */
        private static int[] f922 = {-385886798, 745331598, 1831195489, 2045223183, -960637106, 295959003, -1232580144, -1952370024, 537905372, 127981140, 117572922, -1317577429, -1123801853, -1836623907, -1860457439, 872741355, -2144286434, 232608061};

        /* renamed from: ﾇ  reason: contains not printable characters */
        private static int f923 = 1;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private ch f925;

        public b(WeakHashMap<View, WeakReference<Object>> weakHashMap, ch chVar) {
            super(weakHashMap);
            this.f925 = chVar;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        private static String m1334(int[] iArr, int i) {
            String str;
            synchronized (d.f1608) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[(iArr.length << 1)];
                    int[] iArr2 = (int[]) f922.clone();
                    d.f1606 = 0;
                    while (true) {
                        int i2 = d.f1606;
                        if (i2 < iArr.length) {
                            int i3 = iArr[i2];
                            char c = (char) (i3 >> 16);
                            cArr[0] = c;
                            char c2 = (char) i3;
                            cArr[1] = c2;
                            char c3 = (char) (iArr[i2 + 1] >> 16);
                            cArr[2] = c3;
                            char c4 = (char) iArr[i2 + 1];
                            cArr[3] = c4;
                            d.f1609 = (c << 16) + c2;
                            d.f1607 = (c3 << 16) + c4;
                            d.m2565(iArr2);
                            for (int i4 = 0; i4 < 16; i4++) {
                                int i5 = d.f1609 ^ iArr2[i4];
                                d.f1609 = i5;
                                int r7 = d.m2564(i5) ^ d.f1607;
                                int i6 = d.f1609;
                                d.f1609 = r7;
                                d.f1607 = i6;
                            }
                            int i7 = d.f1609;
                            int i8 = d.f1607;
                            d.f1609 = i8;
                            d.f1607 = i7;
                            int i9 = i7 ^ iArr2[16];
                            d.f1607 = i9;
                            int i10 = i8 ^ iArr2[17];
                            d.f1609 = i10;
                            cArr[0] = (char) (i10 >>> 16);
                            cArr[1] = (char) i10;
                            cArr[2] = (char) (i9 >>> 16);
                            cArr[3] = (char) i9;
                            d.m2565(iArr2);
                            int i11 = d.f1606;
                            cArr2[i11 << 1] = cArr[0];
                            cArr2[(i11 << 1) + 1] = cArr[1];
                            cArr2[(i11 << 1) + 2] = cArr[2];
                            cArr2[(i11 << 1) + 3] = cArr[3];
                            d.f1606 = i11 + 2;
                        } else {
                            str = new String(cArr2, 0, i);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private WeakReference<Object> m1335(View view, WeakReference<Object> weakReference) {
            f921 = (f923 + 17) % 128;
            bn.this.m1017(this, this.f925, m1334(new int[]{879552831, 1518624264, -1886429358, -2104164823, 1673675908, -946979709, 84609426, -1772777691, -1823747821, -1098701446, 1269215863, 1813292483}, 23 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern(), view, weakReference);
            WeakReference<Object> weakReference2 = (WeakReference) super.put(view, weakReference);
            int i = f923 + 85;
            f921 = i % 128;
            if (i % 2 == 0) {
                return weakReference2;
            }
            throw null;
        }

        public /* synthetic */ Object put(Object obj, Object obj2) {
            f921 = (f923 + 103) % 128;
            WeakReference<Object> r2 = m1335((View) obj, (WeakReference) obj2);
            int i = f921 + 7;
            f923 = i % 128;
            if (i % 2 != 0) {
                return r2;
            }
            throw null;
        }

        /* renamed from: ﻛ  reason: contains not printable characters */
        public final /* synthetic */ Object m1337() {
            int i = f921 + 71;
            f923 = i % 128;
            if (i % 2 != 0) {
                WeakHashMap<View, WeakReference<Object>> r0 = m1336();
                int i2 = f921 + 39;
                f923 = i2 % 128;
                if (i2 % 2 != 0) {
                    return r0;
                }
                throw null;
            }
            m1336();
            throw null;
        }

        /* renamed from: ﾇ  reason: contains not printable characters */
        private WeakHashMap<View, WeakReference<Object>> m1336() {
            int i = f921 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
            f923 = i % 128;
            if (i % 2 == 0) {
                int i2 = 54 / 0;
            }
            return this;
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x04b3, code lost:
        return com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x04b6, code lost:
        return com.facebook.ads.AudienceNetworkActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x04b9, code lost:
        return com.facebook.ads.RewardedVideoAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x04bc, code lost:
        return com.facebook.ads.RewardedVideoAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x04bf, code lost:
        return com.facebook.ads.InterstitialAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x04c2, code lost:
        return com.facebook.ads.InterstitialAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x04c5, code lost:
        return com.facebook.ads.internal.DisplayAdController.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x04c8, code lost:
        return com.facebook.ads.internal.protocol.AdPlacementType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x04cb, code lost:
        return com.facebook.ads.AdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x04ce, code lost:
        return com.facebook.ads.AdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x04d1, code lost:
        return com.facebook.ads.AdError.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x04d4, code lost:
        return com.facebook.ads.internal.adapters.AdAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x04d7, code lost:
        return com.facebook.ads.Ad.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0106, code lost:
        r1 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x044a, code lost:
        if (r0.equals(m1310((byte) (android.text.TextUtils.getOffsetBefore("", 0) - 4), (short) android.view.View.MeasureSpec.getMode(0), -26 - (android.os.SystemClock.currentThreadTimeMillis() > -1 ? 1 : (android.os.SystemClock.currentThreadTimeMillis() == -1 ? 0 : -1)), -393586429 - android.graphics.Color.rgb(0, 0, 0), 326310808 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16)).intern()) != false) goto L_0x0485;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0485, code lost:
        switch(r1) {
            case 0: goto L_0x04d7;
            case 1: goto L_0x04d4;
            case 2: goto L_0x04d1;
            case 3: goto L_0x04ce;
            case 4: goto L_0x04cb;
            case 5: goto L_0x04cb;
            case 6: goto L_0x04c8;
            case 7: goto L_0x04c5;
            case 8: goto L_0x04c2;
            case 9: goto L_0x04bf;
            case 10: goto L_0x04bc;
            case 11: goto L_0x04b9;
            case 12: goto L_0x04b6;
            case 13: goto L_0x04b6;
            case 14: goto L_0x04b3;
            case 15: goto L_0x04b0;
            case 16: goto L_0x04ad;
            case 17: goto L_0x04aa;
            case 18: goto L_0x04a7;
            case 19: goto L_0x04a4;
            case 20: goto L_0x0492;
            case 21: goto L_0x048f;
            case 22: goto L_0x048a;
            default: goto L_0x0488;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0488, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x048e, code lost:
        return com.ironsource.adqualitysdk.sdk.i.am.m496();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x048f, code lost:
        return com.ironsource.adqualitysdk.sdk.i.bn.b.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0492, code lost:
        r0 = com.facebook.ads.internal.view.component.CircularProgressView.class;
        r1 = f905 + 111;
        f906 = r1 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x049e, code lost:
        if ((r1 % 2) != 0) goto L_0x04a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x04a0, code lost:
        r1 = 27 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x04a3, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x04a4, code lost:
        return com.facebook.ads.NativeAdListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x04a7, code lost:
        return com.facebook.ads.NativeAdView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x04aa, code lost:
        return com.facebook.ads.NativeAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x04ad, code lost:
        return com.facebook.ads.NativeBannerAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x04b0, code lost:
        return com.facebook.ads.NativeAdBase.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1323(java.lang.String r25) {
        /*
            r24 = this;
            r0 = r25
            r2 = 8
            r3 = -1208643697(0xffffffffb7f58f8f, float:-2.9273126E-5)
            r4 = -535135762(0xffffffffe01a79ee, float:-4.452476E19)
            r5 = 1270218642(0x4bb5ff92, float:2.3854884E7)
            r6 = 302138615(0x120244f7, float:4.1105773E-28)
            r8 = 6
            r9 = 12
            int r10 = r25.hashCode()
            r11 = 326310792(0x13731b88, float:3.0684486E-27)
            r12 = 326310805(0x13731b95, float:3.0684511E-27)
            r13 = 326310825(0x13731ba9, float:3.068455E-27)
            r16 = -1
            r17 = 21
            r18 = 22
            r19 = 3
            r15 = 1
            r1 = 0
            r20 = 2
            r21 = 0
            r23 = 16
            java.lang.String r14 = ""
            r7 = 0
            switch(r10) {
                case -2107186802: goto L_0x044d;
                case -1585374524: goto L_0x0414;
                case -1513928064: goto L_0x03cf;
                case -1256969519: goto L_0x0389;
                case -501313640: goto L_0x0368;
                case -498709917: goto L_0x034c;
                case -105717264: goto L_0x0310;
                case 2115: goto L_0x02d1;
                case 289409084: goto L_0x0298;
                case 320151695: goto L_0x0273;
                case 435867927: goto L_0x0256;
                case 488344453: goto L_0x022d;
                case 535330969: goto L_0x020f;
                case 553704929: goto L_0x01e7;
                case 1165508119: goto L_0x01c2;
                case 1237162638: goto L_0x017a;
                case 1476063628: goto L_0x0144;
                case 1838933446: goto L_0x010d;
                case 1908493505: goto L_0x00c7;
                case 1955913096: goto L_0x009e;
                case 2035065003: goto L_0x0080;
                case 2035668095: goto L_0x0055;
                case 2110329530: goto L_0x0038;
                default: goto L_0x0036;
            }
        L_0x0036:
            goto L_0x0483
        L_0x0038:
            int[] r1 = new int[]{r4, r3, r6, r5}
            int r3 = android.view.ViewConfiguration.getLongPressTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + r2
            java.lang.String r1 = m1312((int[]) r1, (int) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = 17
            goto L_0x0485
        L_0x0055:
            int[] r1 = new int[r8]
            r1 = {-535135762, -1208643697, 302138615, 1270218642, -1503733976, 156565274} // fill-array
            int r2 = android.graphics.Color.alpha(r7)
            int r2 = r2 + r9
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f906
            int r0 = r0 + r15
            int r1 = r0 % 128
            f905 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x007c
            r1 = 105(0x69, float:1.47E-43)
            goto L_0x0485
        L_0x007c:
            r1 = 18
            goto L_0x0485
        L_0x0080:
            int[] r1 = new int[r8]
            r1 = {-535135762, -1208643697, 302138615, 1270218642, 874044089, 478363808} // fill-array
            int r3 = android.view.ViewConfiguration.getScrollBarSize()
            int r2 = r3 >> 8
            int r2 = r2 + r9
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = 15
            goto L_0x0485
        L_0x009e:
            r1 = -634723484(0xffffffffda2ae364, float:-1.20251912E16)
            r2 = -1471692406(0xffffffffa847c18a, float:-1.1088686E-14)
            r3 = -1252682658(0xffffffffb555945e, float:-7.9564586E-7)
            r4 = -983719445(0xffffffffc55da1eb, float:-3546.1199)
            int[] r1 = new int[]{r3, r4, r1, r2}
            r2 = -16777210(0xffffffffff000006, float:-1.701413E38)
            int r3 = android.graphics.Color.rgb(r7, r7, r7)
            int r2 = r2 - r3
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = 4
            goto L_0x0485
        L_0x00c7:
            float r2 = android.util.TypedValue.complexToFraction(r7, r1, r1)
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            int r1 = r1 + 65
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.normalizeMetaState(r7)
            short r2 = (short) r2
            int r3 = android.text.TextUtils.indexOf(r14, r14, r7, r7)
            int r3 = r3 + -27
            int r4 = android.view.KeyEvent.getMaxKeyCode()
            int r4 = r4 >> 16
            r5 = -376809249(0xffffffffe98a58df, float:-2.090643E25)
            int r5 = r5 - r4
            int r4 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r4 = r4 >> 16
            int r4 = r4 + r13
            java.lang.String r1 = m1310(r1, r2, r3, r5, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f906
            int r0 = r0 + 119
            int r1 = r0 % 128
            f905 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x010a
        L_0x0106:
            r1 = r19
            goto L_0x0485
        L_0x010a:
            r1 = 5
            goto L_0x0485
        L_0x010d:
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            int r1 = 81 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r2 = r2 >> 16
            short r2 = (short) r2
            long r3 = android.os.SystemClock.uptimeMillis()
            int r3 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            int r3 = -35 - r3
            r4 = -376809138(0xffffffffe98a594e, float:-2.0906687E25)
            int r5 = android.text.TextUtils.getTrimmedLength(r14)
            int r4 = r4 - r5
            int r5 = android.os.Process.getGidForName(r14)
            int r5 = r5 + r12
            java.lang.String r1 = m1310(r1, r2, r3, r4, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = r23
            goto L_0x0485
        L_0x0144:
            long r1 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)
            int r1 = (r1 > r21 ? 1 : (r1 == r21 ? 0 : -1))
            int r1 = r1 + 21
            byte r1 = (byte) r1
            int r2 = android.view.Gravity.getAbsoluteGravity(r7, r7)
            short r2 = (short) r2
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()
            int r3 = r3 >> 16
            int r3 = r3 + -41
            r4 = -376809257(0xffffffffe98a58d7, float:-2.0906412E25)
            int r5 = android.text.TextUtils.indexOf(r14, r14)
            int r4 = r4 - r5
            long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r5 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            int r11 = r11 - r5
            java.lang.String r1 = m1310(r1, r2, r3, r4, r11)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = r15
            goto L_0x0485
        L_0x017a:
            int r1 = android.view.View.resolveSize(r7, r7)
            int r1 = 72 - r1
            byte r1 = (byte) r1
            long r2 = android.os.Process.getElapsedCpuTime()
            int r2 = (r2 > r21 ? 1 : (r2 == r21 ? 0 : -1))
            int r2 = r2 + -1
            short r2 = (short) r2
            int r3 = android.widget.ExpandableListView.getPackedPositionType(r21)
            int r3 = -29 - r3
            r4 = -376809092(0xffffffffe98a597c, float:-2.0906793E25)
            int r5 = android.graphics.ImageFormat.getBitsPerPixel(r7)
            int r4 = r4 - r5
            r5 = 309533594(0x12731b9a, float:7.67113E-28)
            int r6 = android.graphics.Color.rgb(r7, r7, r7)
            int r5 = r5 - r6
            java.lang.String r1 = m1310(r1, r2, r3, r4, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f905
            int r0 = r0 + 3
            int r1 = r0 % 128
            f906 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x01be
            r1 = 34
            goto L_0x0485
        L_0x01be:
            r1 = r17
            goto L_0x0485
        L_0x01c2:
            int[] r1 = new int[r8]
            r1 = {34439735, 468154247, -207536341, 722315390, -1641493971, 172443992} // fill-array
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r21)
            r3 = 10
            int r2 = 10 - r2
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f905
            int r0 = r0 + 103
            int r0 = r0 % 128
            f906 = r0
            goto L_0x0106
        L_0x01e7:
            r1 = 10
            int[] r1 = new int[r1]
            r1 = {-266120197, 238602772, 518374967, 1292534138, 260731796, 907676804, 1316327792, 2094294667, 825317801, -230368705} // fill-array
            int r2 = android.os.Process.getGidForName(r14)
            r3 = 18
            int r14 = 18 - r2
            java.lang.String r1 = m1312((int[]) r1, (int) r14)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f905
            int r0 = r0 + 41
            int r0 = r0 % 128
            f906 = r0
            r1 = 7
            goto L_0x0485
        L_0x020f:
            int[] r1 = new int[r9]
            r1 = {-1219586438, 556542129, -1014026188, -1643447991, 856117304, 1767053082, 1028656299, 256782432, 319271679, -1090116620, -1173820443, -2026519044} // fill-array
            r2 = 48
            char r2 = android.text.AndroidCharacter.getMirror(r2)
            int r2 = 71 - r2
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = r9
            goto L_0x0485
        L_0x022d:
            r1 = 1138582503(0x43dd63e7, float:442.7805)
            r2 = 1795117259(0x6aff50cb, float:1.5432881E26)
            r3 = -673173576(0xffffffffd7e02fb8, float:-4.9299111E14)
            r4 = -252525684(0xfffffffff0f2c38c, float:-6.010542E29)
            int[] r1 = new int[]{r3, r4, r1, r2}
            int r2 = android.text.TextUtils.indexOf(r14, r14, r7, r7)
            r3 = 7
            int r2 = 7 - r2
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = r20
            goto L_0x0485
        L_0x0256:
            int[] r1 = new int[r9]
            r1 = {1070273962, -1333744998, 734126091, 282529534, -1152172107, 903254042, 895788152, 1355495445, -698375942, -827259574, -458278376, -1074906245} // fill-array
            int r2 = android.text.TextUtils.getTrimmedLength(r14)
            int r2 = r2 + 21
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = r18
            goto L_0x0485
        L_0x0273:
            int[] r1 = new int[r2]
            r1 = {1794266056, -253162248, -1031426254, -1293251220, 755505342, 687853224, -294916232, 2076336191} // fill-array
            int r2 = android.view.View.resolveSizeAndState(r7, r7, r7)
            int r2 = r2 + 14
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f906
            int r0 = r0 + 121
            int r0 = r0 % 128
            f905 = r0
            r1 = 9
            goto L_0x0485
        L_0x0298:
            int r1 = android.view.View.MeasureSpec.getMode(r7)
            r2 = 48
            int r1 = 48 - r1
            byte r1 = (byte) r1
            int r2 = android.text.TextUtils.getOffsetAfter(r14, r7)
            short r2 = (short) r2
            int r3 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r3 = r3 >> 24
            int r3 = r3 + -35
            int r4 = android.view.KeyEvent.getMaxKeyCode()
            int r4 = r4 >> 16
            r5 = -376809227(0xffffffffe98a58f5, float:-2.0906481E25)
            int r5 = r5 - r4
            r4 = 48
            int r4 = android.text.TextUtils.indexOf(r14, r4, r7)
            int r4 = r4 + r11
            java.lang.String r1 = m1310(r1, r2, r3, r5, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r15
            if (r0 == r15) goto L_0x0483
            r1 = r8
            goto L_0x0485
        L_0x02d1:
            int r1 = android.view.MotionEvent.axisFromString(r14)
            int r1 = r1 + -37
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getPressedStateDuration()
            int r2 = r2 >> 16
            short r2 = (short) r2
            int r3 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r3 = r3 >> 16
            int r3 = -48 - r3
            r4 = -376809258(0xffffffffe98a58d6, float:-2.090641E25)
            int r5 = android.view.View.MeasureSpec.getSize(r7)
            int r4 = r4 - r5
            r5 = 326310791(0x13731b87, float:3.0684484E-27)
            int r6 = android.view.View.MeasureSpec.getMode(r7)
            int r5 = r5 - r6
            java.lang.String r1 = m1310(r1, r2, r3, r4, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f905
            int r0 = r0 + 97
            int r0 = r0 % 128
            f906 = r0
            r1 = r7
            goto L_0x0485
        L_0x0310:
            long r3 = android.widget.ExpandableListView.getPackedPositionForGroup(r7)
            int r1 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            int r1 = -73 - r1
            byte r1 = (byte) r1
            int r3 = android.text.TextUtils.getCapsMode(r14, r7, r7)
            short r3 = (short) r3
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()
            int r4 = r4 >> 16
            int r4 = r4 + -35
            int r5 = android.view.ViewConfiguration.getScrollBarSize()
            int r2 = r5 >> 8
            r5 = -376809191(0xffffffffe98a5919, float:-2.0906564E25)
            int r2 = r2 + r5
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            r6 = 326310808(0x13731b98, float:3.0684517E-27)
            int r5 = r5 + r6
            java.lang.String r1 = m1310(r1, r3, r4, r2, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = 11
            goto L_0x0485
        L_0x034c:
            int[] r1 = new int[r9]
            r1 = {1794266056, -253162248, -1031426254, -1293251220, 755505342, 687853224, 34439735, 468154247, -207536341, 722315390, -1641493971, 172443992} // fill-array
            int r3 = android.graphics.Color.blue(r7)
            int r3 = r3 + 22
            java.lang.String r1 = m1312((int[]) r1, (int) r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = r2
            goto L_0x0485
        L_0x0368:
            r1 = 10
            int[] r1 = new int[r1]
            r1 = {-1957626383, -895646532, -778658919, -735910158, -413366198, -1624509487, -1958040223, -511464692, 529982994, -1886488535} // fill-array
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> 16
            int r2 = r2 + 20
            java.lang.String r1 = m1312((int[]) r1, (int) r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = 14
            goto L_0x0485
        L_0x0389:
            int r1 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r1 = r1 >> 16
            int r1 = 91 - r1
            byte r1 = (byte) r1
            int r2 = android.graphics.Color.green(r7)
            short r2 = (short) r2
            int r3 = android.graphics.Color.red(r7)
            int r3 = -30 - r3
            r4 = -376809110(0xffffffffe98a596a, float:-2.090675E25)
            int r5 = android.view.KeyEvent.getDeadChar(r7, r7)
            int r5 = r5 + r4
            r4 = 326310793(0x13731b89, float:3.0684488E-27)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r7)
            int r4 = r4 - r6
            java.lang.String r1 = m1310(r1, r2, r3, r5, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f905
            int r0 = r0 + 101
            int r1 = r0 % 128
            f906 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x03cb
            r1 = 29
            goto L_0x0485
        L_0x03cb:
            r1 = 20
            goto L_0x0485
        L_0x03cf:
            int r3 = android.graphics.Color.blue(r7)
            int r3 = r3 + -51
            byte r3 = (byte) r3
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r4 >> 8
            short r2 = (short) r2
            int r4 = android.view.View.getDefaultSize(r7, r7)
            int r4 = r4 + -10
            float r5 = android.graphics.PointF.length(r1, r1)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r5 = -376809177(0xffffffffe98a5927, float:-2.0906597E25)
            int r1 = r1 + r5
            int r5 = android.view.View.MeasureSpec.getMode(r7)
            int r5 = r5 + r13
            java.lang.String r1 = m1310(r3, r2, r4, r1, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            int r0 = f906
            r1 = 105(0x69, float:1.47E-43)
            int r0 = r0 + r1
            int r1 = r0 % 128
            f905 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0411
            r1 = 26
            goto L_0x0485
        L_0x0411:
            r1 = 13
            goto L_0x0485
        L_0x0414:
            r1 = 10
            int r2 = android.text.TextUtils.getOffsetBefore(r14, r7)
            int r2 = r2 + -4
            byte r2 = (byte) r2
            int r3 = android.view.View.MeasureSpec.getMode(r7)
            short r3 = (short) r3
            long r4 = android.os.SystemClock.currentThreadTimeMillis()
            r8 = -1
            int r4 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            int r4 = -26 - r4
            r5 = -393586429(0xffffffffe88a5903, float:-5.2266284E24)
            int r6 = android.graphics.Color.rgb(r7, r7, r7)
            int r5 = r5 - r6
            int r6 = android.view.ViewConfiguration.getLongPressTimeout()
            int r6 = r6 >> 16
            r8 = 326310808(0x13731b98, float:3.0684517E-27)
            int r8 = r8 - r6
            java.lang.String r2 = m1310(r2, r3, r4, r5, r8)
            java.lang.String r2 = r2.intern()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0483
            goto L_0x0485
        L_0x044d:
            int r1 = android.view.MotionEvent.axisFromString(r14)
            int r1 = 78 - r1
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r2 = r3 >> 8
            short r2 = (short) r2
            long r3 = android.os.SystemClock.uptimeMillis()
            int r3 = (r3 > r21 ? 1 : (r3 == r21 ? 0 : -1))
            int r3 = -33 - r3
            r4 = -376809126(0xffffffffe98a595a, float:-2.0906714E25)
            r5 = 48
            int r6 = android.text.TextUtils.indexOf(r14, r5, r7)
            int r4 = r4 - r6
            int r5 = android.text.TextUtils.lastIndexOf(r14, r5, r7)
            int r5 = r5 + r12
            java.lang.String r1 = m1310(r1, r2, r3, r4, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0483
            r1 = 19
            goto L_0x0485
        L_0x0483:
            r1 = r16
        L_0x0485:
            switch(r1) {
                case 0: goto L_0x04d7;
                case 1: goto L_0x04d4;
                case 2: goto L_0x04d1;
                case 3: goto L_0x04ce;
                case 4: goto L_0x04cb;
                case 5: goto L_0x04cb;
                case 6: goto L_0x04c8;
                case 7: goto L_0x04c5;
                case 8: goto L_0x04c2;
                case 9: goto L_0x04bf;
                case 10: goto L_0x04bc;
                case 11: goto L_0x04b9;
                case 12: goto L_0x04b6;
                case 13: goto L_0x04b6;
                case 14: goto L_0x04b3;
                case 15: goto L_0x04b0;
                case 16: goto L_0x04ad;
                case 17: goto L_0x04aa;
                case 18: goto L_0x04a7;
                case 19: goto L_0x04a4;
                case 20: goto L_0x0492;
                case 21: goto L_0x048f;
                case 22: goto L_0x048a;
                default: goto L_0x0488;
            }
        L_0x0488:
            r0 = 0
            return r0
        L_0x048a:
            java.lang.Class r0 = com.ironsource.adqualitysdk.sdk.i.am.m496()
            return r0
        L_0x048f:
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.bn$b> r0 = com.ironsource.adqualitysdk.sdk.i.bn.b.class
            return r0
        L_0x0492:
            java.lang.Class<com.facebook.ads.internal.view.component.CircularProgressView> r0 = com.facebook.ads.internal.view.component.CircularProgressView.class
            int r1 = f905
            int r1 = r1 + 111
            int r2 = r1 % 128
            f906 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x04a3
            r1 = 27
            int r1 = r1 / r7
        L_0x04a3:
            return r0
        L_0x04a4:
            java.lang.Class<com.facebook.ads.NativeAdListener> r0 = com.facebook.ads.NativeAdListener.class
            return r0
        L_0x04a7:
            java.lang.Class<com.facebook.ads.NativeAdView> r0 = com.facebook.ads.NativeAdView.class
            return r0
        L_0x04aa:
            java.lang.Class<com.facebook.ads.NativeAd> r0 = com.facebook.ads.NativeAd.class
            return r0
        L_0x04ad:
            java.lang.Class<com.facebook.ads.NativeBannerAd> r0 = com.facebook.ads.NativeBannerAd.class
            return r0
        L_0x04b0:
            java.lang.Class<com.facebook.ads.NativeAdBase> r0 = com.facebook.ads.NativeAdBase.class
            return r0
        L_0x04b3:
            java.lang.Class<com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory> r0 = com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory.class
            return r0
        L_0x04b6:
            java.lang.Class<com.facebook.ads.AudienceNetworkActivity> r0 = com.facebook.ads.AudienceNetworkActivity.class
            return r0
        L_0x04b9:
            java.lang.Class<com.facebook.ads.RewardedVideoAd> r0 = com.facebook.ads.RewardedVideoAd.class
            return r0
        L_0x04bc:
            java.lang.Class<com.facebook.ads.RewardedVideoAdListener> r0 = com.facebook.ads.RewardedVideoAdListener.class
            return r0
        L_0x04bf:
            java.lang.Class<com.facebook.ads.InterstitialAd> r0 = com.facebook.ads.InterstitialAd.class
            return r0
        L_0x04c2:
            java.lang.Class<com.facebook.ads.InterstitialAdListener> r0 = com.facebook.ads.InterstitialAdListener.class
            return r0
        L_0x04c5:
            java.lang.Class<com.facebook.ads.internal.DisplayAdController> r0 = com.facebook.ads.internal.DisplayAdController.class
            return r0
        L_0x04c8:
            java.lang.Class<com.facebook.ads.internal.protocol.AdPlacementType> r0 = com.facebook.ads.internal.protocol.AdPlacementType.class
            return r0
        L_0x04cb:
            java.lang.Class<com.facebook.ads.AdView> r0 = com.facebook.ads.AdView.class
            return r0
        L_0x04ce:
            java.lang.Class<com.facebook.ads.AdListener> r0 = com.facebook.ads.AdListener.class
            return r0
        L_0x04d1:
            java.lang.Class<com.facebook.ads.AdError> r0 = com.facebook.ads.AdError.class
            return r0
        L_0x04d4:
            java.lang.Class<com.facebook.ads.internal.adapters.AdAdapter> r0 = com.facebook.ads.internal.adapters.AdAdapter.class
            return r0
        L_0x04d7:
            java.lang.Class<com.facebook.ads.Ad> r0 = com.facebook.ads.Ad.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bn.m1323(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m1321(InterstitialAd interstitialAd, InterstitialAdListener interstitialAdListener) {
        int i = f906 + Sdk$SDKError.Reason.TPAT_ERROR_VALUE;
        f905 = i % 128;
        int i2 = i % 2;
        interstitialAd.setAdListener(interstitialAdListener);
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static AdPlacementType m1319(AdAdapter adAdapter) {
        f906 = (f905 + 99) % 128;
        AdPlacementType placementType = adAdapter.getPlacementType();
        f905 = (f906 + 21) % 128;
        return placementType;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m1311(AdView adView) {
        f906 = (f905 + 5) % 128;
        String placementId = adView.getPlacementId();
        f906 = (f905 + 51) % 128;
        return placementId;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m1310(byte b2, short s, int i, int i2, int i3) {
        String obj;
        synchronized (k.f2855) {
            try {
                StringBuilder sb = new StringBuilder();
                int i4 = f911;
                int i5 = i + i4;
                int i6 = 0;
                if (i5 == -1) {
                    i6 = 1;
                }
                if (i6 != 0) {
                    byte[] bArr = f909;
                    if (bArr != null) {
                        i5 = (byte) (bArr[f908 + i2] + i4);
                    } else {
                        i5 = (short) (f907[f908 + i2] + i4);
                    }
                }
                if (i5 > 0) {
                    k.f2858 = ((i2 + i5) - 2) + f908 + i6;
                    k.f2856 = b2;
                    char c = (char) (i3 + f910);
                    k.f2859 = c;
                    sb.append(c);
                    k.f2857 = k.f2859;
                    k.f2860 = 1;
                    while (k.f2860 < i5) {
                        byte[] bArr2 = f909;
                        if (bArr2 != null) {
                            int i7 = k.f2858;
                            k.f2858 = i7 - 1;
                            k.f2859 = (char) (k.f2857 + (((byte) (bArr2[i7] + s)) ^ k.f2856));
                        } else {
                            short[] sArr = f907;
                            int i8 = k.f2858;
                            k.f2858 = i8 - 1;
                            k.f2859 = (char) (k.f2857 + (((short) (sArr[i8] + s)) ^ k.f2856));
                        }
                        sb.append(k.f2859);
                        k.f2857 = k.f2859;
                        k.f2860++;
                    }
                }
                obj = sb.toString();
            } finally {
            }
        }
        return obj;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static String m1312(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f904.clone();
                d.f1606 = 0;
                while (true) {
                    int i2 = d.f1606;
                    if (i2 < iArr.length) {
                        int i3 = iArr[i2];
                        char c = (char) (i3 >> 16);
                        cArr[0] = c;
                        char c2 = (char) i3;
                        cArr[1] = c2;
                        char c3 = (char) (iArr[i2 + 1] >> 16);
                        cArr[2] = c3;
                        char c4 = (char) iArr[i2 + 1];
                        cArr[3] = c4;
                        d.f1609 = (c << 16) + c2;
                        d.f1607 = (c3 << 16) + c4;
                        d.m2565(iArr2);
                        for (int i4 = 0; i4 < 16; i4++) {
                            int i5 = d.f1609 ^ iArr2[i4];
                            d.f1609 = i5;
                            int r7 = d.m2564(i5) ^ d.f1607;
                            int i6 = d.f1609;
                            d.f1609 = r7;
                            d.f1607 = i6;
                        }
                        int i7 = d.f1609;
                        int i8 = d.f1607;
                        d.f1609 = i8;
                        d.f1607 = i7;
                        int i9 = i7 ^ iArr2[16];
                        d.f1607 = i9;
                        int i10 = i8 ^ iArr2[17];
                        d.f1609 = i10;
                        cArr[0] = (char) (i10 >>> 16);
                        cArr[1] = (char) i10;
                        cArr[2] = (char) (i9 >>> 16);
                        cArr[3] = (char) i9;
                        d.m2565(iArr2);
                        int i11 = d.f1606;
                        cArr2[i11 << 1] = cArr[0];
                        cArr2[(i11 << 1) + 1] = cArr[1];
                        cArr2[(i11 << 1) + 2] = cArr[2];
                        cArr2[(i11 << 1) + 3] = cArr[3];
                        d.f1606 = i11 + 2;
                    } else {
                        str = new String(cArr2, 0, i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private WeakHashMap<View, WeakReference<Object>> m1316(WeakHashMap<View, WeakReference<Object>> weakHashMap, ch chVar) {
        b bVar = new b(weakHashMap, chVar);
        f905 = (f906 + 47) % 128;
        return bVar;
    }
}
