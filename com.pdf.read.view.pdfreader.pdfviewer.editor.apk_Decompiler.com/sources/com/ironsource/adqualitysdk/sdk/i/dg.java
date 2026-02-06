package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class dg extends cz implements ck {

    /* renamed from: ﭖ  reason: contains not printable characters */
    private static int f1645 = 0;

    /* renamed from: ﭸ  reason: contains not printable characters */
    private static int f1646 = 1;

    /* renamed from: ﮉ  reason: contains not printable characters */
    private static boolean f1647 = true;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static boolean f1648 = true;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char[] f1649 = {142, 128, 143, '\\', 127, 145, 141, 132, 'd', 130, 'o', 148, 139, '_', 'p', 135, 'a', 137, '|', 'n', 138, 144, '~', 131, 129};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static char[] f1650;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private static long f1651 = -3052281562068317568L;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private static int f1652 = 27;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private final List<String> f1653 = new ArrayList();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f1654;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f1655;

    /* renamed from: ｋ  reason: contains not printable characters */
    private hi f1656;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private final JSONObject f1657 = new JSONObject();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private String f1658;

    static {
        char[] cArr = new char[Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE];
        // fill-array-data instruction
        cArr[0] = 103;
        cArr[1] = -29979;
        cArr[2] = 5492;
        cArr[3] = -24639;
        cArr[4] = 10852;
        cArr[5] = -19210;
        cArr[6] = 16229;
        cArr[7] = -13838;
        cArr[8] = 21620;
        cArr[9] = -8471;
        cArr[10] = 26995;
        cArr[11] = -3099;
        cArr[12] = 32370;
        cArr[13] = 2249;
        cArr[14] = -27804;
        cArr[15] = 103;
        cArr[16] = -29979;
        cArr[17] = 5492;
        cArr[18] = -24634;
        cArr[19] = 10857;
        cArr[20] = -19218;
        cArr[21] = 16225;
        cArr[22] = -13844;
        cArr[23] = 21589;
        cArr[24] = -8462;
        cArr[25] = 26988;
        cArr[26] = 97;
        cArr[27] = -29980;
        cArr[28] = 5476;
        cArr[29] = -24621;
        cArr[30] = 10863;
        cArr[31] = -19211;
        cArr[32] = 16242;
        cArr[33] = -13853;
        cArr[34] = 21605;
        cArr[35] = -8491;
        cArr[36] = 26994;
        cArr[37] = -3092;
        cArr[38] = 103;
        cArr[39] = -29979;
        cArr[40] = 5492;
        cArr[41] = -24639;
        cArr[42] = 10852;
        cArr[43] = -19210;
        cArr[44] = 16229;
        cArr[45] = -13838;
        cArr[46] = 21620;
        cArr[47] = -8471;
        cArr[48] = 26995;
        cArr[49] = -3099;
        cArr[50] = 32370;
        cArr[51] = 2249;
        cArr[52] = -27804;
        cArr[53] = 7635;
        cArr[54] = -22417;
        cArr[55] = 13045;
        cArr[56] = -17038;
        cArr[57] = 18403;
        cArr[58] = -11675;
        cArr[59] = -21671;
        cArr[60] = 8655;
        cArr[61] = -16802;
        cArr[62] = 13548;
        cArr[63] = -32445;
        cArr[64] = 8132;
        cArr[65] = -27573;
        cArr[66] = 25286;
        cArr[67] = -129;
        cArr[68] = 30168;
        cArr[69] = -15802;
        cArr[70] = 22777;
        cArr[71] = -10939;
        cArr[72] = -23585;
        cArr[73] = 14424;
        cArr[74] = -18743;
        cArr[75] = 847;
        cArr[76] = 115;
        cArr[77] = -29979;
        cArr[78] = 5492;
        cArr[79] = -24621;
        cArr[80] = 10863;
        cArr[81] = -19211;
        cArr[82] = 16242;
        cArr[83] = -13853;
        cArr[84] = 21605;
        cArr[85] = -8491;
        cArr[86] = 26994;
        cArr[87] = -3092;
        cArr[88] = 32339;
        cArr[89] = 2287;
        cArr[90] = -27787;
        cArr[91] = 7666;
        cArr[92] = -22429;
        cArr[93] = 13029;
        cArr[94] = 103;
        cArr[95] = -29979;
        cArr[96] = 5492;
        cArr[97] = -24639;
        cArr[98] = 10852;
        cArr[99] = -19210;
        cArr[100] = 16229;
        cArr[101] = -13838;
        cArr[102] = 21620;
        cArr[103] = -8471;
        cArr[104] = 26995;
        cArr[105] = -3099;
        cArr[106] = 32370;
        cArr[107] = 2259;
        cArr[108] = -27793;
        cArr[109] = 7669;
        cArr[110] = -22414;
        cArr[111] = 13027;
        cArr[112] = -17051;
        cArr[113] = 18378;
        cArr[114] = -11661;
        cArr[115] = 23791;
        cArr[116] = -6290;
        cArr[117] = -4492;
        cArr[118] = 25839;
        cArr[119] = -1206;
        cArr[120] = 29171;
        cArr[121] = -15249;
        cArr[122] = 23278;
        f1650 = cArr;
    }

    /* renamed from: ﭖ  reason: contains not printable characters */
    private JSONObject m2603() {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = this.f1655;
            if (str != null) {
                f1645 = (f1646 + 29) % 128;
                if (this.f1656 != null) {
                    jSONObject.putOpt(ik.f2482, str);
                    jSONObject.putOpt(ik.f2483, Integer.valueOf(this.f1656.m3196()));
                    f1645 = (f1646 + 79) % 128;
                }
            }
            jSONObject.putOpt(ik.f2477, this.f1654);
            jSONObject.putOpt(ik.f2480, this.f1658);
            if (this.f1653.size() > 0) {
                jSONObject.putOpt(ik.f2474, new JSONArray(this.f1653));
            }
            if (this.f1657.length() > 0) {
                jSONObject.putOpt(ik.f2481, this.f1657.toString());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* renamed from: ﭴ  reason: contains not printable characters */
    private Object m2604() {
        boolean z = true;
        if (TextUtils.isEmpty(this.f1655)) {
            f1645 = (f1646 + 57) % 128;
            if (!(!TextUtils.isEmpty(this.f1654)) && TextUtils.isEmpty(this.f1658)) {
                int i = f1645 + 31;
                f1646 = i % 128;
                if (i % 2 == 0) {
                    this.f1653.size();
                    throw null;
                } else if (this.f1653.size() <= 0) {
                    f1645 = (f1646 + 37) % 128;
                    z = false;
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* renamed from: ﮐ  reason: contains not printable characters */
    private JSONObject m2605() {
        int i = (f1646 + 109) % 128;
        f1645 = i;
        JSONObject jSONObject = this.f1657;
        f1646 = (i + 37) % 128;
        return jSONObject;
    }

    /* renamed from: ﱟ  reason: contains not printable characters */
    private Object m2606() {
        f1645 = (f1646 + 1) % 128;
        String optString = this.f1657.optString(ik.f2480);
        int i = f1646 + 51;
        f1645 = i % 128;
        if (i % 2 == 0) {
            return optString;
        }
        throw null;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private String m2607() {
        f1645 = (f1646 + 17) % 128;
        String optString = this.f1657.optString(ik.f2482);
        int i = f1645 + 45;
        f1646 = i % 128;
        if (i % 2 != 0) {
            return optString;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private String m2609() {
        f1646 = (f1645 + 11) % 128;
        String optString = this.f1657.optString(ik.f2474);
        int i = f1645 + 33;
        f1646 = i % 128;
        if (i % 2 != 0) {
            return optString;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private String m2611() {
        int i = f1646 + 11;
        f1645 = i % 128;
        if (i % 2 == 0) {
            return this.f1657.optString(ik.f2477);
        }
        this.f1657.optString(ik.f2477);
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String m2613() {
        int i = (f1646 + 113) % 128;
        f1645 = i;
        String str = this.f1655;
        f1646 = (i + 15) % 128;
        return str;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private void m2618(String str) {
        int i = f1645;
        this.f1655 = str;
        int i2 = i + 113;
        f1646 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private String m2619() {
        int i = (f1646 + 71) % 128;
        f1645 = i;
        String str = this.f1658;
        int i2 = i + 7;
        f1646 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return str;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private hi m2621() {
        int i = f1645;
        hi hiVar = this.f1656;
        int i2 = i + 103;
        f1646 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
        return hiVar;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2625(hi hiVar) {
        int i = f1646 + 85;
        f1645 = i % 128;
        int i2 = i % 2;
        this.f1656 = hiVar;
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    private void m2608(String str) {
        f1645 = (f1646 + 57) % 128;
        try {
            this.f1657.put(ik.f2477, str);
            f1645 = (f1646 + 53) % 128;
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    private void m2610(String str) {
        f1645 = (f1646 + 17) % 128;
        try {
            this.f1657.put(ik.f2474, str);
            f1645 = (f1646 + 73) % 128;
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    private void m2612(String str) {
        f1646 = (f1645 + 103) % 128;
        try {
            this.f1657.put(ik.f2480, str);
            f1646 = (f1645 + 45) % 128;
        } catch (JSONException unused) {
        }
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2616(List<String> list) {
        Iterator<String> it2 = list.iterator();
        int i = f1646 + 47;
        while (true) {
            f1645 = i % 128;
            if (it2.hasNext()) {
                int i2 = f1646 + 77;
                f1645 = i2 % 128;
                if (i2 % 2 == 0) {
                    m2620(it2.next());
                    i = f1646 + 115;
                } else {
                    m2620(it2.next());
                    throw null;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String m2617() {
        int i = f1645 + 33;
        f1646 = i % 128;
        if (i % 2 != 0) {
            return this.f1654;
        }
        int i2 = 79 / 0;
        return this.f1654;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private void m2620(String str) {
        int i = f1646 + 113;
        f1645 = i % 128;
        if (i % 2 != 0) {
            TextUtils.isEmpty(str);
            throw null;
        } else if (!TextUtils.isEmpty(str) && !this.f1653.contains(str)) {
            this.f1653.add(str);
            f1645 = (f1646 + 99) % 128;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private void m2622(String str) {
        int i = f1646 + 5;
        int i2 = i % 128;
        f1645 = i2;
        int i3 = i % 2;
        this.f1654 = str;
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        f1646 = (i2 + 25) % 128;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private void m2626(String str) {
        int i = f1646 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1645 = i % 128;
        int i2 = i % 2;
        this.f1658 = str;
        if (i2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private List<String> m2624() {
        int i = (f1645 + 1) % 128;
        f1646 = i;
        List<String> list = this.f1653;
        int i2 = i + 49;
        f1645 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 31 / 0;
        }
        return list;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0372, code lost:
        m2616((java.util.List<java.lang.String>) (java.util.List) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, java.util.List.class));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x037f, code lost:
        m2620((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x038e, code lost:
        return m2624();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x038f, code lost:
        m2626((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
        r1 = f1645 + com.vungle.ads.internal.protos.Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x03a1, code lost:
        return m2619();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x03a2, code lost:
        m2622((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x03b0, code lost:
        return m2617();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x03b1, code lost:
        m2625(com.ironsource.adqualitysdk.sdk.i.hi.m3193(((java.lang.Integer) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, java.lang.Integer.class)).intValue()));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x03c9, code lost:
        if (m2621() == null) goto L_0x03f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x03cb, code lost:
        r1 = f1645 + 47;
        f1646 = r1 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:114:0x03d5, code lost:
        if ((r1 % 2) != 0) goto L_0x03e8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x03d7, code lost:
        r4 = 13 / 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x03e7, code lost:
        return java.lang.Integer.valueOf(m2621().m3196());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:0x03f4, code lost:
        return java.lang.Integer.valueOf(m2621().m3196());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x03f5, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:120:0x03f6, code lost:
        m2618((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x03ff, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x0404, code lost:
        return m2613();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x010b, code lost:
        if (r1.equals(m2623((android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16) + 18, 76 - (android.view.ViewConfiguration.getFadingEdgeLength() >> 16), (char) android.view.View.combineMeasuredStates(0, 0)).intern()) != false) goto L_0x0314;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0140, code lost:
        if (r1.equals(m2614((java.lang.String) null, (int[]) null, ((byte) android.view.KeyEvent.getModifierMetaStateMask()) + 128, "").intern()) != false) goto L_0x0142;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0142, code lost:
        r5 = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0199, code lost:
        if (r1.equals(m2614((java.lang.String) null, (int[]) null, android.os.Process.getGidForName("") + 128, "").intern()) != false) goto L_0x019b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x01d6, code lost:
        if (r1.equals(m2614((java.lang.String) null, (int[]) null, android.view.KeyEvent.keyCodeFromString("") + 127, "").intern()) != false) goto L_0x01d8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x01d8, code lost:
        r5 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0314, code lost:
        r1 = java.lang.String.class;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0316, code lost:
        switch(r5) {
            case 0: goto L_0x0400;
            case 1: goto L_0x03f6;
            case 2: goto L_0x03c5;
            case 3: goto L_0x03b1;
            case 4: goto L_0x03ac;
            case 5: goto L_0x03a2;
            case 6: goto L_0x039d;
            case 7: goto L_0x038f;
            case 8: goto L_0x038a;
            case 9: goto L_0x037f;
            case 10: goto L_0x0372;
            case 11: goto L_0x036d;
            case 12: goto L_0x0362;
            case 13: goto L_0x035d;
            case 14: goto L_0x034a;
            case 15: goto L_0x0345;
            case 16: goto L_0x033a;
            case 17: goto L_0x0335;
            case 18: goto L_0x032a;
            case 19: goto L_0x0325;
            case 20: goto L_0x0320;
            case 21: goto L_0x031b;
            default: goto L_0x0319;
        };
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x031f, code lost:
        return m2603();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x0324, code lost:
        return m2604();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0329, code lost:
        return m2605();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x032a, code lost:
        m2610((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0339, code lost:
        return m2609();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x033a, code lost:
        m2612((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0349, code lost:
        return m2606();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x034a, code lost:
        m2608((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
        r1 = f1645 + 57;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0357, code lost:
        f1646 = r1 % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0361, code lost:
        return m2611();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0362, code lost:
        m2615((java.lang.String) com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, 0, r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0371, code lost:
        return m2607();
     */
    /* renamed from: ﾇ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m2627(java.lang.String r19, java.util.List<java.lang.Object> r20, com.ironsource.adqualitysdk.sdk.i.ch r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            int r3 = r19.hashCode()
            r5 = 17
            r6 = 12
            r8 = 15
            r9 = 10
            r10 = 20
            r12 = 6
            r13 = 8
            r14 = 48
            r15 = 0
            r16 = 2
            r17 = 16
            java.lang.String r7 = ""
            r4 = 0
            r11 = 0
            switch(r3) {
                case -2118395364: goto L_0x02f5;
                case -1836320845: goto L_0x02cc;
                case -1700761801: goto L_0x02a6;
                case -1409157227: goto L_0x028e;
                case -1296571754: goto L_0x0258;
                case -1247838300: goto L_0x0234;
                case -1207642840: goto L_0x021b;
                case -1091371232: goto L_0x0202;
                case -869156349: goto L_0x01db;
                case -772930430: goto L_0x01c2;
                case -407028174: goto L_0x019e;
                case -356418934: goto L_0x0185;
                case -140869031: goto L_0x015e;
                case 205499235: goto L_0x0145;
                case 236043435: goto L_0x012b;
                case 770797430: goto L_0x010f;
                case 779164621: goto L_0x00e9;
                case 1308044955: goto L_0x00ce;
                case 1396624783: goto L_0x009c;
                case 1924460979: goto L_0x0073;
                case 1964255575: goto L_0x0042;
                case 2056496294: goto L_0x0028;
                default: goto L_0x0025;
            }
        L_0x0025:
            r8 = -1
            goto L_0x019b
        L_0x0028:
            int r3 = android.view.View.getDefaultSize(r11, r11)
            int r3 = 127 - r3
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = 14
            goto L_0x0314
        L_0x0042:
            long r5 = android.os.SystemClock.currentThreadTimeMillis()
            r7 = -1
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r3 = 22 - r3
            int r5 = android.view.View.combineMeasuredStates(r11, r11)
            int r5 = 38 - r5
            int r6 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r6 = r6 >> 16
            char r6 = (char) r6
            java.lang.String r3 = m2623(r3, r5, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1646
            int r1 = r1 + 103
            int r1 = r1 % 128
            f1645 = r1
            r5 = 11
            goto L_0x0314
        L_0x0073:
            int r3 = android.text.TextUtils.indexOf(r7, r14, r11)
            r5 = 126(0x7e, float:1.77E-43)
            int r3 = 126 - r3
            java.lang.String r6 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1646
            int r1 = r1 + 53
            int r3 = r1 % 128
            f1645 = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0099
            goto L_0x0314
        L_0x0099:
            r5 = r10
            goto L_0x0314
        L_0x009c:
            float r3 = android.view.ViewConfiguration.getScrollFriction()
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            int r3 = r3 + r9
            int r5 = android.view.KeyEvent.keyCodeFromString(r7)
            int r5 = r5 + r8
            int r6 = android.text.TextUtils.indexOf(r7, r7, r11, r11)
            char r6 = (char) r6
            java.lang.String r3 = m2623(r3, r5, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1646
            int r1 = r1 + 51
            int r3 = r1 % 128
            f1645 = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x00cb
            r5 = 87
            goto L_0x0314
        L_0x00cb:
            r5 = r12
            goto L_0x0314
        L_0x00ce:
            int r3 = android.view.ViewConfiguration.getTapTimeout()
            int r3 = r3 >> 16
            int r3 = r3 + 127
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = 7
            goto L_0x0314
        L_0x00e9:
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            r5 = 18
            int r3 = r3 + r5
            int r6 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r6 = r6 >> 16
            int r6 = 76 - r6
            int r7 = android.view.View.combineMeasuredStates(r11, r11)
            char r7 = (char) r7
            java.lang.String r3 = m2623(r3, r6, r7)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            goto L_0x0314
        L_0x010f:
            int r3 = android.os.Process.getThreadPriority(r11)
            int r3 = r3 + r10
            int r3 = r3 >> r12
            int r3 = r3 + 127
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = r16
            goto L_0x0314
        L_0x012b:
            int r3 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r3 = (byte) r3
            int r3 = r3 + 128
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
        L_0x0142:
            r5 = 5
            goto L_0x0314
        L_0x0145:
            int r3 = android.view.View.MeasureSpec.getMode(r11)
            int r3 = 127 - r3
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = r6
            goto L_0x0314
        L_0x015e:
            int r3 = android.view.ViewConfiguration.getTouchSlop()
            int r3 = r3 >> r13
            int r3 = r3 + 127
            java.lang.String r6 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1646
            int r1 = r1 + 67
            int r3 = r1 % 128
            f1645 = r3
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0314
            r5 = 50
            goto L_0x0314
        L_0x0185:
            int r3 = android.os.Process.getGidForName(r7)
            int r3 = r3 + 128
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
        L_0x019b:
            r5 = r8
            goto L_0x0314
        L_0x019e:
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r3 = r3 >> 16
            int r3 = r3 + 127
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1646
            int r1 = r1 + 95
            int r1 = r1 % 128
            f1645 = r1
            r5 = 13
            goto L_0x0314
        L_0x01c2:
            int r3 = android.view.KeyEvent.keyCodeFromString(r7)
            int r3 = r3 + 127
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
        L_0x01d8:
            r5 = 3
            goto L_0x0314
        L_0x01db:
            int r3 = android.text.TextUtils.getTrimmedLength(r7)
            int r12 = r12 - r3
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r3 = r3 >> r13
            int r3 = 117 - r3
            r5 = 60928(0xee00, float:8.5378E-41)
            int r6 = android.graphics.Color.red(r11)
            int r6 = r6 + r5
            char r5 = (char) r6
            java.lang.String r3 = m2623(r12, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = 21
            goto L_0x0314
        L_0x0202:
            int r3 = android.text.TextUtils.lastIndexOf(r7, r14, r11)
            int r3 = r3 + 128
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = r9
            goto L_0x0314
        L_0x021b:
            int r3 = android.text.TextUtils.lastIndexOf(r7, r14)
            int r3 = r3 + 128
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = 1
            goto L_0x0314
        L_0x0234:
            int r3 = android.view.View.resolveSize(r11, r11)
            int r3 = r3 + 23
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r5 = r5 >> r13
            int r5 = r5 + 94
            int r6 = android.text.TextUtils.getOffsetBefore(r7, r11)
            char r6 = (char) r6
            java.lang.String r3 = m2623(r3, r5, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = 19
            goto L_0x0314
        L_0x0258:
            int r3 = android.text.TextUtils.indexOf(r7, r7, r11)
            int r3 = r3 + r5
            int r5 = android.graphics.Color.green(r11)
            int r5 = r5 + 59
            float r6 = android.util.TypedValue.complexToFraction(r11, r15, r15)
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            r7 = 43818(0xab2a, float:6.1402E-41)
            int r6 = r6 + r7
            char r6 = (char) r6
            java.lang.String r3 = m2623(r3, r5, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1645
            int r1 = r1 + 43
            int r3 = r1 % 128
            f1646 = r3
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x028a
            goto L_0x0142
        L_0x028a:
            r5 = r17
            goto L_0x0314
        L_0x028e:
            int r3 = android.graphics.Color.argb(r11, r11, r11, r11)
            int r3 = r3 + 127
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            r5 = r13
            goto L_0x0314
        L_0x02a6:
            int r3 = android.graphics.Color.alpha(r11)
            int r3 = 127 - r3
            java.lang.String r5 = ""
            java.lang.String r3 = m2614(r4, r4, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x0025
            int r1 = f1645
            int r1 = r1 + 71
            int r3 = r1 % 128
            f1646 = r3
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x02ca
            goto L_0x01d8
        L_0x02ca:
            r5 = 4
            goto L_0x0314
        L_0x02cc:
            int r3 = android.view.KeyEvent.keyCodeFromString(r7)
            int r6 = r6 - r3
            float r3 = android.media.AudioTrack.getMinVolume()
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            int r3 = r3 + 26
            long r7 = android.os.Process.getElapsedCpuTime()
            r9 = 0
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r8 = -1
            int r5 = r5 + r8
            char r5 = (char) r5
            java.lang.String r3 = m2623(r6, r3, r5)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x019b
            r5 = 9
            goto L_0x0314
        L_0x02f5:
            r8 = -1
            int r3 = android.text.TextUtils.indexOf(r7, r14)
            int r3 = r3 + 16
            int r5 = android.text.TextUtils.indexOf(r7, r7)
            int r6 = android.text.TextUtils.indexOf(r7, r7, r11, r11)
            char r6 = (char) r6
            java.lang.String r3 = m2623(r3, r5, r6)
            java.lang.String r3 = r3.intern()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x019b
            r5 = r11
        L_0x0314:
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            switch(r5) {
                case 0: goto L_0x0400;
                case 1: goto L_0x03f6;
                case 2: goto L_0x03c5;
                case 3: goto L_0x03b1;
                case 4: goto L_0x03ac;
                case 5: goto L_0x03a2;
                case 6: goto L_0x039d;
                case 7: goto L_0x038f;
                case 8: goto L_0x038a;
                case 9: goto L_0x037f;
                case 10: goto L_0x0372;
                case 11: goto L_0x036d;
                case 12: goto L_0x0362;
                case 13: goto L_0x035d;
                case 14: goto L_0x034a;
                case 15: goto L_0x0345;
                case 16: goto L_0x033a;
                case 17: goto L_0x0335;
                case 18: goto L_0x032a;
                case 19: goto L_0x0325;
                case 20: goto L_0x0320;
                case 21: goto L_0x031b;
                default: goto L_0x0319;
            }
        L_0x0319:
            goto L_0x03ff
        L_0x031b:
            org.json.JSONObject r1 = r18.m2603()
            return r1
        L_0x0320:
            java.lang.Object r1 = r18.m2604()
            return r1
        L_0x0325:
            org.json.JSONObject r1 = r18.m2605()
            return r1
        L_0x032a:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2610(r1)
            goto L_0x03ff
        L_0x0335:
            java.lang.String r1 = r18.m2609()
            return r1
        L_0x033a:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2612(r1)
            goto L_0x03ff
        L_0x0345:
            java.lang.Object r1 = r18.m2606()
            return r1
        L_0x034a:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2608(r1)
            int r1 = f1645
            int r1 = r1 + 57
        L_0x0357:
            int r1 = r1 % 128
            f1646 = r1
            goto L_0x03ff
        L_0x035d:
            java.lang.String r1 = r18.m2611()
            return r1
        L_0x0362:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2615((java.lang.String) r1)
            goto L_0x03ff
        L_0x036d:
            java.lang.String r1 = r18.m2607()
            return r1
        L_0x0372:
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.util.List r1 = (java.util.List) r1
            r0.m2616((java.util.List<java.lang.String>) r1)
            goto L_0x03ff
        L_0x037f:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2620(r1)
            goto L_0x03ff
        L_0x038a:
            java.util.List r1 = r18.m2624()
            return r1
        L_0x038f:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2626((java.lang.String) r1)
            int r1 = f1645
            int r1 = r1 + 123
            goto L_0x0357
        L_0x039d:
            java.lang.String r1 = r18.m2619()
            return r1
        L_0x03a2:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2622(r1)
            goto L_0x03ff
        L_0x03ac:
            java.lang.String r1 = r18.m2617()
            return r1
        L_0x03b1:
            java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            com.ironsource.adqualitysdk.sdk.i.hi r1 = com.ironsource.adqualitysdk.sdk.i.hi.m3193(r1)
            r0.m2625((com.ironsource.adqualitysdk.sdk.i.hi) r1)
            goto L_0x03ff
        L_0x03c5:
            com.ironsource.adqualitysdk.sdk.i.hi r1 = r18.m2621()
            if (r1 == 0) goto L_0x03f5
            int r1 = f1645
            int r1 = r1 + 47
            int r2 = r1 % 128
            f1646 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x03e8
            com.ironsource.adqualitysdk.sdk.i.hi r1 = r18.m2621()
            int r1 = r1.m3196()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2 = 13
            int r4 = r2 / 0
            return r1
        L_0x03e8:
            com.ironsource.adqualitysdk.sdk.i.hi r1 = r18.m2621()
            int r1 = r1.m3196()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            return r1
        L_0x03f5:
            return r4
        L_0x03f6:
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cz.m2562(r2, r11, r1)
            java.lang.String r1 = (java.lang.String) r1
            r0.m2618(r1)
        L_0x03ff:
            return r4
        L_0x0400:
            java.lang.String r1 = r18.m2613()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.m2627(java.lang.String, java.util.List, com.ironsource.adqualitysdk.sdk.i.ch):java.lang.Object");
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m2623(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f1650[i2 + i3]) ^ (((long) i3) * f1651)) ^ ((long) c)));
                        a.f91 = i3 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private void m2615(String str) {
        int i = f1645 + 55;
        f1646 = i % 128;
        if (i % 2 == 0) {
            try {
                this.f1657.put(ik.f2482, str);
                int i2 = 77 / 0;
            } catch (JSONException unused) {
                return;
            }
        } else {
            this.f1657.put(ik.f2482, str);
        }
        int i3 = f1645 + 91;
        f1646 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v9, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: ﻐ  reason: contains not printable characters */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String m2614(java.lang.String r5, int[] r6, int r7, java.lang.String r8) {
        /*
            if (r8 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r8 = r8.getBytes(r0)
        L_0x0008:
            byte[] r8 = (byte[]) r8
            if (r5 == 0) goto L_0x0010
            char[] r5 = r5.toCharArray()
        L_0x0010:
            char[] r5 = (char[]) r5
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.o.f2899
            monitor-enter(r0)
            char[] r1 = f1649     // Catch:{ all -> 0x0042 }
            int r2 = f1652     // Catch:{ all -> 0x0042 }
            boolean r3 = f1648     // Catch:{ all -> 0x0042 }
            r4 = 0
            if (r3 == 0) goto L_0x004b
            int r5 = r8.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0025:
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r6 >= r3) goto L_0x0044
            int r6 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            byte r3 = r8[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 + r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r6] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0025
        L_0x0042:
            r5 = move-exception
            goto L_0x00a5
        L_0x0044:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x004b:
            boolean r8 = f1647     // Catch:{ all -> 0x0042 }
            if (r8 == 0) goto L_0x007a
            int r6 = r5.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r6     // Catch:{ all -> 0x0042 }
            char[] r6 = new char[r6]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0056:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x0073
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            char r3 = r5[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r6[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0056
        L_0x0073:
            java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r5.<init>(r6)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r5
        L_0x007a:
            int r5 = r6.length     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2900 = r5     // Catch:{ all -> 0x0042 }
            char[] r5 = new char[r5]     // Catch:{ all -> 0x0042 }
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
        L_0x0081:
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            if (r8 >= r3) goto L_0x009e
            int r8 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = com.ironsource.adqualitysdk.sdk.i.o.f2900     // Catch:{ all -> 0x0042 }
            int r3 = r3 + -1
            int r4 = com.ironsource.adqualitysdk.sdk.i.o.f2901     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r4
            r3 = r6[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r7
            char r3 = r1[r3]     // Catch:{ all -> 0x0042 }
            int r3 = r3 - r2
            char r3 = (char) r3     // Catch:{ all -> 0x0042 }
            r5[r8] = r3     // Catch:{ all -> 0x0042 }
            int r4 = r4 + 1
            com.ironsource.adqualitysdk.sdk.i.o.f2901 = r4     // Catch:{ all -> 0x0042 }
            goto L_0x0081
        L_0x009e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0042 }
            r6.<init>(r5)     // Catch:{ all -> 0x0042 }
            monitor-exit(r0)     // Catch:{ all -> 0x0042 }
            return r6
        L_0x00a5:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dg.m2614(java.lang.String, int[], int, java.lang.String):java.lang.String");
    }
}
