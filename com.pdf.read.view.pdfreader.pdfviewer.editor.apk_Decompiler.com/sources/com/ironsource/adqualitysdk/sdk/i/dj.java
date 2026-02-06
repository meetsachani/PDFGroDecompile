package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.kc;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public final class dj {

    /* renamed from: 爫  reason: contains not printable characters */
    private static char f1691 = '覽';

    /* renamed from: ﬤ  reason: contains not printable characters */
    private static int f1692 = 0;

    /* renamed from: ףּ  reason: contains not printable characters */
    private static int f1693 = 1;

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static long f1694 = 4868865621034081255L;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static char f1695 = '猰';

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static char f1696 = '';

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static char f1697 = '䒿';

    /* renamed from: ﭖ  reason: contains not printable characters */
    private Map<String, dp> f1698;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private String f1699;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private String f1700;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private String f1701;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private dr f1702;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private dl f1703;

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1704;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private dr f1705;

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f1706;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f1707;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private JSONObject f1708;

    public dj(String str, dr drVar) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f1708 = jSONObject;
            this.f1705 = drVar;
            this.f1704 = jSONObject.optString(m2696("ᮉ?銰噕", 50332 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
            this.f1707 = this.f1708.optString(m2698("䠺➠㎌觖င嚽氺鯫㽬", Drawable.resolveOpacity(0, 0) + 11).intern());
            this.f1706 = this.f1708.optString(m2696("ᮑ舗⢿휫線苷", 39318 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1))).intern());
            this.f1699 = this.f1708.optString(m2696("ᮊ읉ꈇ跡梟呯", TextUtils.indexOf("", '0', 0) + 56520).intern());
            this.f1701 = this.f1708.optString(m2698("◥缮ᯣᡔ䣫?", (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6).intern());
            if (this.f1708.has(m2698("鈉詷啊ໃ삯벍컰삾빉졗踿禸", 12 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1))).intern())) {
                m2697(this.f1708.optJSONObject(m2698("鈉詷啊ໃ삯벍컰삾빉졗踿禸", (ViewConfiguration.getDoubleTapTimeout() >> 16) + 12).intern()));
            }
        } catch (Throwable th) {
            cq.m2437(this.f1704, m2698("㛽톻畨⧲缠ᄌ뎂六䠮껝指ዘ㿒꾁꜅曲땴醺捨Ԕ넣ዘ㿒꾁꜅紙ట?̜", (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 31).intern(), th);
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2697(JSONObject jSONObject) {
        f1693 = (f1692 + 47) % 128;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.f1705.m2772(next, jSONObject.opt(next));
            f1693 = (f1692 + 53) % 128;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static /* synthetic */ String m2699(dj djVar) {
        int i = f1693;
        int i2 = i + 1;
        f1692 = i2 % 128;
        int i3 = i2 % 2;
        String str = djVar.f1704;
        if (i3 == 0) {
            f1692 = (i + 51) % 128;
            return str;
        }
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    public final Map<String, dp> m2700() {
        f1692 = (f1693 + 67) % 128;
        if (this.f1698 == null) {
            this.f1698 = kc.m3868(this.f1708.optJSONObject(m2698("´푔㤩䒿삲슏厐?藇", 9 - View.getDefaultSize(0, 0)).intern()), new kc.c<dp>() {
                /* renamed from: ﻛ  reason: contains not printable characters */
                public final /* synthetic */ Object m2712(JSONObject jSONObject, String str) {
                    return new dp(dj.m2699(dj.this), str, jSONObject.optJSONObject(str));
                }
            });
            f1693 = (f1692 + 69) % 128;
        }
        Map<String, dp> map = this.f1698;
        int i = f1693 + 57;
        f1692 = i % 128;
        if (i % 2 == 0) {
            return map;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final dl m2701() {
        int i = f1692 + 39;
        f1693 = i % 128;
        if (i % 2 != 0) {
            if (this.f1703 == null) {
                this.f1703 = new dl(this.f1708.optJSONObject(m2696("ᮐ较㎇Ʝ䮊ﾇ掖ឪ뮜", 37889 - (ViewConfiguration.getTapTimeout() >> 16)).intern()));
                f1693 = (f1692 + 41) % 128;
            }
            return this.f1703;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final dr m2702() {
        f1693 = (f1692 + 79) % 128;
        if (this.f1702 == null) {
            dr drVar = new dr(kc.m3868(this.f1708.optJSONObject(m2696("ᮄ䚹ꇫఇ潗쩡", (Process.myTid() >> 22) + 23857).intern()), new kc.c<Object>() {

                /* renamed from: ﻐ  reason: contains not printable characters */
                private static int f1709 = 1;

                /* renamed from: ｋ  reason: contains not printable characters */
                private static int f1710 = 0;

                /* renamed from: ﾇ  reason: contains not printable characters */
                private static int f1711 = 125;

                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: char[]} */
                /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v9, resolved type: java.lang.String} */
                /* JADX WARNING: Failed to insert additional move for type inference */
                /* JADX WARNING: Multi-variable type inference failed */
                /* renamed from: ｋ  reason: contains not printable characters */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                private static java.lang.String m2709(int r6, int r7, int r8, java.lang.String r9, boolean r10) {
                    /*
                        if (r9 == 0) goto L_0x0006
                        char[] r9 = r9.toCharArray()
                    L_0x0006:
                        char[] r9 = (char[]) r9
                        java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.b.f694
                        monitor-enter(r0)
                        char[] r1 = new char[r7]     // Catch:{ all -> 0x002f }
                        r2 = 0
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
                    L_0x0010:
                        int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        if (r3 >= r7) goto L_0x0031
                        char r3 = r9[r3]     // Catch:{ all -> 0x002f }
                        com.ironsource.adqualitysdk.sdk.i.b.f693 = r3     // Catch:{ all -> 0x002f }
                        int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        int r4 = com.ironsource.adqualitysdk.sdk.i.b.f693     // Catch:{ all -> 0x002f }
                        int r4 = r4 + r8
                        char r4 = (char) r4     // Catch:{ all -> 0x002f }
                        r1[r3] = r4     // Catch:{ all -> 0x002f }
                        int r3 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        char r4 = r1[r3]     // Catch:{ all -> 0x002f }
                        int r5 = f1711     // Catch:{ all -> 0x002f }
                        int r4 = r4 - r5
                        char r4 = (char) r4     // Catch:{ all -> 0x002f }
                        r1[r3] = r4     // Catch:{ all -> 0x002f }
                        int r3 = r3 + 1
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r3     // Catch:{ all -> 0x002f }
                        goto L_0x0010
                    L_0x002f:
                        r6 = move-exception
                        goto L_0x0067
                    L_0x0031:
                        if (r6 <= 0) goto L_0x0048
                        com.ironsource.adqualitysdk.sdk.i.b.f696 = r6     // Catch:{ all -> 0x002f }
                        char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
                        java.lang.System.arraycopy(r1, r2, r6, r2, r7)     // Catch:{ all -> 0x002f }
                        int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                        int r9 = r7 - r8
                        java.lang.System.arraycopy(r6, r2, r1, r9, r8)     // Catch:{ all -> 0x002f }
                        int r8 = com.ironsource.adqualitysdk.sdk.i.b.f696     // Catch:{ all -> 0x002f }
                        int r9 = r7 - r8
                        java.lang.System.arraycopy(r6, r8, r1, r2, r9)     // Catch:{ all -> 0x002f }
                    L_0x0048:
                        if (r10 == 0) goto L_0x0060
                        char[] r6 = new char[r7]     // Catch:{ all -> 0x002f }
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r2     // Catch:{ all -> 0x002f }
                    L_0x004e:
                        int r8 = com.ironsource.adqualitysdk.sdk.i.b.f695     // Catch:{ all -> 0x002f }
                        if (r8 >= r7) goto L_0x005f
                        int r9 = r7 - r8
                        int r9 = r9 + -1
                        char r9 = r1[r9]     // Catch:{ all -> 0x002f }
                        r6[r8] = r9     // Catch:{ all -> 0x002f }
                        int r8 = r8 + 1
                        com.ironsource.adqualitysdk.sdk.i.b.f695 = r8     // Catch:{ all -> 0x002f }
                        goto L_0x004e
                    L_0x005f:
                        r1 = r6
                    L_0x0060:
                        java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002f }
                        r6.<init>(r1)     // Catch:{ all -> 0x002f }
                        monitor-exit(r0)     // Catch:{ all -> 0x002f }
                        return r6
                    L_0x0067:
                        monitor-exit(r0)
                        throw r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dj.AnonymousClass1.m2709(int, int, int, java.lang.String, boolean):java.lang.String");
                }

                /* renamed from: ﻛ  reason: contains not printable characters */
                public final Object m2710(JSONObject jSONObject, String str) {
                    f1710 = (f1709 + 39) % 128;
                    try {
                        String optString = jSONObject.optString(str);
                        if (jSONObject.opt(str) instanceof String) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(m2709(Color.argb(0, 0, 0, 0) + 1, 1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 159 - View.resolveSize(0, 0), "\u0000", true).intern());
                            sb.append(optString);
                            sb.append(m2709((Process.myTid() >> 22) + 1, 1 - (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 159, "\u0000", true).intern());
                            optString = sb.toString();
                            f1710 = (f1709 + 59) % 128;
                        }
                        String r0 = dj.m2699(dj.this);
                        return new ds(r0, optString).m2819(dq.m2765(r0, optString, optString));
                    } catch (Throwable th) {
                        String r5 = dj.m2699(dj.this);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m2709((ViewConfiguration.getPressedStateDuration() >> 16) + 3, 13 - ExpandableListView.getPackedPositionChild(0), 219 - TextUtils.lastIndexOf("", '0', 0), "\u0013\u0013￦￁\b\u000f\n\u0014\u0013\u0002\u0011￁\u0013\u0010", true).intern());
                        sb2.append(str);
                        sb2.append(m2709(7 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), 9 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 208 - TextUtils.lastIndexOf("", '0', 0, 0), " \u001f\u001a\u001b\u000fￌￌ￦", true).intern());
                        sb2.append(jSONObject.optString(str));
                        cq.m2437(r5, sb2.toString(), th);
                        return null;
                    }
                }
            }), this.f1705, true);
            this.f1702 = drVar;
            drVar.m2773(kc.m3867(this.f1708.optJSONArray(m2698("袢뿜斊᧰厐?藇", 7 - (KeyEvent.getMaxKeyCode() >> 16)).intern()), new kc.b<String>() {
                /* renamed from: ｋ  reason: contains not printable characters */
                public final /* synthetic */ Object m2711(JSONArray jSONArray, int i) {
                    return dw.m2847(jSONArray.optString(i));
                }
            }));
        }
        dr drVar2 = this.f1702;
        f1692 = (f1693 + 33) % 128;
        return drVar2;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final String m2703() {
        int i = f1693 + 95;
        f1692 = i % 128;
        if (i % 2 == 0) {
            return this.f1701;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2705() {
        int i = f1692 + 71;
        f1693 = i % 128;
        if (i % 2 != 0) {
            return this.f1706;
        }
        int i2 = 20 / 0;
        return this.f1706;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m2708() {
        int i = f1692;
        String str = this.f1704;
        f1693 = (i + 115) % 128;
        return str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2696(java.lang.String r6, int r7) {
        /*
            if (r6 == 0) goto L_0x0006
            char[] r6 = r6.toCharArray()
        L_0x0006:
            char[] r6 = (char[]) r6
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.g.f2077
            monitor-enter(r0)
            com.ironsource.adqualitysdk.sdk.i.g.f2078 = r7     // Catch:{ all -> 0x002d }
            int r7 = r6.length     // Catch:{ all -> 0x002d }
            char[] r7 = new char[r7]     // Catch:{ all -> 0x002d }
            r1 = 0
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
        L_0x0013:
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r2 = r6.length     // Catch:{ all -> 0x002d }
            if (r1 >= r2) goto L_0x002f
            char r2 = r6[r1]     // Catch:{ all -> 0x002d }
            int r3 = com.ironsource.adqualitysdk.sdk.i.g.f2078     // Catch:{ all -> 0x002d }
            int r3 = r3 * r1
            r2 = r2 ^ r3
            long r2 = (long) r2     // Catch:{ all -> 0x002d }
            long r4 = f1694     // Catch:{ all -> 0x002d }
            long r2 = r2 ^ r4
            int r2 = (int) r2     // Catch:{ all -> 0x002d }
            char r2 = (char) r2     // Catch:{ all -> 0x002d }
            r7[r1] = r2     // Catch:{ all -> 0x002d }
            int r1 = com.ironsource.adqualitysdk.sdk.i.g.f2076     // Catch:{ all -> 0x002d }
            int r1 = r1 + 1
            com.ironsource.adqualitysdk.sdk.i.g.f2076 = r1     // Catch:{ all -> 0x002d }
            goto L_0x0013
        L_0x002d:
            r6 = move-exception
            goto L_0x0036
        L_0x002f:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x002d }
            r6.<init>(r7)     // Catch:{ all -> 0x002d }
            monitor-exit(r0)     // Catch:{ all -> 0x002d }
            return r6
        L_0x0036:
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dj.m2696(java.lang.String, int):java.lang.String");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m2706(String str) {
        int i = f1692;
        f1693 = (i + 75) % 128;
        if (this.f1700 == null) {
            f1693 = (i + 1) % 128;
            Map<String, String> r0 = kc.m3875(this.f1708.optJSONObject(m2696("ᮔ᱀ᐊ೺҄㵩㔒⷗░幈嘯代䚱罳眤濥枹顧", (ViewConfiguration.getScrollBarSize() >> 8) + 1987).intern()));
            if (r0 != null) {
                ArrayList arrayList = new ArrayList(r0.keySet());
                Collections.sort(arrayList, new Comparator<String>() {
                    public final /* synthetic */ int compare(Object obj, Object obj2) {
                        return kd.m3888((String) obj, (String) obj2);
                    }
                });
                Iterator it2 = arrayList.iterator();
                String str2 = null;
                while (!(!it2.hasNext())) {
                    f1692 = (f1693 + 85) % 128;
                    String str3 = (String) it2.next();
                    if (kd.m3888(str, str3) >= 0) {
                        str2 = r0.get(str3);
                    }
                }
                this.f1700 = str2;
            }
        }
        return this.f1700;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m2707() {
        int i = f1693;
        int i2 = i + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1692 = i2 % 128;
        if (i2 % 2 == 0) {
            String str = this.f1699;
            f1692 = (i + 73) % 128;
            return str;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m2704() {
        int i = f1692;
        String str = this.f1707;
        int i2 = i + 13;
        f1693 = i2 % 128;
        if (i2 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2698(java.lang.String r12, int r13) {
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
            char r11 = f1697     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = f1691     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x005b }
            r3[r5] = r7     // Catch:{ all -> 0x005b }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = f1695     // Catch:{ all -> 0x005b }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = f1696     // Catch:{ all -> 0x005b }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dj.m2698(java.lang.String, int):java.lang.String");
    }
}
