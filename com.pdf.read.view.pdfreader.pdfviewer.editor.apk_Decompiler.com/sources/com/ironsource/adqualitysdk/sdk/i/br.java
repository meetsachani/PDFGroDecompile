package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.inmobi.ads.AdContainer;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.adqualitysdk.sdk.i.bg;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class br extends bg {

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static int f984 = 0;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f985 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static char f986 = '';

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static char f987 = '뙫';

    /* renamed from: ｋ  reason: contains not printable characters */
    private static char f988 = '礶';

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static char f989 = '篩';

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int[] f990 = {-879577190, -882164830, 1604227397, 995209873, 1725259638, -1017652698, 600555090, -1030020438, 1506254083, 1783816694, 1151367658, -1942719544, -748128709, 1519642252, 1312400548, 1938529242, 153260111, -1988002435};

    public br(String str) {
        super(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008e  */
    /* renamed from: ﮐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Enum m1475(java.lang.String r9) {
        /*
            int r0 = r9.hashCode()
            r1 = -2102692847(0xffffffff82ab7411, float:-2.519281E-37)
            r2 = 2
            r3 = 1
            r4 = 0
            if (r0 == r1) goto L_0x0050
            r1 = -1357644918(0xffffffffaf13fb8a, float:-1.3458937E-10)
            if (r0 == r1) goto L_0x0038
            r1 = 235669401(0xe0c0799, float:1.725999E-30)
            if (r0 == r1) goto L_0x0017
            goto L_0x0071
        L_0x0017:
            int r0 = android.view.View.MeasureSpec.getSize(r4)
            int r0 = 24 - r0
            java.lang.String r1 = "빈뾜㹝꟥맳幐陼뎞ｃଥਉꆮ韃ˬ䡀ꇍ月颦蜆"
            java.lang.String r0 = m1480(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r9 = r9.equals(r0)
            if (r9 == r3) goto L_0x002e
            goto L_0x0071
        L_0x002e:
            int r9 = f984
            int r9 = r9 + 53
            int r9 = r9 % 128
            f985 = r9
            r9 = r4
            goto L_0x0072
        L_0x0038:
            int r0 = android.view.View.getDefaultSize(r4, r4)
            int r0 = 22 - r0
            java.lang.String r1 = "빈뾜㹝꟥맳幐陼뎞ｃଥਉꆮ빎崚봐뤦곯"
            java.lang.String r0 = m1480(r1, r0)
            java.lang.String r0 = r0.intern()
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L_0x0071
            r9 = r3
            goto L_0x0072
        L_0x0050:
            r0 = 12
            int[] r0 = new int[r0]
            r0 = {1797433126, -1114109642, 523570435, 1915880606, 711027446, 1162499658, 403964555, 392865803, -2040021889, 1733547599, 1519158691, -1900472330} // fill-array
            long r5 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
            r7 = 0
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r1 = r1 + 25
            java.lang.String r0 = m1482(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r9 = r9.equals(r0)
            if (r9 == 0) goto L_0x0071
            r9 = r2
            goto L_0x0072
        L_0x0071:
            r9 = -1
        L_0x0072:
            if (r9 == 0) goto L_0x008e
            if (r9 == r3) goto L_0x007d
            if (r9 == r2) goto L_0x007a
            r9 = 0
            return r9
        L_0x007a:
            com.inmobi.ads.AdUnit$AdCreativeType r9 = com.inmobi.ads.AdUnit.AdCreativeType.AD_CREATIVE_TYPE_DISPLAY
            return r9
        L_0x007d:
            com.inmobi.ads.AdUnit$AdCreativeType r9 = com.inmobi.ads.AdUnit.AdCreativeType.AD_CREATIVE_TYPE_VIDEO
            int r0 = f985
            int r0 = r0 + 13
            int r1 = r0 % 128
            f984 = r1
            int r0 = r0 % r2
            if (r0 == 0) goto L_0x008d
            r0 = 55
            int r0 = r0 / r4
        L_0x008d:
            return r9
        L_0x008e:
            com.inmobi.ads.AdUnit$AdCreativeType r9 = com.inmobi.ads.AdUnit.AdCreativeType.AD_CREATIVE_TYPE_UNSUPPORTED_OR_UNKNOWN
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.br.m1475(java.lang.String):java.lang.Enum");
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    public static /* synthetic */ Enum m1476(String str) {
        f985 = (f984 + 25) % 128;
        Enum r1 = m1475(str);
        f985 = (f984 + 49) % 128;
        return r1;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public static /* synthetic */ Enum m1477(String str) {
        int i = f984 + 23;
        f985 = i % 128;
        if (i % 2 != 0) {
            Enum r3 = m1479(str);
            int i2 = f985 + 13;
            f984 = i2 % 128;
            if (i2 % 2 == 0) {
                return r3;
            }
            throw null;
        }
        m1479(str);
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static Enum m1478(String str) {
        int i = f985 + 3;
        f984 = i % 128;
        if (i % 2 == 0) {
            int hashCode = str.hashCode();
            char c = 65535;
            if (hashCode != -1097819034) {
                if (hashCode == 1554700484 && str.equals(m1480("㗑ᨢ㥦㻧幃᠙⥒嚔ਉꆮ鎦뽃뉗盨북მ䴒횱", 21 - KeyEvent.normalizeMetaState(0)).intern())) {
                    int i2 = f984;
                    int i3 = i2 + 61;
                    f985 = i3 % 128;
                    c = i3 % 2 == 0 ? (char) 1 : 0;
                    f985 = (i2 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
                }
            } else if (!(!str.equals(m1480("㗑ᨢ㥦㻧幃᠙⥒嚔ਉꆮ癕㻦焖斟顧ﲒ豚ቫ⃼ᓇ", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 25).intern()))) {
                c = 1;
            }
            if (c == 0) {
                return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE;
            }
            if (c != 1) {
                return null;
            }
            return AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_FULLSCREEN;
        }
        str.hashCode();
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0078, code lost:
        if (r6.equals(m1482(new int[]{1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, -1706879443, 944468558, -1667072425, -731932801, 1821196440, -1932097693}, 23 - android.view.View.MeasureSpec.getMode(0)).intern()) != false) goto L_0x007c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0096  */
    /* renamed from: ﻏ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.Enum m1479(java.lang.String r6) {
        /*
            r0 = 12
            int r1 = r6.hashCode()
            r2 = 556003820(0x2123f1ec, float:5.554673E-19)
            r3 = 1
            r4 = 0
            r5 = 2
            if (r1 == r2) goto L_0x0061
            r2 = 556062505(0x2124d729, float:5.5850123E-19)
            if (r1 == r2) goto L_0x0036
            r2 = 1382961856(0x526e52c0, float:2.55897633E11)
            if (r1 == r2) goto L_0x0019
            goto L_0x007b
        L_0x0019:
            int[] r0 = new int[r0]
            r0 = {1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, 1839803936, 894700136, -1949102803, 1265404475, 960598883, -914825055} // fill-array
            int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r1 = r1 >> 16
            int r1 = r1 + 22
            java.lang.String r0 = m1482(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x007b
            r4 = r5
            goto L_0x007c
        L_0x0036:
            int[] r0 = new int[r0]
            r0 = {1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, -1706879443, 944468558, -2130451404, -1001732823, -138042545, -14831812} // fill-array
            java.lang.String r1 = ""
            r2 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r1, r2, r4)
            int r1 = 22 - r1
            java.lang.String r0 = m1482(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x007b
            int r6 = f985
            int r6 = r6 + 37
            int r0 = r6 % 128
            f984 = r0
            int r6 = r6 % r5
            if (r6 == 0) goto L_0x005f
            goto L_0x007c
        L_0x005f:
            r4 = r3
            goto L_0x007c
        L_0x0061:
            int[] r0 = new int[r0]
            r0 = {1577608695, -1835496182, -1137200615, -1133653985, 986085315, -1438685041, -1706879443, 944468558, -1667072425, -731932801, 1821196440, -1932097693} // fill-array
            int r1 = android.view.View.MeasureSpec.getMode(r4)
            int r1 = 23 - r1
            java.lang.String r0 = m1482(r0, r1)
            java.lang.String r0 = r0.intern()
            boolean r6 = r6.equals(r0)
            if (r6 == 0) goto L_0x007b
            goto L_0x007c
        L_0x007b:
            r4 = -1
        L_0x007c:
            if (r4 == 0) goto L_0x0096
            if (r4 == r3) goto L_0x0093
            if (r4 == r5) goto L_0x0090
            int r6 = f984
            int r6 = r6 + 81
            int r0 = r6 % 128
            f985 = r0
            int r6 = r6 % r5
            r0 = 0
            if (r6 == 0) goto L_0x008f
            return r0
        L_0x008f:
            throw r0
        L_0x0090:
            com.inmobi.ads.AdUnit$AdMarkupType r6 = com.inmobi.ads.AdUnit.AdMarkupType.AD_MARKUP_TYPE_UNKNOWN
            return r6
        L_0x0093:
            com.inmobi.ads.AdUnit$AdMarkupType r6 = com.inmobi.ads.AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_JSON
            return r6
        L_0x0096:
            com.inmobi.ads.AdUnit$AdMarkupType r6 = com.inmobi.ads.AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_HTML
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.br.m1479(java.lang.String):java.lang.Enum");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m1480(java.lang.String r12, int r13) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.m.f2892
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x005b }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x005b }
            r2 = 0
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r2     // Catch:{ all -> 0x005b }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x005b }
        L_0x0014:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            int r5 = r12.length     // Catch:{ all -> 0x005b }
            if (r4 >= r5) goto L_0x006e
            char r5 = r12[r4]     // Catch:{ all -> 0x005b }
            r3[r2] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x005b }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x005b }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = r2
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005d
            char r7 = r3[r5]     // Catch:{ all -> 0x005b }
            char r8 = r3[r2]     // Catch:{ all -> 0x005b }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = f987     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f988     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f989     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f986     // Catch:{ all -> 0x005b }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x005b }
            r3[r2] = r7     // Catch:{ all -> 0x005b }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            r12 = move-exception
            goto L_0x0075
        L_0x005d:
            int r4 = com.ironsource.adqualitysdk.sdk.i.m.f2891     // Catch:{ all -> 0x005b }
            char r6 = r3[r2]     // Catch:{ all -> 0x005b }
            r1[r4] = r6     // Catch:{ all -> 0x005b }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x005b }
            r1[r6] = r5     // Catch:{ all -> 0x005b }
            int r4 = r4 + 2
            com.ironsource.adqualitysdk.sdk.i.m.f2891 = r4     // Catch:{ all -> 0x005b }
            goto L_0x0014
        L_0x006e:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x005b }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x005b }
            monitor-exit(r0)     // Catch:{ all -> 0x005b }
            return r12
        L_0x0075:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.br.m1480(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ Enum m1483(String str) {
        f984 = (f985 + 119) % 128;
        Enum r2 = m1478(str);
        int i = f985 + 43;
        f984 = i % 128;
        if (i % 2 == 0) {
            return r2;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static /* synthetic */ Object m1484(AdContainer adContainer) {
        int i = f985 + 69;
        f984 = i % 128;
        if (i % 2 == 0) {
            return m1481(adContainer);
        }
        m1481(adContainer);
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final Map<String, bg.b> m1485() {
        HashMap hashMap = new HashMap();
        hashMap.put(m1480("㟒Yᣆ䔍᥶쇚⺌럃汗ɿ諒攂沅꓌꫹ྵ効㐞", 20 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1490(List<Object> list, ch chVar) {
                return br.m1483((String) list.get(0));
            }
        });
        hashMap.put(m1482(new int[]{-1325583658, -356988830, 456162400, 409521407, -1318122063, -185687930, -526888383, 567067927, -537793297, 882054680}, TextUtils.lastIndexOf("", '0', 0, 0) + 20).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1489(List<Object> list, ch chVar) {
                return br.m1477((String) list.get(0));
            }
        });
        hashMap.put(m1480("㟒Yᖓ?睴ﺥ⚕㳒精鎓엙", (ViewConfiguration.getJumpTapTimeout() >> 16) + 12).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1488(List<Object> list, ch chVar) {
                return br.m1484((AdContainer) list.get(0));
            }
        });
        hashMap.put(m1482(new int[]{-1325583658, -356988830, 26855587, 1481536955, -737267053, 2134533507, -1585324329, -1952181786, 349060477, -1020702958}, (ViewConfiguration.getJumpTapTimeout() >> 16) + 17).intern(), new bg.b() {
            /* renamed from: ﾒ  reason: contains not printable characters */
            public final Object m1491(List<Object> list, ch chVar) {
                return br.m1476((String) list.get(0));
            }
        });
        int i = f985 + 73;
        f984 = i % 128;
        if (i % 2 != 0) {
            int i2 = 90 / 0;
        }
        return hashMap;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0317, code lost:
        return com.inmobi.ads.NativeVideoView.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x031a, code lost:
        return com.inmobi.ads.rendering.InMobiAdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x031d, code lost:
        return com.inmobi.rendering.InMobiAdActivity.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x019d, code lost:
        if ((!r0.equals(m1480("濚䥭猧䙼袠夓閴㍆㎩?곹腖ꈤ", 16 - (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern())) != true) goto L_0x019f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x019f, code lost:
        r1 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x02e2, code lost:
        switch(r1) {
            case 0: goto L_0x031d;
            case 1: goto L_0x031d;
            case 2: goto L_0x031a;
            case 3: goto L_0x031a;
            case 4: goto L_0x0317;
            case 5: goto L_0x0314;
            case 6: goto L_0x0311;
            case 7: goto L_0x030e;
            case 8: goto L_0x030b;
            case 9: goto L_0x0308;
            case 10: goto L_0x0305;
            case 11: goto L_0x0302;
            case 12: goto L_0x02ff;
            case 13: goto L_0x02fc;
            case 14: goto L_0x02f9;
            case 15: goto L_0x02f6;
            case 16: goto L_0x02f3;
            case 17: goto L_0x02f0;
            case 18: goto L_0x02ed;
            case 19: goto L_0x02ea;
            case 20: goto L_0x02e7;
            default: goto L_0x02e5;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x02e5, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x02e7, code lost:
        return com.inmobi.ads.listeners.VideoEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x02ea, code lost:
        return com.inmobi.ads.listeners.NativeAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x02ed, code lost:
        return com.inmobi.ads.listeners.BannerAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x02f0, code lost:
        return com.inmobi.ads.listeners.InterstitialAdEventListener.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x02f3, code lost:
        return com.inmobi.ads.NativeRecyclerViewAdapter.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x02f6, code lost:
        return com.inmobi.ads.AdUnit.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x02f9, code lost:
        return com.inmobi.ads.ViewableAd.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x02fc, code lost:
        return com.inmobi.ads.InMobiAdRequest.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x02ff, code lost:
        return com.inmobi.sdk.InMobiSdk.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0302, code lost:
        return com.inmobi.ads.InMobiInterstitial.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0305, code lost:
        return com.inmobi.ads.InMobiBanner.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0308, code lost:
        return com.inmobi.ads.AdContainer.EventType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x030b, code lost:
        return com.inmobi.ads.AdContainer.RenderingProperties.PlacementType.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x030e, code lost:
        return com.inmobi.ads.AdContainer.RenderingProperties.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0311, code lost:
        return com.inmobi.ads.AdContainer.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0314, code lost:
        return com.inmobi.ads.AdUnit.AdMarkupType.class;
     */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Class m1486(java.lang.String r24) {
        /*
            r23 = this;
            r0 = r24
            r1 = 8
            r3 = 22
            r4 = 12
            r5 = 6
            int r6 = f984
            int r6 = r6 + 25
            int r7 = r6 % 128
            f985 = r7
            r7 = 2
            int r6 = r6 % r7
            if (r6 == 0) goto L_0x0320
            int r6 = r24.hashCode()
            java.lang.String r9 = ""
            r11 = 7
            r12 = 13
            r13 = 10
            r14 = 26
            r15 = 103(0x67, float:1.44E-43)
            r8 = 1
            r16 = 15
            r17 = 9
            r18 = 17
            r19 = 0
            r21 = 16
            r10 = 0
            r2 = 0
            r22 = -1
            switch(r6) {
                case -2044438337: goto L_0x02cb;
                case -1769689844: goto L_0x02ae;
                case -1716191362: goto L_0x0292;
                case -1405271692: goto L_0x0268;
                case -1401317165: goto L_0x024c;
                case -1304544044: goto L_0x021e;
                case -1062227179: goto L_0x01f3;
                case -808014786: goto L_0x01d8;
                case -595852006: goto L_0x01bd;
                case -560158238: goto L_0x01a2;
                case -541364416: goto L_0x0186;
                case -235933147: goto L_0x016b;
                case -204096109: goto L_0x014d;
                case -93733047: goto L_0x0134;
                case -32161126: goto L_0x010a;
                case 99044255: goto L_0x00e7;
                case 515339810: goto L_0x00cc;
                case 957243679: goto L_0x00b1;
                case 1228411167: goto L_0x0096;
                case 1955888231: goto L_0x005f;
                case 2035398868: goto L_0x003a;
                default: goto L_0x0036;
            }
        L_0x0036:
            r1 = r22
            goto L_0x02e2
        L_0x003a:
            int[] r1 = new int[r5]
            r1 = {1171244331, -1280013788, -905807584, -995308993, 349060477, -1020702958} // fill-array
            int r2 = android.graphics.Color.green(r2)
            int r2 = r2 + 9
            java.lang.String r1 = m1482(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            int r0 = f984
            int r0 = r0 + 105
            int r0 = r0 % 128
            f985 = r0
            r1 = r17
            goto L_0x02e2
        L_0x005f:
            r1 = -1588675934(0xffffffffa14ebaa2, float:-7.004252E-19)
            r3 = -1160200107(0xffffffffbad8c055, float:-0.0016536812)
            r4 = 285880089(0x110a2f19, float:1.0900794E-28)
            r6 = -1070842873(0xffffffffc02c3c07, float:-2.6911638)
            int[] r1 = new int[]{r4, r6, r1, r3}
            int r2 = android.graphics.Color.alpha(r2)
            int r5 = r5 - r2
            java.lang.String r1 = m1482(r1, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            int r0 = f984
            int r0 = r0 + 59
            int r1 = r0 % 128
            f985 = r1
            int r0 = r0 % r7
            if (r0 != 0) goto L_0x0092
            r0 = 68
            r1 = r0
            goto L_0x02e2
        L_0x0092:
            r1 = r16
            goto L_0x02e2
        L_0x0096:
            long r1 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            int r1 = r1 + r14
            java.lang.String r2 = "濚䥭䂬ꂁ♭鷮?곹?곹藆ၑ夓閴⃎遟٩∉쐹ප躀妽䂬ꂁ臎ҝ禍鮝"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r18
            goto L_0x02e2
        L_0x00b1:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            int r3 = r3 - r1
            java.lang.String r1 = "匘弰頷ᳶᫎ夓閴⃎遟٩∉쐹ප躀妽䂬ꂁ臎ҝ禍鮝"
            java.lang.String r1 = m1480(r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = 18
            goto L_0x02e2
        L_0x00cc:
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r1 = r1 >> 16
            int r1 = r1 + r13
            java.lang.String r2 = "멂ᄋකṇ狘쭲咬⒃夓閴"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = 14
            goto L_0x02e2
        L_0x00e7:
            int[] r2 = new int[r1]
            r2 = {31414016, -1334975134, -740468090, 478851676, -905807584, -995308993, 349060477, -1020702958} // fill-array
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r3 = r3 >> 16
            int r12 = r12 - r3
            java.lang.String r2 = m1482(r2, r12)
            java.lang.String r2 = r2.intern()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0036
            int r0 = f984
            int r0 = r0 + r11
            int r0 = r0 % 128
            f985 = r0
            goto L_0x02e2
        L_0x010a:
            float r1 = android.view.ViewConfiguration.getScrollFriction()
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            int r1 = r1 + 17
            java.lang.String r2 = "濚䥭猧䙼袠濚䥭䂬ꂁ♭鷮?곹?곹藆ၑ"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            int r0 = f985
            int r0 = r0 + 15
            int r1 = r0 % 128
            f984 = r1
            int r0 = r0 % r7
            if (r0 == 0) goto L_0x0130
            r1 = r14
            goto L_0x02e2
        L_0x0130:
            r1 = 11
            goto L_0x02e2
        L_0x0134:
            int r1 = android.view.View.resolveSize(r2, r2)
            int r1 = r1 + 15
            java.lang.String r2 = "䒈쉭?곹㓭멂ᄋ꟡㛏ﲷ䣀듟ঞ"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = 4
            goto L_0x02e2
        L_0x014d:
            int[] r1 = new int[r3]
            r1 = {-391925456, 673701452, 689481872, 1708802250, 1222083231, -1948843300, 987164652, 2081438622, 639298609, 2113889968, -1923115505, 1496610552, -505993376, 921485426, -962558371, 1456575494, 687134739, -1968224970, 1334210492, -420955023, -326964265, 401511982} // fill-array
            int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r2 = r2 >> 16
            int r2 = 41 - r2
            java.lang.String r1 = m1482(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = 3
            goto L_0x02e2
        L_0x016b:
            int[] r1 = new int[r5]
            r1 = {-398937052, -1623649208, -1990307001, -112687820, -98826422, -24827573} // fill-array
            int r2 = android.text.TextUtils.getOffsetAfter(r9, r2)
            int r2 = r2 + r4
            java.lang.String r1 = m1482(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = 5
            goto L_0x02e2
        L_0x0186:
            float r1 = android.util.TypedValue.complexToFloat(r2)
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            int r1 = 16 - r1
            java.lang.String r3 = "濚䥭猧䙼袠夓閴㍆㎩?곹腖ꈤ"
            java.lang.String r1 = m1480(r3, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            r0 = r0 ^ r8
            if (r0 == r8) goto L_0x0036
        L_0x019f:
            r1 = r2
            goto L_0x02e2
        L_0x01a2:
            float r1 = android.media.AudioTrack.getMaxVolume()
            int r1 = (r1 > r10 ? 1 : (r1 == r10 ? 0 : -1))
            int r1 = r1 + 17
            java.lang.String r2 = "濚䥭猧䙼袠夓閴㍆㎩?곹腖ꈤ昊꾬"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r7
            goto L_0x02e2
        L_0x01bd:
            int[] r1 = new int[r5]
            r1 = {2124112703, 1179214698, -488533191, 1799397526, 181899115, -1041419219} // fill-array
            int r2 = android.view.View.resolveSize(r2, r2)
            int r4 = r4 - r2
            java.lang.String r1 = m1482(r1, r4)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r13
            goto L_0x02e2
        L_0x01d8:
            long r1 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            int r1 = 16 - r1
            java.lang.String r2 = "濚䥭猧䙼袠夓閴訨䍷덊씎ᆨ锖"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r12
            goto L_0x02e2
        L_0x01f3:
            r1 = 20
            int[] r1 = new int[r1]
            r1 = {-391925456, 673701452, 689481872, 1708802250, 1241670671, 70507637, 639298609, 2113889968, -1923115505, 1496610552, -505993376, 921485426, -962558371, 1456575494, 687134739, -1968224970, 1334210492, -420955023, -326964265, 401511982} // fill-array
            long r3 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)
            int r3 = (r3 > r19 ? 1 : (r3 == r19 ? 0 : -1))
            int r3 = 36 - r3
            java.lang.String r1 = m1482(r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            int r0 = f984
            int r0 = r0 + r15
            int r1 = r0 % 128
            f985 = r1
            int r0 = r0 % r7
            if (r0 != 0) goto L_0x021b
            goto L_0x019f
        L_0x021b:
            r1 = r8
            goto L_0x02e2
        L_0x021e:
            int[] r1 = new int[r4]
            r1 = {-378588462, -1360349884, -1985638432, -1643839544, 1171244331, -1280013788, -2139587480, -2031791793, -416741179, -1884826754, -483875375, -1842205950} // fill-array
            r3 = -16777195(0xffffffffff000015, float:-1.701416E38)
            int r2 = android.graphics.Color.rgb(r2, r2, r2)
            int r3 = r3 - r2
            java.lang.String r1 = m1482(r1, r3)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            int r0 = f984
            int r0 = r0 + 43
            int r1 = r0 % 128
            f985 = r1
            int r0 = r0 % r7
            if (r0 != 0) goto L_0x0248
            r1 = 72
            goto L_0x02e2
        L_0x0248:
            r1 = 19
            goto L_0x02e2
        L_0x024c:
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r2, r2)
            int r1 = (r1 > r19 ? 1 : (r1 == r19 ? 0 : -1))
            int r1 = 17 - r1
            java.lang.String r2 = "멂ᄋ꟡깊駞㓭ɿ諒宲逢떁ㄘ٩∉ᳶᫎ"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = 20
            goto L_0x02e2
        L_0x0268:
            r1 = 14
            int[] r1 = new int[r1]
            r1 = {-378588462, -1360349884, -1354357686, -2066276990, -1487222396, 833703350, -1062392303, 36453993, -509287195, -1927575254, -138218153, -671225248, -483875375, -1842205950} // fill-array
            int r2 = android.graphics.Color.green(r2)
            int r2 = 25 - r2
            java.lang.String r1 = m1482(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            int r0 = f984
            int r0 = r0 + r15
            int r1 = r0 % 128
            f985 = r1
            int r0 = r0 % r7
            if (r0 != 0) goto L_0x028f
            r1 = r15
            goto L_0x02e2
        L_0x028f:
            r1 = r21
            goto L_0x02e2
        L_0x0292:
            int[] r1 = new int[r5]
            r1 = {-2136139609, -1373521654, 1033830119, -486120907, -198826673, -1345232758} // fill-array
            int r2 = android.text.TextUtils.getOffsetBefore(r9, r2)
            r3 = 11
            int r2 = r2 + r3
            java.lang.String r1 = m1482(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r5
            goto L_0x02e2
        L_0x02ae:
            int[] r1 = new int[r5]
            r1 = {2124112703, 1179214698, -1852376542, 1778487121, -1832946988, 1260471895} // fill-array
            float r2 = android.graphics.PointF.length(r10, r10)
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            int r2 = 9 - r2
            java.lang.String r1 = m1482(r1, r2)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r4
            goto L_0x02e2
        L_0x02cb:
            int r1 = android.widget.ExpandableListView.getPackedPositionGroup(r19)
            int r1 = 19 - r1
            java.lang.String r2 = "訨윴䇩ᳶᫎ∽?㘓뒠ﮨ꓌꿓註䣀癸䨩"
            java.lang.String r1 = m1480(r2, r1)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0036
            r1 = r11
        L_0x02e2:
            switch(r1) {
                case 0: goto L_0x031d;
                case 1: goto L_0x031d;
                case 2: goto L_0x031a;
                case 3: goto L_0x031a;
                case 4: goto L_0x0317;
                case 5: goto L_0x0314;
                case 6: goto L_0x0311;
                case 7: goto L_0x030e;
                case 8: goto L_0x030b;
                case 9: goto L_0x0308;
                case 10: goto L_0x0305;
                case 11: goto L_0x0302;
                case 12: goto L_0x02ff;
                case 13: goto L_0x02fc;
                case 14: goto L_0x02f9;
                case 15: goto L_0x02f6;
                case 16: goto L_0x02f3;
                case 17: goto L_0x02f0;
                case 18: goto L_0x02ed;
                case 19: goto L_0x02ea;
                case 20: goto L_0x02e7;
                default: goto L_0x02e5;
            }
        L_0x02e5:
            r0 = 0
            return r0
        L_0x02e7:
            java.lang.Class<com.inmobi.ads.listeners.VideoEventListener> r0 = com.inmobi.ads.listeners.VideoEventListener.class
            return r0
        L_0x02ea:
            java.lang.Class<com.inmobi.ads.listeners.NativeAdEventListener> r0 = com.inmobi.ads.listeners.NativeAdEventListener.class
            return r0
        L_0x02ed:
            java.lang.Class<com.inmobi.ads.listeners.BannerAdEventListener> r0 = com.inmobi.ads.listeners.BannerAdEventListener.class
            return r0
        L_0x02f0:
            java.lang.Class<com.inmobi.ads.listeners.InterstitialAdEventListener> r0 = com.inmobi.ads.listeners.InterstitialAdEventListener.class
            return r0
        L_0x02f3:
            java.lang.Class<com.inmobi.ads.NativeRecyclerViewAdapter> r0 = com.inmobi.ads.NativeRecyclerViewAdapter.class
            return r0
        L_0x02f6:
            java.lang.Class<com.inmobi.ads.AdUnit> r0 = com.inmobi.ads.AdUnit.class
            return r0
        L_0x02f9:
            java.lang.Class<com.inmobi.ads.ViewableAd> r0 = com.inmobi.ads.ViewableAd.class
            return r0
        L_0x02fc:
            java.lang.Class<com.inmobi.ads.InMobiAdRequest> r0 = com.inmobi.ads.InMobiAdRequest.class
            return r0
        L_0x02ff:
            java.lang.Class<com.inmobi.sdk.InMobiSdk> r0 = com.inmobi.sdk.InMobiSdk.class
            return r0
        L_0x0302:
            java.lang.Class<com.inmobi.ads.InMobiInterstitial> r0 = com.inmobi.ads.InMobiInterstitial.class
            return r0
        L_0x0305:
            java.lang.Class<com.inmobi.ads.InMobiBanner> r0 = com.inmobi.ads.InMobiBanner.class
            return r0
        L_0x0308:
            java.lang.Class<com.inmobi.ads.AdContainer$EventType> r0 = com.inmobi.ads.AdContainer.EventType.class
            return r0
        L_0x030b:
            java.lang.Class<com.inmobi.ads.AdContainer$RenderingProperties$PlacementType> r0 = com.inmobi.ads.AdContainer.RenderingProperties.PlacementType.class
            return r0
        L_0x030e:
            java.lang.Class<com.inmobi.ads.AdContainer$RenderingProperties> r0 = com.inmobi.ads.AdContainer.RenderingProperties.class
            return r0
        L_0x0311:
            java.lang.Class<com.inmobi.ads.AdContainer> r0 = com.inmobi.ads.AdContainer.class
            return r0
        L_0x0314:
            java.lang.Class<com.inmobi.ads.AdUnit$AdMarkupType> r0 = com.inmobi.ads.AdUnit.AdMarkupType.class
            return r0
        L_0x0317:
            java.lang.Class<com.inmobi.ads.NativeVideoView> r0 = com.inmobi.ads.NativeVideoView.class
            return r0
        L_0x031a:
            java.lang.Class<com.inmobi.ads.rendering.InMobiAdActivity> r0 = com.inmobi.ads.rendering.InMobiAdActivity.class
            return r0
        L_0x031d:
            java.lang.Class<com.inmobi.rendering.InMobiAdActivity> r0 = com.inmobi.rendering.InMobiAdActivity.class
            return r0
        L_0x0320:
            r24.hashCode()
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.br.m1486(java.lang.String):java.lang.Class");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m1487() {
        int i = f984 + 83;
        f985 = i % 128;
        if (i % 2 != 0) {
            return InMobiSdk.getVersion();
        }
        InMobiSdk.getVersion();
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static Object m1481(AdContainer adContainer) {
        int i = f984 + 45;
        f985 = i % 128;
        int i2 = i % 2;
        Object dataModel = adContainer.getDataModel();
        if (i2 == 0) {
            int i3 = 84 / 0;
        }
        int i4 = f985 + 93;
        f984 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return dataModel;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m1482(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f990.clone();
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
