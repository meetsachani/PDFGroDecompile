package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.TJSplitWebView;
import com.tapjoy.Tapjoy;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ce extends bg {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f1252 = '\u0006';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static int[] f1253 = {-1832991700, -1271061845, -1256523278, -800769962, 2144407180, 1758547183, -17435220, -876523492, 833547339, -54632056, -545200866, -1000302033, 590793179, -1817785845, 927544906, -1422408457, -1403340660, 874454846};

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1254 = 0;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char[] f1255 = {'T', 'J', 'A', 'd', 'U', 'n', 'i', 't', 'c', 'v', 'y', 'o', 'm', '.', 'a', 'p', 'j', 'C', 'e', 'P', 'l', 'D', 'B', 'r', 'w', 's', 'M', 'V', 'W', 'b', 'L', 'u', 'S', 'g', 'X', 'Y'};

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f1256 = 1;

    public ce(String str) {
        super(str);
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static String m2056(TJPlacementData tJPlacementData) {
        f1254 = (f1256 + 65) % 128;
        String httpResponse = tJPlacementData.getHttpResponse();
        int i = f1256 + 37;
        f1254 = i % 128;
        if (i % 2 != 0) {
            int i2 = 75 / 0;
        }
        return httpResponse;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static /* synthetic */ void m2059(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i = f1254 + 23;
        f1256 = i % 128;
        int i2 = i % 2;
        m2072(tJPlacement, tJPlacementVideoListener);
        if (i2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m2060(TJPlacement tJPlacement) {
        f1256 = (f1254 + 81) % 128;
        String r1 = m2062(tJPlacement);
        f1254 = (f1256 + 47) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m2063(TJPlacementData tJPlacementData) {
        f1254 = (f1256 + 105) % 128;
        String r1 = m2070(tJPlacementData);
        f1256 = (f1254 + 71) % 128;
        return r1;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ TJPlacementListener m2065(TJPlacement tJPlacement) {
        f1254 = (f1256 + 57) % 128;
        TJPlacementListener r2 = m2057(tJPlacement);
        int i = f1256 + 21;
        f1254 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ TJPlacementVideoListener m2069(TJPlacement tJPlacement) {
        int i = f1254 + 95;
        f1256 = i % 128;
        if (i % 2 != 0) {
            TJPlacementVideoListener r2 = m2055(tJPlacement);
            int i2 = f1256 + 45;
            f1254 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 55 / 0;
            }
            return r2;
        }
        m2055(tJPlacement);
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static TJPlacementVideoListener m2055(TJPlacement tJPlacement) {
        f1254 = (f1256 + 109) % 128;
        TJPlacementVideoListener videoListener = tJPlacement.getVideoListener();
        int i = f1256 + 69;
        f1254 = i % 128;
        if (i % 2 == 0) {
            return videoListener;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m2058(TJPlacementData tJPlacementData) {
        f1254 = (f1256 + 15) % 128;
        String placementName = tJPlacementData.getPlacementName();
        int i = f1254 + 119;
        f1256 = i % 128;
        if (i % 2 != 0) {
            return placementName;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static /* synthetic */ String m2061(TJPlacementData tJPlacementData) {
        f1254 = (f1256 + 13) % 128;
        String r2 = m2056(tJPlacementData);
        int i = f1256 + 119;
        f1254 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static /* synthetic */ String m2064(TJSplitWebView tJSplitWebView) {
        int i = f1256 + 109;
        f1254 = i % 128;
        if (i % 2 == 0) {
            return m2071(tJSplitWebView);
        }
        m2071(tJSplitWebView);
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m2067(TJPlacementData tJPlacementData) {
        f1254 = (f1256 + 71) % 128;
        String r1 = m2058(tJPlacementData);
        f1256 = (f1254 + 81) % 128;
        return r1;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2075() {
        int i = f1254 + 111;
        f1256 = i % 128;
        if (i % 2 != 0) {
            String version = Tapjoy.getVersion();
            int i2 = f1256 + 67;
            f1254 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 58 / 0;
            }
            return version;
        }
        Tapjoy.getVersion();
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static TJPlacementListener m2057(TJPlacement tJPlacement) {
        int i = f1254 + 117;
        f1256 = i % 128;
        if (i % 2 != 0) {
            TJPlacementListener listener = tJPlacement.getListener();
            int i2 = f1256 + 27;
            f1254 = i2 % 128;
            if (i2 % 2 == 0) {
                return listener;
            }
            throw null;
        }
        tJPlacement.getListener();
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2066(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f1255     // Catch:{ all -> 0x001e }
            char r2 = f1252     // Catch:{ all -> 0x001e }
            char[] r3 = new char[r10]     // Catch:{ all -> 0x001e }
            int r4 = r10 % 2
            if (r4 == 0) goto L_0x0021
            int r10 = r10 + -1
            char r4 = r9[r10]     // Catch:{ all -> 0x001e }
            int r4 = r4 - r8
            char r4 = (char) r4     // Catch:{ all -> 0x001e }
            r3[r10] = r4     // Catch:{ all -> 0x001e }
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x00e8
        L_0x0021:
            r4 = 1
            if (r10 <= r4) goto L_0x00e1
            r5 = 0
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
        L_0x0027:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            if (r5 >= r10) goto L_0x00e1
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2369 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r5 = r9[r5]     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2367 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x004f
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + r4
            char r6 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r6 = r6 - r8
            char r6 = (char) r6     // Catch:{ all -> 0x001e }
            r3[r5] = r6     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x004f:
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2369     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 / r2
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            char r5 = com.ironsource.adqualitysdk.sdk.i.i.f2367     // Catch:{ all -> 0x001e }
            int r5 = r5 % r2
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x0092
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2368 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2366 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x0092:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            if (r5 != r6) goto L_0x00c1
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2364 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.Wja3o2vx62(r5, r2, r4, r2)     // Catch:{ all -> 0x001e }
            com.ironsource.adqualitysdk.sdk.i.i.f2363 = r5     // Catch:{ all -> 0x001e }
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            goto L_0x00d9
        L_0x00c1:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2368     // Catch:{ all -> 0x001e }
            int r5 = r5 * r2
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2363     // Catch:{ all -> 0x001e }
            int r5 = r5 + r6
            int r6 = com.ironsource.adqualitysdk.sdk.i.i.f2366     // Catch:{ all -> 0x001e }
            int r6 = r6 * r2
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2364     // Catch:{ all -> 0x001e }
            int r6 = r6 + r7
            int r7 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            char r5 = r1[r5]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
            int r7 = r7 + 1
            char r5 = r1[r6]     // Catch:{ all -> 0x001e }
            r3[r7] = r5     // Catch:{ all -> 0x001e }
        L_0x00d9:
            int r5 = com.ironsource.adqualitysdk.sdk.i.i.f2370     // Catch:{ all -> 0x001e }
            int r5 = r5 + 2
            com.ironsource.adqualitysdk.sdk.i.i.f2370 = r5     // Catch:{ all -> 0x001e }
            goto L_0x0027
        L_0x00e1:
            java.lang.String r8 = new java.lang.String     // Catch:{ all -> 0x001e }
            r8.<init>(r3)     // Catch:{ all -> 0x001e }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return r8
        L_0x00e8:
            monitor-exit(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ce.m2066(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2070(TJPlacementData tJPlacementData) {
        int i = f1256 + 39;
        f1254 = i % 128;
        if (i % 2 == 0) {
            return tJPlacementData.getUrl();
        }
        tJPlacementData.getUrl();
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m2073() {
        HashMap hashMap = new HashMap();
        hashMap.put(m2068(new int[]{459920644, -1422124477, -65989670, -112633383, -1408402046, -649397006, -1038326330, -248712669}, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 16).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2077(List<Object> list, ch chVar) {
                return ce.m2067((TJPlacementData) list.get(0));
            }
        });
        hashMap.put(m2066((byte) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + Sdk$SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE), "\u001e\u0015\n\u0001\u0012\u0015", TextUtils.indexOf("", "") + 6).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2080(List<Object> list, ch chVar) {
                return ce.m2063((TJPlacementData) list.get(0));
            }
        });
        hashMap.put(m2068(new int[]{1313902396, -103693904, 270934848, 855532280, 808278591, 418902013, 444695141, 1214535014}, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 15).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2076(List<Object> list, ch chVar) {
                return ce.m2061((TJPlacementData) list.get(0));
            }
        });
        hashMap.put(m2068(new int[]{843312343, 66431621, 389096977, 175060994}, Gravity.getAbsoluteGravity(0, 0) + 7).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2078(List<Object> list, ch chVar) {
                return ce.m2060((TJPlacement) list.get(0));
            }
        });
        hashMap.put(m2066((byte) (55 - ImageFormat.getBitsPerPixel(0)), "\u001e\u0015\u0006\u001f\u0007\u0018\u0006\u0013\u0000\u0017ª", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 11).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2079(List<Object> list, ch chVar) {
                return ce.m2065((TJPlacement) list.get(0));
            }
        });
        hashMap.put(m2068(new int[]{-1493386152, 1708884378, -450822548, -504246282, 403891856, 466653388, 525083607, 2032251586}, (ViewConfiguration.getScrollBarSize() >> 8) + 16).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2083(List<Object> list, ch chVar) {
                return ce.m2069((TJPlacement) list.get(0));
            }
        });
        hashMap.put(m2068(new int[]{-1416007910, 396799033, -450822548, -504246282, 403891856, 466653388, 525083607, 2032251586}, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 16).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2082(List<Object> list, ch chVar) {
                ce.m2059((TJPlacement) list.get(0), (TJPlacementVideoListener) list.get(1));
                return null;
            }
        });
        hashMap.put(m2066((byte) ((ViewConfiguration.getTouchSlop() >> 8) + 53), "\u001e\u0015\u0006\u001f\r\u001a\n\u0001\u0012\u0015", 10 - KeyEvent.getDeadChar(0, 0)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m2081(List<Object> list, ch chVar) {
                return ce.m2064((TJSplitWebView) list.get(0));
            }
        });
        f1256 = (f1254 + 49) % 128;
        return hashMap;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x03ef, code lost:
        return com.tapjoy.TJAdUnitJSBridge.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x03f2, code lost:
        return com.tapjoy.TJPlacementVideoListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x03f5, code lost:
        r0 = com.tapjoy.TJAdUnit.TJAdUnitVideoListener.class;
        f1254 = (f1256 + 69) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x03ff, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0400, code lost:
        return com.tapjoy.TJAdUnit.TJAdUnitWebViewListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0403, code lost:
        return com.tapjoy.TJVideoListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0406, code lost:
        return com.tapjoy.TJPlacementListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0409, code lost:
        return com.tapjoy.TJAdUnit.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x040c, code lost:
        return com.tapjoy.TJWebView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x040f, code lost:
        return com.tapjoy.mraid.view.MraidView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0412, code lost:
        return com.tapjoy.mraid.view.Browser.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0415, code lost:
        return com.tapjoy.mraid.view.ActionHandler.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0418, code lost:
        return com.tapjoy.TJPlacementData.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x041b, code lost:
        return com.tapjoy.TJContentActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x041e, code lost:
        return com.tapjoy.TJAdUnitActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x009c, code lost:
        r1 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x03db, code lost:
        switch(r1) {
            case 0: goto L_0x041e;
            case 1: goto L_0x041e;
            case 2: goto L_0x041b;
            case 3: goto L_0x041b;
            case 4: goto L_0x0418;
            case 5: goto L_0x0415;
            case 6: goto L_0x0415;
            case 7: goto L_0x0412;
            case 8: goto L_0x0412;
            case 9: goto L_0x040f;
            case 10: goto L_0x040f;
            case 11: goto L_0x040c;
            case 12: goto L_0x040c;
            case 13: goto L_0x0409;
            case 14: goto L_0x0406;
            case 15: goto L_0x0403;
            case 16: goto L_0x0400;
            case 17: goto L_0x03f5;
            case 18: goto L_0x03f2;
            case 19: goto L_0x03ef;
            case 20: goto L_0x03ec;
            case 21: goto L_0x03e9;
            case 22: goto L_0x03e6;
            case 23: goto L_0x03e3;
            case 24: goto L_0x03e0;
            case 25: goto L_0x03e0;
            default: goto L_0x03de;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x03de, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x03e0, code lost:
        return com.tapjoy.TJSplitWebView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x03e3, code lost:
        return com.tapjoy.TJAwardCurrencyListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x03e6, code lost:
        return com.tapjoy.TJActionRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x03e9, code lost:
        return com.tapjoy.TJPlacement.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x03ec, code lost:
        return com.tapjoy.TJCurrency.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m2074(java.lang.String r25) {
        /*
            r24 = this;
            r0 = r25
            r3 = 12
            r4 = 11
            r5 = 6
            r6 = 16
            r7 = 14
            r8 = 10
            r9 = 8
            int r10 = r25.hashCode()
            r12 = 21
            r13 = 3
            r14 = 23
            r16 = 15
            r17 = 24
            r18 = 22
            r19 = 9
            r20 = 1
            r11 = 48
            r21 = 2
            r22 = 0
            java.lang.String r1 = ""
            r15 = 0
            r2 = 0
            switch(r10) {
                case -1983375197: goto L_0x03be;
                case -1687314074: goto L_0x039f;
                case -1640254126: goto L_0x037c;
                case -1628534628: goto L_0x035a;
                case -1429063965: goto L_0x0333;
                case -1414965228: goto L_0x0310;
                case -1147119309: goto L_0x02e3;
                case -872754855: goto L_0x02ba;
                case -721136035: goto L_0x029a;
                case -668579974: goto L_0x0268;
                case -593336436: goto L_0x0247;
                case -217417742: goto L_0x0221;
                case 178410181: goto L_0x0204;
                case 206635148: goto L_0x01e3;
                case 268330895: goto L_0x01b7;
                case 327820672: goto L_0x018b;
                case 705136807: goto L_0x0168;
                case 741045788: goto L_0x0147;
                case 832039888: goto L_0x0126;
                case 906946425: goto L_0x0101;
                case 1317517621: goto L_0x00dd;
                case 1504750787: goto L_0x00bc;
                case 1519750415: goto L_0x009f;
                case 1815593736: goto L_0x0075;
                case 1891461874: goto L_0x0055;
                case 2041573826: goto L_0x0031;
                default: goto L_0x002f;
            }
        L_0x002f:
            goto L_0x03da
        L_0x0031:
            float r1 = android.media.AudioTrack.getMinVolume()
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            int r1 = 30 - r1
            byte r1 = (byte) r1
            float r2 = android.graphics.PointF.length(r15, r15)
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            int r2 = 28 - r2
            java.lang.String r3 = "\t\u0006\r\u000e\b\r\u0010\u0011\u0006\u000b\f\u0001\u0005\r\u0011\u000b\u0006\u0013\u0001\u000b\b\u000e\b\u0007\n\u0007\b\u000b"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r13
            goto L_0x03db
        L_0x0055:
            int r1 = android.text.TextUtils.getTrimmedLength(r1)
            int r1 = 29 - r1
            byte r1 = (byte) r1
            int r2 = android.view.View.resolveSize(r2, r2)
            int r12 = r12 - r2
            java.lang.String r2 = "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0018\t\u0000\u0015\u0006#\u0007\u0018\u0006\u0013\u0000\u0017"
            java.lang.String r1 = m2066(r1, r2, r12)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = 17
            goto L_0x03db
        L_0x0075:
            float r1 = android.util.TypedValue.complexToFraction(r2, r15, r15)
            int r1 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            int r1 = r1 + 70
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r2 = r2 >> r6
            r3 = 7
            int r2 = r2 + r3
            java.lang.String r4 = "\u0017\u0012\u0006\u001d\u0018\u0013¸"
            java.lang.String r1 = m2066(r1, r4, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1256
            int r0 = r0 + r13
            int r0 = r0 % 128
            f1254 = r0
        L_0x009c:
            r1 = r3
            goto L_0x03db
        L_0x009f:
            int[] r1 = new int[r5]
            r1 = {-1723430081, -235208914, -193177009, -496832962, 968247477, -1687914238} // fill-array
            float r2 = android.util.TypedValue.complexToFloat(r2)
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            int r4 = r4 - r2
            java.lang.String r1 = m2068(r1, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r12
            goto L_0x03db
        L_0x00bc:
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r22)
            int r1 = 98 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r2 = r2 >> r6
            int r2 = r2 + 9
            java.lang.String r3 = "\u0001\u0002\u0018\u0016\u0018\u001c\f\u0018Ú"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r4
            goto L_0x03db
        L_0x00dd:
            int r1 = android.os.Process.myTid()
            int r1 = r1 >> 22
            int r1 = 38 - r1
            byte r1 = (byte) r1
            float r2 = android.util.TypedValue.complexToFloat(r2)
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            int r2 = r2 + r7
            java.lang.String r3 = "\u0001\u0002!\u000e\u0012\b\n\u0019\u0017\u0018\u0018\t\u0018\u001e"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r17
            goto L_0x03db
        L_0x0101:
            int[] r1 = new int[r9]
            r1 = {118132382, -596835296, -500272232, 316079474, 1717748346, 2103311115, 1798478896, 1935420994} // fill-array
            char r2 = android.text.AndroidCharacter.getMirror(r11)
            int r2 = 63 - r2
            java.lang.String r1 = m2068(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1256
            int r0 = r0 + 89
            int r0 = r0 % 128
            f1254 = r0
            r1 = r16
            goto L_0x03db
        L_0x0126:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> r6
            int r1 = 50 - r1
            byte r1 = (byte) r1
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r22)
            int r2 = r2 + 24
            java.lang.String r3 = "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\u0018\u0016\u0018\u001c\f\u0018\u001e\u0000\u0007\u0018\u0006\u0013\u0000\u0017¤"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r6
            goto L_0x03db
        L_0x0147:
            int r1 = android.view.View.resolveSize(r2, r2)
            int r1 = r1 + 58
            byte r1 = (byte) r1
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r2)
            int r2 = 26 - r2
            java.lang.String r3 = "\t\u0006\r\u000e\b\r\u0010\u0011\u0006\u000b\f\u0001\u0002\u0003\u0004\u0005\u0000\u000b\b\u0001\t\b\u0007\n\u0007\b³"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r20
            goto L_0x03db
        L_0x0168:
            long r1 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r1 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            int r1 = r1 + 113
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> r6
            int r8 = r8 - r2
            java.lang.String r2 = "\u0001\u0002\r#ää\u0017\u0000\t\u000b"
            java.lang.String r1 = m2066(r1, r2, r8)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = 20
            goto L_0x03db
        L_0x018b:
            int[] r3 = new int[r3]
            r3 = {-1723430081, -235208914, -193177009, -496832962, 1938445209, 1065630825, -450822548, -504246282, 403891856, 466653388, 525083607, 2032251586} // fill-array
            int r1 = android.text.TextUtils.lastIndexOf(r1, r11, r2, r2)
            int r14 = r14 - r1
            java.lang.String r1 = m2068(r3, r14)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1256
            int r0 = r0 + 125
            int r1 = r0 % 128
            f1254 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x01b3
            r1 = 65
            goto L_0x03db
        L_0x01b3:
            r1 = 18
            goto L_0x03db
        L_0x01b7:
            int[] r3 = new int[r9]
            r3 = {-1539503622, 693361464, -837785870, -501562700, 1508187754, 292546442, -459505395, 1911132708} // fill-array
            int r1 = android.text.TextUtils.getOffsetBefore(r1, r2)
            int r6 = r6 - r1
            java.lang.String r1 = m2068(r3, r6)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1256
            int r0 = r0 + 37
            int r1 = r0 % 128
            f1254 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x01df
            r1 = 72
            goto L_0x03db
        L_0x01df:
            r1 = 19
            goto L_0x03db
        L_0x01e3:
            int r1 = android.view.ViewConfiguration.getEdgeSlop()
            int r1 = r1 >> r6
            int r1 = 102 - r1
            byte r1 = (byte) r1
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> r6
            int r3 = r3 + r6
            java.lang.String r4 = "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\b\u000e\b\u0007\n\u0007\b\u000b"
            java.lang.String r1 = m2066(r1, r4, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r2
            goto L_0x03db
        L_0x0204:
            int[] r3 = new int[r7]
            r3 = {-834335329, -1089798845, -2019559079, -839492386, -371749877, -1859473911, 441590976, 1108781690, 513846871, -1206218122, -1261786698, -265166030, -620364763, 522463323} // fill-array
            int r1 = android.text.TextUtils.indexOf(r1, r11, r2)
            int r1 = 24 - r1
            java.lang.String r1 = m2068(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = 25
            goto L_0x03db
        L_0x0221:
            r1 = 18
            int[] r1 = new int[r1]
            r1 = {-834335329, -1089798845, -2019559079, -839492386, -921257082, 2140605159, 1492209953, -724820048, 1958793513, 1872976583, -1476526266, 1522578057, -932488073, -1580176607, 85069739, 659308111, 1278469132, 1054418309} // fill-array
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r22)
            int r2 = r2 + 36
            java.lang.String r1 = m2068(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1254
            int r0 = r0 + 79
            int r0 = r0 % 128
            f1256 = r0
            r1 = r5
            goto L_0x03db
        L_0x0247:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
            int r1 = 122 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r2 = r2 >> r6
            int r2 = 23 - r2
            java.lang.String r3 = "\u0001\u0002\u0000\u001a\u0011\u0014\u0005\u000f#\u0013\u0012\u0013\u0002\u000b\u0006\"\u0007\u0018\u0006\u0013\u0000\u0017ì"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r14
            goto L_0x03db
        L_0x0268:
            int[] r1 = new int[r6]
            r1 = {-834335329, -1089798845, -2019559079, -839492386, -921257082, 2140605159, 1492209953, -724820048, 1958793513, 1872976583, -493158211, 512040753, 556220718, 732874937, -1640319747, 1483958152} // fill-array
            float r2 = android.graphics.PointF.length(r15, r15)
            int r2 = (r2 > r15 ? 1 : (r2 == r15 ? 0 : -1))
            int r2 = 31 - r2
            java.lang.String r1 = m2068(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0287
            goto L_0x03da
        L_0x0287:
            int r0 = f1256
            int r0 = r0 + 35
            int r1 = r0 % 128
            f1254 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0297
            r1 = 112(0x70, float:1.57E-43)
            goto L_0x03db
        L_0x0297:
            r1 = r8
            goto L_0x03db
        L_0x029a:
            int r1 = android.text.TextUtils.getOffsetBefore(r1, r2)
            int r1 = 121 - r1
            byte r1 = (byte) r1
            int r2 = android.view.View.getDefaultSize(r2, r2)
            int r2 = r2 + r9
            java.lang.String r3 = "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = 13
            goto L_0x03db
        L_0x02ba:
            int r1 = android.text.TextUtils.lastIndexOf(r1, r11, r2)
            int r1 = r1 + 13
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> r6
            int r2 = 15 - r2
            java.lang.String r3 = "\u0001\u0002\u0014\u0015\u0014\u000e\u0018\u0012\u0017\u0000\t\u0013\r\bm"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1256
            int r0 = r0 + 1
            int r0 = r0 % 128
            f1254 = r0
            r1 = 4
            goto L_0x03db
        L_0x02e3:
            int[] r1 = new int[r8]
            r1 = {-834335329, -1089798845, -2019559079, -839492386, -371749877, -1859473911, -309647495, -1832154683, 51977901, -567790860} // fill-array
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r2 = r2 >> r6
            r4 = 20
            int r15 = 20 - r2
            java.lang.String r1 = m2068(r1, r15)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1254
            r1 = 25
            int r0 = r0 + r1
            int r1 = r0 % 128
            f1256 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x009c
            r1 = 59
            goto L_0x03db
        L_0x0310:
            int[] r1 = new int[r9]
            r1 = {-1145763308, 876688666, 2065241937, 1577075139, -153001796, -2102641413, -851377980, -1154928948} // fill-array
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r22)
            int r2 = r2 + r7
            java.lang.String r1 = m2068(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            int r0 = f1254
            int r0 = r0 + 117
            int r0 = r0 % 128
            f1256 = r0
            r1 = 5
            goto L_0x03db
        L_0x0333:
            r3 = -16777201(0xffffffffff00000f, float:-1.7014149E38)
            int r2 = android.graphics.Color.rgb(r2, r2, r2)
            int r3 = r3 - r2
            byte r2 = (byte) r3
            int r1 = android.os.Process.getGidForName(r1)
            r3 = 20
            int r1 = r1 + r3
            java.lang.String r3 = "\u0001\u0002\u0014\u0015\u0014\u000e\u0018\u0012\u0017\u0000\u0006\u001f\u0007\u0018\u0006\u0013\u0000\u0017"
            java.lang.String r1 = m2066(r2, r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L_0x0357
            goto L_0x03da
        L_0x0357:
            r1 = r7
            goto L_0x03db
        L_0x035a:
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> r6
            int r1 = 86 - r1
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r2 = r2 >> r6
            int r2 = 9 - r2
            java.lang.String r3 = "\u001d\u0014\f\b\t!\f\u0018Í"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r19
            goto L_0x03db
        L_0x037c:
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r2)
            int r1 = r1 + 90
            byte r1 = (byte) r1
            int r2 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r2 = r2 >> r9
            r3 = 17
            int r11 = 17 - r2
            java.lang.String r2 = "\u0001\u0002\u0017\u0011\u0001\u000b\u0017\u0000\b\u0001\t\b\u0007\n\u0007\bÓ"
            java.lang.String r1 = m2066(r1, r2, r11)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r21
            goto L_0x03db
        L_0x039f:
            int r1 = android.view.View.resolveSize(r2, r2)
            int r1 = 22 - r1
            byte r1 = (byte) r1
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)
            int r2 = 29 - r2
            java.lang.String r3 = "\t\u0006\r\u000e\b\r\u0010\u0011\u0006\u000b\u000e\r\u0014\u0011\t\u0000\u000f\u0007\f\u0018\u0019\f\u0017\u0012\u0006\u001d\u0018\u0013"
            java.lang.String r1 = m2066(r1, r3, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r9
            goto L_0x03db
        L_0x03be:
            int[] r2 = new int[r9]
            r2 = {1895640907, 1582639687, -932488073, -1580176607, 653126546, 369043319, -768176564, 1843854737} // fill-array
            int r1 = android.text.TextUtils.getTrimmedLength(r1)
            int r1 = 15 - r1
            java.lang.String r1 = m2068(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x03da
            r1 = r18
            goto L_0x03db
        L_0x03da:
            r1 = -1
        L_0x03db:
            switch(r1) {
                case 0: goto L_0x041e;
                case 1: goto L_0x041e;
                case 2: goto L_0x041b;
                case 3: goto L_0x041b;
                case 4: goto L_0x0418;
                case 5: goto L_0x0415;
                case 6: goto L_0x0415;
                case 7: goto L_0x0412;
                case 8: goto L_0x0412;
                case 9: goto L_0x040f;
                case 10: goto L_0x040f;
                case 11: goto L_0x040c;
                case 12: goto L_0x040c;
                case 13: goto L_0x0409;
                case 14: goto L_0x0406;
                case 15: goto L_0x0403;
                case 16: goto L_0x0400;
                case 17: goto L_0x03f5;
                case 18: goto L_0x03f2;
                case 19: goto L_0x03ef;
                case 20: goto L_0x03ec;
                case 21: goto L_0x03e9;
                case 22: goto L_0x03e6;
                case 23: goto L_0x03e3;
                case 24: goto L_0x03e0;
                case 25: goto L_0x03e0;
                default: goto L_0x03de;
            }
        L_0x03de:
            r0 = 0
            return r0
        L_0x03e0:
            java.lang.Class<com.tapjoy.TJSplitWebView> r0 = com.tapjoy.TJSplitWebView.class
            return r0
        L_0x03e3:
            java.lang.Class<com.tapjoy.TJAwardCurrencyListener> r0 = com.tapjoy.TJAwardCurrencyListener.class
            return r0
        L_0x03e6:
            java.lang.Class<com.tapjoy.TJActionRequest> r0 = com.tapjoy.TJActionRequest.class
            return r0
        L_0x03e9:
            java.lang.Class<com.tapjoy.TJPlacement> r0 = com.tapjoy.TJPlacement.class
            return r0
        L_0x03ec:
            java.lang.Class<com.tapjoy.TJCurrency> r0 = com.tapjoy.TJCurrency.class
            return r0
        L_0x03ef:
            java.lang.Class<com.tapjoy.TJAdUnitJSBridge> r0 = com.tapjoy.TJAdUnitJSBridge.class
            return r0
        L_0x03f2:
            java.lang.Class<com.tapjoy.TJPlacementVideoListener> r0 = com.tapjoy.TJPlacementVideoListener.class
            return r0
        L_0x03f5:
            java.lang.Class<com.tapjoy.TJAdUnit$TJAdUnitVideoListener> r0 = com.tapjoy.TJAdUnit.TJAdUnitVideoListener.class
            int r1 = f1256
            int r1 = r1 + 69
            int r1 = r1 % 128
            f1254 = r1
            return r0
        L_0x0400:
            java.lang.Class<com.tapjoy.TJAdUnit$TJAdUnitWebViewListener> r0 = com.tapjoy.TJAdUnit.TJAdUnitWebViewListener.class
            return r0
        L_0x0403:
            java.lang.Class<com.tapjoy.TJVideoListener> r0 = com.tapjoy.TJVideoListener.class
            return r0
        L_0x0406:
            java.lang.Class<com.tapjoy.TJPlacementListener> r0 = com.tapjoy.TJPlacementListener.class
            return r0
        L_0x0409:
            java.lang.Class<com.tapjoy.TJAdUnit> r0 = com.tapjoy.TJAdUnit.class
            return r0
        L_0x040c:
            java.lang.Class<com.tapjoy.TJWebView> r0 = com.tapjoy.TJWebView.class
            return r0
        L_0x040f:
            java.lang.Class<com.tapjoy.mraid.view.MraidView> r0 = com.tapjoy.mraid.view.MraidView.class
            return r0
        L_0x0412:
            java.lang.Class<com.tapjoy.mraid.view.Browser> r0 = com.tapjoy.mraid.view.Browser.class
            return r0
        L_0x0415:
            java.lang.Class<com.tapjoy.mraid.view.ActionHandler> r0 = com.tapjoy.mraid.view.ActionHandler.class
            return r0
        L_0x0418:
            java.lang.Class<com.tapjoy.TJPlacementData> r0 = com.tapjoy.TJPlacementData.class
            return r0
        L_0x041b:
            java.lang.Class<com.tapjoy.TJContentActivity> r0 = com.tapjoy.TJContentActivity.class
            return r0
        L_0x041e:
            java.lang.Class<com.tapjoy.TJAdUnitActivity> r0 = com.tapjoy.TJAdUnitActivity.class
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.ce.m2074(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static void m2072(TJPlacement tJPlacement, TJPlacementVideoListener tJPlacementVideoListener) {
        int i = f1256 + 5;
        f1254 = i % 128;
        int i2 = i % 2;
        tJPlacement.setVideoListener(tJPlacementVideoListener);
        if (i2 == 0) {
            f1254 = (f1256 + 31) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2071(TJSplitWebView tJSplitWebView) {
        int i = f1254 + 27;
        f1256 = i % 128;
        if (i % 2 != 0) {
            return tJSplitWebView.getLastUrl();
        }
        tJSplitWebView.getLastUrl();
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m2062(TJPlacement tJPlacement) {
        int i = f1254 + 69;
        f1256 = i % 128;
        if (i % 2 != 0) {
            return tJPlacement.getName();
        }
        tJPlacement.getName();
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m2068(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f1253.clone();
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
}
