package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

public final class eg extends ej {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int f1905 = 0;

    /* renamed from: ｋ  reason: contains not printable characters */
    private static int f1906 = 1;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int[] f1907 = {-405170401, 90346153, -500461674, -1283309533, -2011764121, -1886511268, 536288967, -1998981079, -1265893219, -1573804769, -1515868198, -168166575, 117959913, -968067837, 393849155, 669992311, -1830006624, 45022515};

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee f1908;

    public eg(ee eeVar, ee eeVar2, ee eeVar3, dm dmVar) {
        super(eeVar, eeVar2, dmVar);
        this.f1908 = eeVar3;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static String m2896(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f1907.clone();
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

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ee m2897() {
        int i = f1905;
        ee eeVar = this.f1908;
        f1906 = (i + 83) % 128;
        return eeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eg.class == obj.getClass()) {
            if (!super.equals(obj)) {
                f1905 = (f1906 + 19) % 128;
                return false;
            }
            eg egVar = (eg) obj;
            ee eeVar = this.f1908;
            if (eeVar != null) {
                int i = f1906 + 27;
                f1905 = i % 128;
                int i2 = i % 2;
                ee eeVar2 = egVar.f1908;
                if (i2 == 0) {
                    return eeVar.equals(eeVar2);
                }
                eeVar.equals(eeVar2);
                throw null;
            } else if (egVar.f1908 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        f1906 = (f1905 + 107) % 128;
        int hashCode = super.hashCode() * 31;
        ee eeVar = this.f1908;
        int hashCode2 = hashCode + (eeVar != null ? eeVar.hashCode() : 0);
        int i = f1906 + 17;
        f1905 = i % 128;
        if (i % 2 == 0) {
            return hashCode2;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(m2896(new int[]{-2133606961, 677274057}, 3 - KeyEvent.getDeadChar(0, 0)).intern());
        sb.append(m2897().toString());
        String obj = sb.toString();
        f1906 = (f1905 + 105) % 128;
        return obj;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final du m2898(dr drVar, cp cpVar) {
        f1906 = (f1905 + 115) % 128;
        du r2 = m2904().m2890(drVar, cpVar);
        du r3 = m2897().m2890(drVar, cpVar);
        try {
            Object r11 = m2905().m2890(drVar, cpVar).m2839();
            if (r11 instanceof JSONObject) {
                ((JSONObject) r11).put((String) r2.m2839(), r3.m2839());
            } else if (r11 instanceof JSONArray) {
                ((JSONArray) r11).put(r2.m2844().intValue(), r3.m2839());
            } else if (r11 instanceof Map) {
                int i = f1906 + 53;
                f1905 = i % 128;
                if (i % 2 == 0) {
                    ((Map) r11).put(r2.m2839(), r3.m2839());
                } else {
                    ((Map) r11).put(r2.m2839(), r3.m2839());
                    throw null;
                }
            } else if (r11 instanceof List) {
                ((List) r11).set(r2.m2844().intValue(), r3.m2839());
            } else if (r11.getClass().isArray()) {
                ((Object[]) r11)[r2.m2844().intValue()] = r3.m2839();
                f1905 = (f1906 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            } else {
                String r22 = cpVar.m2291();
                StringBuilder sb = new StringBuilder();
                sb.append(m2896(new int[]{-1663869227, -10748094, -484951422, -2076391795, 399102204, -7247341, 2146948538, -622712800, -418522293, -1931587187, -1694235183, -806785779, 1778035557, -729110223, 835476238, -1688099229, -136523524, -241334155, 1564979787, 1844983954, -733406461, 1853471376}, 41 - TextUtils.lastIndexOf("", '0', 0, 0)).intern());
                sb.append(this);
                sb.append(m2889());
                sb.append(m2896(new int[]{386129766, 245734933, 1167976963, 2015217694, 1530180641, -520103584, 1063949491, -936832285, 1453749157, 1084501516, 1072069617, -305005421, 269882778, 2065630678, -1817936495, -1752843798, 1637611197, 313505183, -613815350, -1358209972, -1412307754, 700152628}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 41).intern());
                sb.append(r11);
                cq.m2437(r22, sb.toString(), (Throwable) null);
            }
        } catch (Exception e) {
            String r12 = cpVar.m2291();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m2896(new int[]{-1663869227, -10748094, -484951422, -2076391795, 399102204, -7247341, 2146948538, -622712800, -418522293, -1931587187, -1694235183, -806785779, 1778035557, -729110223, 835476238, -1688099229, -136523524, -241334155, 1564979787, 1844983954, -733406461, 1853471376}, TextUtils.getOffsetBefore("", 0) + 42).intern());
            sb2.append(this);
            sb2.append(m2889());
            cq.m2437(r12, sb2.toString(), e);
        }
        int i2 = f1906 + 73;
        f1905 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 84 / 0;
        }
        return r3;
    }
}
