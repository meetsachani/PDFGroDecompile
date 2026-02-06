package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.dc;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class dh extends cz implements ck {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f1659 = 0;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static int f1660 = 1;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static char[] f1661 = {'q', 225, 231, 217, 214, 226, 223, 225, 216, 222, 234, 234, '>', 'x', 'x', 'l', 'k', 's', 'm', 'o', 'h', 'n', 'u', 'o', '2', 'f', 'm', 'o', 'o', 'c', 'a', 'n', 'i', 'V', '^', 'Q', 168, 178, 164, 154, 171, 173, 172, 168, 161, 169, 152, 153, 170, 164, '8', 'r', 't', 'd', 'i', 'y', 'c', 'b', 'y', '{', 'l', 's', 127, '2', 'f', 'h', 'a', 'c', 'j', 'h', 'n', 'f', 'g', 's', 'A', 129, 135, 144, 143, '~', '|', 140, 128, 'z', 131, 129, 132, 'x', '{', 137, 137, '2', 'd', 'j', 's', 'r', 'a', '_', 'o', 'c', 'b', 'j', 'd', 'f', '_', 'e', 'l', 'l', '9', 'l', 'l', '^', 'V', 'i', 'n', 'a', 'c', 'o', '_', 'a', 'r', 's', 'j', 'd', '2', 'd', 'j', 's', 'r', 'a', '_', 'o', 'c', 'a', 'n', 'i', 'V', '^', 'l', 'f', '6', '_', 'a', 'r', 's', 'j', 'd', 'f', 'f', 'l', '\\', 'Y', 'i', 'S', 'R', 'i', 'k', '\\', 'c', 132, 273, 277, 278, 276, 259, 264, 281, 282, 273, 267, 254, 261, 280, 277, 273, 269, 275, 258, 257, 274, 'H', 143, 137, 132, 138, 'z', dc.T, 145, 167, 167, 162, 162, 'o', 213, 207, 214, 213, 213, 198, 194, 216, 218, 217, 213, 206, 214, 197};

    /* renamed from: ﱟ  reason: contains not printable characters */
    private static char[] f1662 = {'g', 'e', 't', 'S', 'o', 'u', 'r', 'c', 'U', 'l', 's', 'E', 'n', 'd', 'C', 'a', 'i', 'v', 'T', 'y', 'p', 'I', 'm', 'V', 'J'};

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static char f1663 = '\u0005';

    /* renamed from: ﮐ  reason: contains not printable characters */
    private hn f1664;

    /* renamed from: ﱡ  reason: contains not printable characters */
    private hn f1665;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private JSONObject f1666 = new JSONObject();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private final List<String> f1667 = new ArrayList();

    /* renamed from: ﻛ  reason: contains not printable characters */
    private final List<String> f1668 = new ArrayList();

    /* renamed from: ｋ  reason: contains not printable characters */
    private final List<String> f1669 = new ArrayList();

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final List<String> f1670 = new ArrayList();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private final List<String> f1671 = new ArrayList();

    /* renamed from: טּ  reason: contains not printable characters */
    private JSONObject m2628() {
        JSONObject jSONObject = new JSONObject();
        try {
            hn hnVar = this.f1665;
            if (hnVar != null) {
                jSONObject.put(ik.f2476, hnVar.m3213());
            }
            hn hnVar2 = this.f1664;
            if (hnVar2 != null) {
                jSONObject.put(ik.f2473, hnVar2.m3213());
            }
            if (this.f1667.size() > 0) {
                jSONObject.put(ik.f2474, new JSONArray(this.f1667));
                f1660 = (f1659 + 51) % 128;
            }
            if (this.f1670.size() > 0) {
                jSONObject.put(ik.f2469, new JSONArray(this.f1670));
            }
            if (this.f1669.size() > 0) {
                jSONObject.put(ik.f2467, new JSONArray(this.f1669));
            }
            if (this.f1671.size() > 0) {
                jSONObject.put(ik.f2472, new JSONArray(this.f1671));
            }
            if (this.f1668.size() > 0) {
                jSONObject.put(ik.f2471, new JSONArray(this.f1668));
            }
            if (this.f1666.length() > 0) {
                jSONObject.putOpt(ik.f2475, this.f1666.toString());
                f1660 = (f1659 + 99) % 128;
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private JSONObject m2629() {
        int i = f1660 + 39;
        f1659 = i % 128;
        if (i % 2 == 0) {
            return this.f1666;
        }
        int i2 = 26 / 0;
        return this.f1666;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private String m2630() {
        f1660 = (f1659 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        String optString = this.f1666.optString(ik.f2467);
        f1659 = (f1660 + 97) % 128;
        return optString;
    }

    /* renamed from: ﭸ  reason: contains not printable characters */
    private String m2631() {
        f1659 = (f1660 + 77) % 128;
        String optString = this.f1666.optString(ik.f2472);
        int i = f1660 + 21;
        f1659 = i % 128;
        if (i % 2 == 0) {
            return optString;
        }
        throw null;
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private void m2633(String str) {
        int i = f1660 + 53;
        f1659 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f1666.put(ik.f2464, str);
                int i2 = f1660 + 101;
                f1659 = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
            } catch (JSONException unused) {
            }
        } else {
            this.f1666.put(ik.f2464, str);
            throw null;
        }
    }

    /* renamed from: ﮌ  reason: contains not printable characters */
    private Object m2634() {
        int i = f1659 + 55;
        f1660 = i % 128;
        if (i % 2 != 0) {
            Boolean valueOf = Boolean.valueOf(this.f1667.size() > 0 || this.f1670.size() > 0 || this.f1668.size() > 0);
            int i2 = f1659 + 107;
            f1660 = i2 % 128;
            if (i2 % 2 != 0) {
                return valueOf;
            }
            throw null;
        }
        this.f1667.size();
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private void m2636(String str) {
        int i = f1659 + 21;
        f1660 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f1666.put(ik.f2474, str);
                f1659 = (f1660 + 115) % 128;
            } catch (JSONException unused) {
            }
        } else {
            this.f1666.put(ik.f2474, str);
            throw null;
        }
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private String m2637() {
        int i = f1660 + 61;
        f1659 = i % 128;
        if (i % 2 == 0) {
            String optString = this.f1666.optString(ik.f2469);
            f1660 = (f1659 + 83) % 128;
            return optString;
        }
        this.f1666.optString(ik.f2469);
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private String m2639() {
        int i = f1659 + 41;
        f1660 = i % 128;
        if (i % 2 != 0) {
            return this.f1666.optString(ik.f2474);
        }
        this.f1666.optString(ik.f2474);
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private hn m2641() {
        int i = f1659;
        hn hnVar = this.f1665;
        int i2 = i + 107;
        f1660 = i2 % 128;
        if (i2 % 2 != 0) {
            return hnVar;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private hn m2643() {
        int i = f1659;
        hn hnVar = this.f1664;
        int i2 = i + 31;
        f1660 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return hnVar;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private List<String> m2645() {
        int i = f1659;
        List<String> list = this.f1669;
        int i2 = i + 59;
        f1660 = i2 % 128;
        if (i2 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private List<String> m2648() {
        int i = f1660 + 95;
        f1659 = i % 128;
        if (i % 2 == 0) {
            return this.f1668;
        }
        throw null;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private List<String> m2654() {
        int i = f1659 + 1;
        f1660 = i % 128;
        if (i % 2 != 0) {
            return this.f1671;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private List<String> m2659() {
        int i = (f1660 + 93) % 128;
        f1659 = i;
        List<String> list = this.f1670;
        int i2 = i + 95;
        f1660 = i2 % 128;
        if (i2 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private List<String> m2664() {
        int i = (f1660 + 43) % 128;
        f1659 = i;
        List<String> list = this.f1667;
        int i2 = i + 103;
        f1660 = i2 % 128;
        if (i2 % 2 != 0) {
            return list;
        }
        throw null;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private void m2638(String str) {
        int i = f1659 + 31;
        f1660 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f1666.put(ik.f2472, str);
            } catch (JSONException unused) {
            }
        } else {
            this.f1666.put(ik.f2472, str);
            throw null;
        }
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private void m2640(String str) {
        f1659 = (f1660 + 25) % 128;
        try {
            this.f1666.put(ik.f2471, str);
            f1659 = (f1660 + 67) % 128;
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private void m2642(String str) {
        int i = f1659 + 21;
        f1660 = i % 128;
        if (i % 2 != 0) {
            try {
                this.f1666.put(ik.f2469, str);
                int i2 = f1659 + 35;
                f1660 = i2 % 128;
                if (i2 % 2 == 0) {
                    throw null;
                }
            } catch (JSONException unused) {
            }
        } else {
            this.f1666.put(ik.f2469, str);
            throw null;
        }
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private void m2644(String str) {
        int i = f1660 + 71;
        f1659 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f1666.put(ik.f2467, str);
            } catch (JSONException unused) {
            }
        } else {
            this.f1666.put(ik.f2467, str);
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2646(String str) {
        f1660 = (f1659 + 57) % 128;
        m2657(str, this.f1667);
        int i = f1659 + 17;
        f1660 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2649(String str) {
        f1660 = (f1659 + 43) % 128;
        m2657(str, this.f1670);
        int i = f1659 + 11;
        f1660 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2656(String str) {
        f1659 = (f1660 + 61) % 128;
        m2657(str, this.f1671);
        int i = f1659 + 9;
        f1660 = i % 128;
        if (i % 2 == 0) {
            int i2 = 75 / 0;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m2662(List<String> list) {
        f1659 = (f1660 + 3) % 128;
        m2651(list, this.f1671);
        int i = f1659 + Sdk$SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1660 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2665(String str) {
        int i = f1660 + 19;
        f1659 = i % 128;
        if (i % 2 == 0) {
            m2657(str, this.f1669);
        } else {
            m2657(str, this.f1669);
            throw null;
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2647(List<String> list) {
        f1660 = (f1659 + 19) % 128;
        m2651(list, this.f1667);
        int i = f1660 + 89;
        f1659 = i % 128;
        if (i % 2 != 0) {
            int i2 = 84 / 0;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2650(List<String> list) {
        f1660 = (f1659 + 77) % 128;
        m2651(list, this.f1670);
        int i = f1659 + 47;
        f1660 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2658(List<String> list) {
        f1659 = (f1660 + 5) % 128;
        m2651(list, this.f1668);
        f1660 = (f1659 + 117) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m2661(String str) {
        f1660 = (f1659 + 115) % 128;
        m2657(str, this.f1668);
        f1660 = (f1659 + 63) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2666(List<String> list) {
        int i = f1660 + 29;
        f1659 = i % 128;
        if (i % 2 == 0) {
            m2651(list, this.f1669);
        } else {
            m2651(list, this.f1669);
            throw null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2652(JSONObject jSONObject) {
        int i = f1659 + 31;
        f1660 = i % 128;
        int i2 = i % 2;
        this.f1666 = kc.m3870(jSONObject);
        if (i2 == 0) {
            int i3 = 62 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2655(hn hnVar) {
        int i = f1659 + 9;
        int i2 = i % 128;
        f1660 = i2;
        if (i % 2 != 0) {
            if (hnVar != null) {
                int i3 = i2 + 53;
                f1659 = i3 % 128;
                int i4 = i3 % 2;
                this.f1664 = hnVar;
                if (i4 != 0) {
                    throw null;
                }
            }
            f1659 = (i2 + 93) % 128;
            return;
        }
        throw null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m2660(hn hnVar) {
        if (hnVar != null) {
            int i = f1660 + 39;
            f1659 = i % 128;
            int i2 = i % 2;
            this.f1665 = hnVar;
            if (i2 != 0) {
                throw null;
            }
        }
        f1660 = (f1659 + 101) % 128;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﾒ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2663(byte r8, java.lang.String r9, int r10) {
        /*
            if (r9 == 0) goto L_0x0006
            char[] r9 = r9.toCharArray()
        L_0x0006:
            char[] r9 = (char[]) r9
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.i.f2365
            monitor-enter(r0)
            char[] r1 = f1662     // Catch:{ all -> 0x001e }
            char r2 = f1663     // Catch:{ all -> 0x001e }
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
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dh.m2663(byte, java.lang.String, int):java.lang.String");
    }

    /* renamed from: ﮉ  reason: contains not printable characters */
    private String m2632() {
        int i = f1660 + 17;
        f1659 = i % 128;
        if (i % 2 == 0) {
            String optString = this.f1666.optString(ik.f2464);
            int i2 = f1659 + 113;
            f1660 = i2 % 128;
            if (i2 % 2 != 0) {
                return optString;
            }
            throw null;
        }
        this.f1666.optString(ik.f2464);
        throw null;
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private String m2635() {
        String str;
        int i = f1660 + 33;
        f1659 = i % 128;
        if (i % 2 != 0) {
            str = this.f1666.optString(ik.f2471);
            int i2 = 70 / 0;
        } else {
            str = this.f1666.optString(ik.f2471);
        }
        f1659 = (f1660 + 75) % 128;
        return str;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static void m2651(List<String> list, List<String> list2) {
        int i = f1660 + 67;
        f1659 = i % 128;
        if (i % 2 != 0) {
            throw null;
        } else if (list != null) {
            Iterator<String> it2 = list.iterator();
            while (it2.hasNext()) {
                int i2 = f1660 + 81;
                f1659 = i2 % 128;
                if (i2 % 2 != 0) {
                    m2657(it2.next(), list2);
                    int i3 = 57 / 0;
                } else {
                    m2657(it2.next(), list2);
                }
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x04e9, code lost:
        r1 = java.util.List.class;
        r3 = java.lang.String.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:122:0x04ed, code lost:
        switch(r4) {
            case 0: goto L_0x063f;
            case 1: goto L_0x063a;
            case 2: goto L_0x0635;
            case 3: goto L_0x0630;
            case 4: goto L_0x061e;
            case 5: goto L_0x0611;
            case 6: goto L_0x0604;
            case 7: goto L_0x05f9;
            case 8: goto L_0x05ef;
            case 9: goto L_0x05e5;
            case 10: goto L_0x05db;
            case 11: goto L_0x05d1;
            case 12: goto L_0x05c7;
            case 13: goto L_0x05bd;
            case 14: goto L_0x05b3;
            case 15: goto L_0x05a9;
            case 16: goto L_0x059f;
            case 17: goto L_0x058b;
            case 18: goto L_0x0576;
            case 19: goto L_0x056b;
            case 20: goto L_0x055e;
            case 21: goto L_0x0553;
            case 22: goto L_0x054e;
            case 23: goto L_0x0543;
            case 24: goto L_0x053e;
            case 25: goto L_0x0533;
            case 26: goto L_0x052e;
            case 27: goto L_0x0523;
            case 28: goto L_0x051e;
            case 29: goto L_0x0519;
            case 30: goto L_0x050c;
            case 31: goto L_0x0507;
            case 32: goto L_0x04fc;
            case 33: goto L_0x04f7;
            case 34: goto L_0x04f2;
            default: goto L_0x04f0;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x04f6, code lost:
        return m2628();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x04fb, code lost:
        return m2634();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x04fc, code lost:
        m2633((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x050b, code lost:
        return m2632();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:130:0x050c, code lost:
        m2652((org.json.JSONObject) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, org.json.JSONObject.class));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x051d, code lost:
        return m2629();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0522, code lost:
        return m2630();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:135:0x0523, code lost:
        m2644((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0532, code lost:
        return m2631();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x0533, code lost:
        m2638((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x0542, code lost:
        return m2635();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x0543, code lost:
        m2640((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x0552, code lost:
        return m2637();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:144:0x0553, code lost:
        m2642((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x055e, code lost:
        r1 = m2639();
        f1659 = (f1660 + 97) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x056a, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x056b, code lost:
        m2636((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x0576, code lost:
        m2655(com.ironsource.adqualitysdk.sdk.i.hn.m3212(((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, java.lang.Integer.class)).intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x058b, code lost:
        m2660(com.ironsource.adqualitysdk.sdk.i.hn.m3212(((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, java.lang.Integer.class)).intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x059f, code lost:
        m2658((java.util.List<java.lang.String>) (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:151:0x05a9, code lost:
        m2661((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:0x05b3, code lost:
        m2662((java.util.List<java.lang.String>) (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x05bd, code lost:
        m2656((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x05c7, code lost:
        m2666((java.util.List<java.lang.String>) (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x05d1, code lost:
        m2665((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x05db, code lost:
        m2650((java.util.List<java.lang.String>) (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x05e5, code lost:
        m2649((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x05ef, code lost:
        m2647((java.util.List<java.lang.String>) (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x05f9, code lost:
        m2646((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:161:0x0610, code lost:
        return java.lang.Integer.valueOf(m2643().m3213());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x061d, code lost:
        return java.lang.Integer.valueOf(m2641().m3213());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:0x061e, code lost:
        r1 = m2645();
        r2 = f1659 + 91;
        f1660 = r2 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x062b, code lost:
        if ((r2 % 2) == 0) goto L_0x062e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:166:0x062d, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x062f, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:170:0x0634, code lost:
        return m2654();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:0x0639, code lost:
        return m2648();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:0x063e, code lost:
        return m2659();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0643, code lost:
        return m2664();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:177:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:179:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:182:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:183:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:184:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:188:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:189:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:190:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:192:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:194:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:195:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:196:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0041, code lost:
        if (r1.equals(m2663((byte) (73 - (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16)), "\u0001\u0002\u0001\f\r\u000e\n\u0013\b\u000b\t\u0007\u0005\u000e", 14 - (android.os.Process.myTid() >> 22)).intern()) != false) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0043, code lost:
        r4 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x005c, code lost:
        if (r1.equals(m2653(true, new int[]{74, 17, 29, 0}, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000").intern()) != false) goto L_0x04e9;
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2667(java.lang.String r18, java.util.List<java.lang.Object> r19, com.ironsource.adqualitysdk.sdk.i.ch r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            int r3 = r18.hashCode()
            r4 = 21
            r6 = 14
            r11 = 6
            r13 = 17
            java.lang.String r14 = ""
            r7 = 11
            r8 = 12
            r16 = 22
            r9 = 0
            r10 = 1
            r15 = 2
            r5 = 16
            r12 = 0
            switch(r3) {
                case -1836320845: goto L_0x04c8;
                case -1833890347: goto L_0x04a7;
                case -1803337567: goto L_0x0476;
                case -1712168770: goto L_0x044a;
                case -1409157227: goto L_0x041c;
                case -1362450249: goto L_0x03fc;
                case -1273813711: goto L_0x03e2;
                case -1249364341: goto L_0x03b6;
                case -1245993915: goto L_0x038e;
                case -1190960472: goto L_0x036d;
                case -1099149698: goto L_0x0349;
                case -1091371232: goto L_0x0324;
                case -1016025794: goto L_0x0300;
                case -924327250: goto L_0x02df;
                case -905814529: goto L_0x02c2;
                case -890333697: goto L_0x02a5;
                case -887729623: goto L_0x028c;
                case -869156349: goto L_0x0269;
                case -747967915: goto L_0x0242;
                case -333660891: goto L_0x0213;
                case -259609707: goto L_0x01f6;
                case -140869031: goto L_0x01d1;
                case 20418827: goto L_0x01af;
                case 108267695: goto L_0x0195;
                case 177098421: goto L_0x017a;
                case 213978610: goto L_0x0149;
                case 779164621: goto L_0x0115;
                case 801466981: goto L_0x00fa;
                case 1195083870: goto L_0x00d8;
                case 1323380041: goto L_0x00bf;
                case 1340011123: goto L_0x009a;
                case 1345250484: goto L_0x007a;
                case 1939710523: goto L_0x0060;
                case 2108820561: goto L_0x0046;
                case 2109208793: goto L_0x0024;
                default: goto L_0x0022;
            }
        L_0x0022:
            goto L_0x04e8
        L_0x0024:
            int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
            int r3 = r3 >> r5
            int r3 = 73 - r3
            byte r3 = (byte) r3
            int r4 = android.os.Process.myTid()
            int r4 = r4 >> 22
            int r6 = r6 - r4
            java.lang.String r4 = "\u0001\u0002\u0001\f\r\u000e\n\u0013\b\u000b\t\u0007\u0005\u000e"
            java.lang.String r3 = m2663(r3, r4, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
        L_0x0043:
            r4 = 4
            goto L_0x04e9
        L_0x0046:
            r3 = 74
            r5 = 29
            int[] r3 = new int[]{r3, r13, r5, r12}
            java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000"
            java.lang.String r3 = m2653(r10, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            goto L_0x04e9
        L_0x0060:
            r3 = 124(0x7c, float:1.74E-43)
            int[] r3 = new int[]{r3, r5, r12, r12}
            java.lang.String r4 = "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000"
            java.lang.String r3 = m2653(r10, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 26
            goto L_0x04e9
        L_0x007a:
            int r3 = android.view.View.combineMeasuredStates(r12, r12)
            int r3 = 56 - r3
            byte r3 = (byte) r3
            int r5 = android.view.View.getDefaultSize(r12, r12)
            int r4 = r4 - r5
            java.lang.String r5 = "\u000b\u0000\u0004\f\u000b\u0006\u0011\u0000\u0011\u0012\u0002\u0004\u0000\t\u0007\b\u0004\u0015\u000e\u0000¦"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 30
            goto L_0x04e9
        L_0x009a:
            r3 = 24
            int[] r3 = new int[]{r3, r7, r12, r15}
            java.lang.String r4 = "\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001"
            java.lang.String r3 = m2653(r10, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1660
            int r1 = r1 + 75
            int r3 = r1 % 128
            f1659 = r3
            int r1 = r1 % r15
            if (r1 == 0) goto L_0x00bc
            goto L_0x0043
        L_0x00bc:
            r4 = 3
            goto L_0x04e9
        L_0x00bf:
            r3 = 9
            int[] r3 = new int[]{r8, r8, r3, r12}
            java.lang.String r4 = "\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000"
            java.lang.String r3 = m2653(r10, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r15
            goto L_0x04e9
        L_0x00d8:
            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r3 = r3 >> r5
            int r3 = 104 - r3
            byte r3 = (byte) r3
            float r4 = android.graphics.PointF.length(r9, r9)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            int r4 = r4 + r8
            java.lang.String r6 = "\u0012\n\u0012\u0003\u0012\u000b\u0002\u0000\t\u0007\u0005\u000e"
            java.lang.String r3 = m2663(r3, r6, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r5
            goto L_0x04e9
        L_0x00fa:
            r3 = 50
            r4 = 13
            int[] r3 = new int[]{r3, r4, r5, r12}
            java.lang.String r4 = "\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r7
            goto L_0x04e9
        L_0x0115:
            int r3 = android.graphics.Color.argb(r12, r12, r12, r12)
            int r3 = 84 - r3
            byte r3 = (byte) r3
            int r4 = android.os.Process.getThreadPriority(r12)
            int r4 = r4 + 20
            int r4 = r4 >> r11
            r5 = 18
            int r4 = r4 + r5
            java.lang.String r5 = "\u000b\u0000\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1659
            int r1 = r1 + 123
            int r3 = r1 % 128
            f1660 = r3
            int r1 = r1 % r15
            if (r1 != 0) goto L_0x0145
            r4 = 81
            goto L_0x04e9
        L_0x0145:
            r4 = 19
            goto L_0x04e9
        L_0x0149:
            int r3 = android.view.ViewConfiguration.getPressedStateDuration()
            int r3 = r3 >> r5
            int r3 = r3 + 86
            byte r3 = (byte) r3
            int r4 = android.view.View.MeasureSpec.getSize(r12)
            int r4 = 22 - r4
            java.lang.String r5 = "\u000b\u0000\u0001\f\r\u000e\n\u0013\b\u000b\u000b\t\u0000\u0010\u0001\u0011\u0010\u0002\u0013\u000f\u0015\u0000"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1660
            int r1 = r1 + 111
            int r3 = r1 % 128
            f1659 = r3
            int r1 = r1 % r15
            if (r1 == 0) goto L_0x0176
            r4 = 47
            goto L_0x04e9
        L_0x0176:
            r4 = 18
            goto L_0x04e9
        L_0x017a:
            r3 = 63
            r4 = 4
            int[] r3 = new int[]{r3, r7, r4, r12}
            java.lang.String r4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 15
            goto L_0x04e9
        L_0x0195:
            r3 = 108(0x6c, float:1.51E-43)
            int[] r3 = new int[]{r3, r5, r12, r12}
            java.lang.String r4 = "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 25
            goto L_0x04e9
        L_0x01af:
            int r3 = android.view.View.combineMeasuredStates(r12, r12)
            int r3 = 87 - r3
            byte r3 = (byte) r3
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r4 = r4 >> r5
            r5 = 15
            int r4 = r4 + r5
            java.lang.String r5 = "\u000b\u0000\u0004\f\u000b\u0006\u0011\u0000\u0011\u0012\u0003\u0010\u000f\u0018¼"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r13
            goto L_0x04e9
        L_0x01d1:
            int r3 = android.graphics.drawable.Drawable.resolveOpacity(r12, r12)
            int r3 = r3 + 83
            byte r3 = (byte) r3
            int r4 = android.view.ViewConfiguration.getTouchSlop()
            r5 = 8
            int r4 = r4 >> r5
            r5 = 18
            int r4 = r4 + r5
            java.lang.String r5 = "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005\u0004\u0000\u0006\u0007\u0006\u0002"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 20
            goto L_0x04e9
        L_0x01f6:
            r3 = 19
            r4 = 7
            r5 = 140(0x8c, float:1.96E-43)
            int[] r3 = new int[]{r5, r3, r12, r4}
            java.lang.String r4 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 28
            goto L_0x04e9
        L_0x0213:
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            r4 = 8
            int r3 = r3 >> r4
            r4 = 33
            int r9 = 33 - r3
            byte r3 = (byte) r9
            int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            int r4 = r4 >> 24
            int r4 = r4 + r13
            java.lang.String r5 = "\u0001\u0002\u0003\u0016\u0012\u000b\u0002\u0000\t\u0007\b\u0004\u0000\t\u0007\b"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1659
            int r1 = r1 + 105
            int r1 = r1 % 128
            f1660 = r1
            r4 = 24
            goto L_0x04e9
        L_0x0242:
            long r3 = android.os.SystemClock.uptimeMillis()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = r3 + 125
            byte r3 = (byte) r3
            long r7 = android.widget.ExpandableListView.getPackedPositionForGroup(r12)
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            int r4 = 10 - r4
            java.lang.String r5 = "\u0012\n\u000b\u0017\t\u0002\r\u0007\u0007\u0005"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 13
            goto L_0x04e9
        L_0x0269:
            int r3 = android.view.KeyEvent.normalizeMetaState(r12)
            int r3 = r3 + 119
            byte r3 = (byte) r3
            r4 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r14, r4, r12, r12)
            int r4 = 5 - r4
            java.lang.String r5 = "\u0003\u0000\u0014\u000e\u0002\u000e"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 34
            goto L_0x04e9
        L_0x028c:
            r3 = 123(0x7b, float:1.72E-43)
            int[] r3 = new int[]{r12, r8, r3, r12}
            java.lang.String r4 = "\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r10
            goto L_0x04e9
        L_0x02a5:
            r3 = 35
            r4 = 62
            r5 = 15
            int[] r3 = new int[]{r3, r5, r4, r12}
            java.lang.String r4 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000"
            java.lang.String r3 = m2653(r10, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 5
            goto L_0x04e9
        L_0x02c2:
            r3 = 54
            r4 = 3
            r5 = 186(0xba, float:2.6E-43)
            int[] r3 = new int[]{r5, r11, r3, r4}
            java.lang.String r4 = "\u0000\u0001\u0001\u0001\u0000\u0001"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 32
            goto L_0x04e9
        L_0x02df:
            r3 = 48
            int r3 = android.text.TextUtils.indexOf(r14, r3, r12, r12)
            int r3 = r3 + 88
            byte r3 = (byte) r3
            int r4 = android.view.View.getDefaultSize(r12, r12)
            int r6 = r6 - r4
            java.lang.String r4 = "\u0012\n\u000e\f\r\u000e\n\u0013\b\u000b\t\u0007\u0005\u000e"
            java.lang.String r3 = m2663(r3, r4, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r8
            goto L_0x04e9
        L_0x0300:
            long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = r3 + 125
            byte r3 = (byte) r3
            int r4 = android.text.TextUtils.getCapsMode(r14, r12, r12)
            int r4 = r4 + r8
            java.lang.String r5 = "\u0012\n\u000b\u0017\u0014\u0011\u0001\u0002\t\u0007\u0005\u000e"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 10
            goto L_0x04e9
        L_0x0324:
            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r3 = r3 >> r5
            r4 = 33
            int r3 = r3 + r4
            byte r3 = (byte) r3
            float r4 = android.util.TypedValue.complexToFraction(r12, r9, r9)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            int r4 = r4 + 13
            java.lang.String r5 = "\u0012\n\u0012\b\u0000\t\u0007\b\u0003\u0006\u0007\u0005"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 8
            goto L_0x04e9
        L_0x0349:
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            int r3 = r3 + 53
            byte r3 = (byte) r3
            int r4 = android.os.Process.myTid()
            int r4 = r4 >> 22
            int r4 = 22 - r4
            java.lang.String r5 = "\u0001\u0002\u0001\f\r\u000e\n\u0013\b\u000b\u000b\t\u0000\u0010\u0001\u0011\u0010\u0002\u0013\u000f\u0015\u0000"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r11
            goto L_0x04e9
        L_0x036d:
            r3 = 159(0x9f, float:2.23E-43)
            r5 = 167(0xa7, float:2.34E-43)
            r6 = 15
            int[] r3 = new int[]{r3, r4, r5, r6}
            java.lang.String r4 = "\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            r1 = r1 ^ r10
            if (r1 == 0) goto L_0x038a
            goto L_0x04e8
        L_0x038a:
            r4 = 29
            goto L_0x04e9
        L_0x038e:
            int r3 = android.view.ViewConfiguration.getTapTimeout()
            int r3 = r3 >> r5
            int r3 = 124 - r3
            byte r3 = (byte) r3
            long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            r5 = 18
            int r4 = 18 - r4
            java.lang.String r5 = "\u0001\u0002\u0001\u0016\u0014\u0011\u0001\u0002\t\u0007\b\u0004\u0000\t\u0007\bá"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = r16
            goto L_0x04e9
        L_0x03b6:
            r3 = 180(0xb4, float:2.52E-43)
            r4 = 30
            int[] r3 = new int[]{r3, r11, r4, r15}
            java.lang.String r4 = "\u0001\u0001\u0001\u0000\u0001\u0000"
            java.lang.String r3 = m2653(r12, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1660
            r3 = 33
            int r1 = r1 + r3
            int r3 = r1 % 128
            f1659 = r3
            int r1 = r1 % r15
            if (r1 == 0) goto L_0x03de
            r4 = 60
            goto L_0x04e9
        L_0x03de:
            r4 = 31
            goto L_0x04e9
        L_0x03e2:
            r3 = 91
            int[] r3 = new int[]{r3, r13, r12, r12}
            java.lang.String r4 = "\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000"
            java.lang.String r3 = m2653(r10, r3, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 23
            goto L_0x04e9
        L_0x03fc:
            r3 = 33
            r4 = 107(0x6b, float:1.5E-43)
            r5 = 3
            r6 = 192(0xc0, float:2.69E-43)
            r7 = 15
            int[] r4 = new int[]{r6, r7, r4, r5}
            java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001"
            java.lang.String r4 = m2653(r10, r4, r5)
            java.lang.String r4 = r4.intern()
            boolean r1 = r1.equals(r4)
            if (r1 == 0) goto L_0x04e8
            r4 = r3
            goto L_0x04e9
        L_0x041c:
            long r3 = android.os.SystemClock.currentThreadTimeMillis()
            r5 = -1
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            int r3 = 54 - r3
            byte r3 = (byte) r3
            r4 = 16777229(0x100000d, float:2.3509923E-38)
            int r5 = android.graphics.Color.rgb(r12, r12, r12)
            int r5 = r5 + r4
            java.lang.String r4 = "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\u0003\u0006\u0007\u0005¨"
            java.lang.String r3 = m2663(r3, r4, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1659
            int r1 = r1 + 5
            int r1 = r1 % 128
            f1660 = r1
            r4 = r12
            goto L_0x04e9
        L_0x044a:
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            int r3 = r3 + 38
            byte r3 = (byte) r3
            int r4 = android.view.ViewConfiguration.getTouchSlop()
            r5 = 8
            int r4 = r4 >> r5
            int r4 = r4 + r7
            java.lang.String r5 = "\u0012\n\u000b\u0017\t\u0002\r\u0007\u0007\u0005"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1659
            int r1 = r1 + 39
            int r1 = r1 % 128
            f1660 = r1
            r4 = r6
            goto L_0x04e9
        L_0x0476:
            float r3 = android.media.AudioTrack.getMaxVolume()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            int r3 = r3 + 63
            byte r3 = (byte) r3
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()
            int r4 = r4 >> r5
            int r4 = r4 + 19
            java.lang.String r5 = "\u000b\u0000\u0001\f\r\u000e\n\u0013\b\u000b\t\u0007\b\u0004\u0000\t\u0007\b¥"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            int r1 = f1659
            int r1 = r1 + 77
            int r3 = r1 % 128
            f1660 = r3
            int r1 = r1 % r15
            if (r1 != 0) goto L_0x04a4
            r4 = 43
            goto L_0x04e9
        L_0x04a4:
            r4 = 27
            goto L_0x04e9
        L_0x04a7:
            float r3 = android.media.AudioTrack.getMinVolume()
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            int r3 = 49 - r3
            byte r3 = (byte) r3
            int r4 = android.view.View.resolveSize(r12, r12)
            int r7 = r7 - r4
            java.lang.String r4 = "\u0012\n\u000b\u0017\u0014\u0011\u0001\u0002\t\u0007"
            java.lang.String r3 = m2663(r3, r4, r7)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 9
            goto L_0x04e9
        L_0x04c8:
            r3 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r14, r3)
            int r3 = r3 + 116
            byte r3 = (byte) r3
            int r4 = android.text.TextUtils.getOffsetAfter(r14, r12)
            int r4 = r4 + r8
            java.lang.String r5 = "\u0012\n\u0012\b\u0000\t\u0007\b\u0003\u0006\u0007\u0005"
            java.lang.String r3 = m2663(r3, r5, r4)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x04e8
            r4 = 7
            goto L_0x04e9
        L_0x04e8:
            r4 = -1
        L_0x04e9:
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            switch(r4) {
                case 0: goto L_0x063f;
                case 1: goto L_0x063a;
                case 2: goto L_0x0635;
                case 3: goto L_0x0630;
                case 4: goto L_0x061e;
                case 5: goto L_0x0611;
                case 6: goto L_0x0604;
                case 7: goto L_0x05f9;
                case 8: goto L_0x05ef;
                case 9: goto L_0x05e5;
                case 10: goto L_0x05db;
                case 11: goto L_0x05d1;
                case 12: goto L_0x05c7;
                case 13: goto L_0x05bd;
                case 14: goto L_0x05b3;
                case 15: goto L_0x05a9;
                case 16: goto L_0x059f;
                case 17: goto L_0x058b;
                case 18: goto L_0x0576;
                case 19: goto L_0x056b;
                case 20: goto L_0x055e;
                case 21: goto L_0x0553;
                case 22: goto L_0x054e;
                case 23: goto L_0x0543;
                case 24: goto L_0x053e;
                case 25: goto L_0x0533;
                case 26: goto L_0x052e;
                case 27: goto L_0x0523;
                case 28: goto L_0x051e;
                case 29: goto L_0x0519;
                case 30: goto L_0x050c;
                case 31: goto L_0x0507;
                case 32: goto L_0x04fc;
                case 33: goto L_0x04f7;
                case 34: goto L_0x04f2;
                default: goto L_0x04f0;
            }
        L_0x04f0:
            goto L_0x0602
        L_0x04f2:
            org.json.JSONObject r1 = r17.m2628()
            return r1
        L_0x04f7:
            java.lang.Object r1 = r17.m2634()
            return r1
        L_0x04fc:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2633(r1)
            goto L_0x0602
        L_0x0507:
            java.lang.String r1 = r17.m2632()
            return r1
        L_0x050c:
            java.lang.Class<org.json.JSONObject> r1 = org.json.JSONObject.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            r0.m2652((org.json.JSONObject) r1)
            goto L_0x0602
        L_0x0519:
            org.json.JSONObject r1 = r17.m2629()
            return r1
        L_0x051e:
            java.lang.String r1 = r17.m2630()
            return r1
        L_0x0523:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2644(r1)
            goto L_0x0602
        L_0x052e:
            java.lang.String r1 = r17.m2631()
            return r1
        L_0x0533:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2638(r1)
            goto L_0x0602
        L_0x053e:
            java.lang.String r1 = r17.m2635()
            return r1
        L_0x0543:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2640(r1)
            goto L_0x0602
        L_0x054e:
            java.lang.String r1 = r17.m2637()
            return r1
        L_0x0553:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2642(r1)
            goto L_0x0602
        L_0x055e:
            java.lang.String r1 = r17.m2639()
            int r2 = f1660
            int r2 = r2 + 97
            int r2 = r2 % 128
            f1659 = r2
            return r1
        L_0x056b:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2636(r1)
            goto L_0x0602
        L_0x0576:
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.ironsource.adqualitysdk.sdk.i.hn r1 = com.ironsource.adqualitysdk.sdk.i.hn.m3212(r1)
            r0.m2655((com.ironsource.adqualitysdk.sdk.i.hn) r1)
            goto L_0x0602
        L_0x058b:
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.ironsource.adqualitysdk.sdk.i.hn r1 = com.ironsource.adqualitysdk.sdk.i.hn.m3212(r1)
            r0.m2660((com.ironsource.adqualitysdk.sdk.i.hn) r1)
            goto L_0x0602
        L_0x059f:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.util.List r1 = (java.util.List) r1
            r0.m2658((java.util.List<java.lang.String>) r1)
            goto L_0x0602
        L_0x05a9:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2661((java.lang.String) r1)
            goto L_0x0602
        L_0x05b3:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.util.List r1 = (java.util.List) r1
            r0.m2662((java.util.List<java.lang.String>) r1)
            goto L_0x0602
        L_0x05bd:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2656((java.lang.String) r1)
            goto L_0x0602
        L_0x05c7:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.util.List r1 = (java.util.List) r1
            r0.m2666((java.util.List<java.lang.String>) r1)
            goto L_0x0602
        L_0x05d1:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2665((java.lang.String) r1)
            goto L_0x0602
        L_0x05db:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.util.List r1 = (java.util.List) r1
            r0.m2650((java.util.List<java.lang.String>) r1)
            goto L_0x0602
        L_0x05e5:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2649((java.lang.String) r1)
            goto L_0x0602
        L_0x05ef:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r1)
            java.util.List r1 = (java.util.List) r1
            r0.m2647((java.util.List<java.lang.String>) r1)
            goto L_0x0602
        L_0x05f9:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r12, r3)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2646((java.lang.String) r1)
        L_0x0602:
            r1 = 0
            return r1
        L_0x0604:
            com.ironsource.adqualitysdk.sdk.i.hn r1 = r17.m2643()
            int r1 = r1.m3213()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L_0x0611:
            com.ironsource.adqualitysdk.sdk.i.hn r1 = r17.m2641()
            int r1 = r1.m3213()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L_0x061e:
            java.util.List r1 = r17.m2645()
            int r2 = f1659
            int r2 = r2 + 91
            int r3 = r2 % 128
            f1660 = r3
            int r2 = r2 % r15
            if (r2 == 0) goto L_0x062e
            return r1
        L_0x062e:
            r1 = 0
            throw r1
        L_0x0630:
            java.util.List r1 = r17.m2654()
            return r1
        L_0x0635:
            java.util.List r1 = r17.m2648()
            return r1
        L_0x063a:
            java.util.List r1 = r17.m2659()
            return r1
        L_0x063f:
            java.util.List r1 = r17.m2664()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dh.m2667(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static void m2657(String str, List<String> list) {
        int i = f1660 + 73;
        f1659 = i % 128;
        if (i % 2 != 0) {
            throw null;
        } else if (list != null && !TextUtils.isEmpty(str)) {
            f1659 = (f1660 + 91) % 128;
            if (!list.contains(str)) {
                list.add(str);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ｋ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2653(boolean r12, int[] r13, java.lang.String r14) {
        /*
            if (r14 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r14 = r14.getBytes(r0)
        L_0x0008:
            byte[] r14 = (byte[]) r14
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.h.f2208
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x0038 }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x0038 }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x0038 }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x0038 }
            char[] r8 = f1661     // Catch:{ all -> 0x0038 }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x0038 }
            if (r14 == 0) goto L_0x0049
            char[] r2 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
            r8 = r1
        L_0x0027:
            int r10 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r10 >= r4) goto L_0x0048
            byte r11 = r14[r10]     // Catch:{ all -> 0x0038 }
            if (r11 != r3) goto L_0x003a
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
            goto L_0x0041
        L_0x0038:
            r12 = move-exception
            goto L_0x008b
        L_0x003a:
            char r11 = r9[r10]     // Catch:{ all -> 0x0038 }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x0038 }
            r2[r10] = r8     // Catch:{ all -> 0x0038 }
        L_0x0041:
            char r8 = r2[r10]     // Catch:{ all -> 0x0038 }
            int r10 = r10 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r10     // Catch:{ all -> 0x0038 }
            goto L_0x0027
        L_0x0048:
            r9 = r2
        L_0x0049:
            if (r7 <= 0) goto L_0x0058
            char[] r14 = new char[r4]     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r9, r1, r14, r1, r4)     // Catch:{ all -> 0x0038 }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r14, r1, r9, r2, r7)     // Catch:{ all -> 0x0038 }
            java.lang.System.arraycopy(r14, r7, r9, r1, r2)     // Catch:{ all -> 0x0038 }
        L_0x0058:
            if (r12 == 0) goto L_0x006f
            char[] r12 = new char[r4]     // Catch:{ all -> 0x0038 }
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x005e:
            int r14 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r14 >= r4) goto L_0x006e
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x0038 }
            r12[r14] = r2     // Catch:{ all -> 0x0038 }
            int r14 = r14 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r14     // Catch:{ all -> 0x0038 }
            goto L_0x005e
        L_0x006e:
            r9 = r12
        L_0x006f:
            if (r6 <= 0) goto L_0x0084
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r1     // Catch:{ all -> 0x0038 }
        L_0x0073:
            int r12 = com.ironsource.adqualitysdk.sdk.i.h.f2207     // Catch:{ all -> 0x0038 }
            if (r12 >= r4) goto L_0x0084
            char r14 = r9[r12]     // Catch:{ all -> 0x0038 }
            r1 = r13[r5]     // Catch:{ all -> 0x0038 }
            int r14 = r14 - r1
            char r14 = (char) r14     // Catch:{ all -> 0x0038 }
            r9[r12] = r14     // Catch:{ all -> 0x0038 }
            int r12 = r12 + 1
            com.ironsource.adqualitysdk.sdk.i.h.f2207 = r12     // Catch:{ all -> 0x0038 }
            goto L_0x0073
        L_0x0084:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0038 }
            r12.<init>(r9)     // Catch:{ all -> 0x0038 }
            monitor-exit(r0)     // Catch:{ all -> 0x0038 }
            return r12
        L_0x008b:
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dh.m2653(boolean, int[], java.lang.String):java.lang.String");
    }
}
