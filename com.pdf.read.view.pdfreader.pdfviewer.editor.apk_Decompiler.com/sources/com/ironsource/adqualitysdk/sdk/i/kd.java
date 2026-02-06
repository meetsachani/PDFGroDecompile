package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;

public final class kd {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private static int[] f2874 = {1132528989, 2100046207, 772621006, -1676773601, -1716838290, -2080332474, 853767237, 751506620, -426276183, -1502417308, 514087459, -18383282, -1766603228, -1108171582, 1414490676, -1944048013, -1066531493, 1796500921};

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static int f2875 = 0;

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static int f2876 = 1;

    /* renamed from: ﻐ  reason: contains not printable characters */
    public static String m3881(String str) {
        if (str == null || !(!s.m4075()) || (!m3887(str))) {
            f2876 = (f2875 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
            return null;
        }
        int i = 0;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
            new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            f2875 = (f2876 + 7) % 128;
            while (true) {
                int read = gZIPInputStream.read(bArr, i, 8192 - i);
                if (read != -1) {
                    i += read;
                    f2876 = (f2875 + 19) % 128;
                } else {
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return new String(bArr, m3886(new int[]{560130318, -1453844843, -1639978930, 1598181672}, 5 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
                }
            }
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static List<String> m3882(String str, String str2) {
        f2875 = (f2876 + 51) % 128;
        List<String> r1 = m3883(str, str2, false);
        f2875 = (f2876 + 87) % 128;
        return r1;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static String m3885(String str, String str2) {
        f2876 = (f2875 + 21) % 128;
        String substring = str.substring(0, str.length() - str2.length());
        int i = f2875 + 1;
        f2876 = i % 128;
        if (i % 2 == 0) {
            int i2 = 30 / 0;
        }
        return substring;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static int m3888(String str, String str2) {
        int i = 0;
        String[] split = str.replaceAll(m3886(new int[]{985409169, -359610529, 2060529772, 1743535469}, 7 - View.MeasureSpec.getMode(0)).intern(), "").split(m3886(new int[]{-228065143, 445564217}, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2).intern());
        String[] split2 = str2.replaceAll(m3886(new int[]{985409169, -359610529, 2060529772, 1743535469}, View.MeasureSpec.makeMeasureSpec(0, 0) + 7).intern(), "").split(m3886(new int[]{-228065143, 445564217}, 1 - Process.getGidForName("")).intern());
        while (i < split.length) {
            f2875 = (f2876 + 117) % 128;
            if (i >= split2.length || !split[i].equals(split2[i])) {
                break;
            }
            int i2 = (f2875 + 25) % 128;
            f2876 = i2;
            i++;
            f2875 = (i2 + 11) % 128;
        }
        if (i >= split.length || i >= split2.length) {
            int signum = Integer.signum(split.length - split2.length);
            int i3 = f2876 + 31;
            f2875 = i3 % 128;
            if (i3 % 2 == 0) {
                return signum;
            }
            throw null;
        }
        f2875 = (f2876 + 55) % 128;
        return Integer.signum(Integer.valueOf(split[i]).compareTo(Integer.valueOf(split2[i])));
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public static boolean m3893(String str) {
        f2875 = (f2876 + 71) % 128;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean matches = str.matches(m3886(new int[]{-1656398929, 1521400588, -1725874605, 1404441267, 1359639015, -641560657, 1095001018, -1965658872}, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 14).intern());
        f2876 = (f2875 + 55) % 128;
        return matches;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    private static List<String> m3883(String str, String str2, boolean z) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        while (matcher.find()) {
            if (matcher.groupCount() == 0) {
                int i = f2875 + 63;
                f2876 = i % 128;
                if (i % 2 != 0) {
                    arrayList.add(matcher.group());
                    if (z) {
                        return arrayList;
                    }
                } else {
                    arrayList.add(matcher.group());
                    throw null;
                }
            } else {
                for (int i2 = 1; i2 <= matcher.groupCount(); i2++) {
                    f2875 = (f2876 + 5) % 128;
                    arrayList.add(matcher.group(i2));
                    if (z) {
                        return arrayList;
                    }
                }
                f2875 = (f2876 + 89) % 128;
            }
        }
        return arrayList;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public static boolean m3887(String str) {
        if (s.m4075()) {
            int i = (f2876 + 33) % 128;
            f2875 = i;
            f2876 = (i + 85) % 128;
            return false;
        }
        try {
            new GZIPInputStream(new ByteArrayInputStream(Base64.decode(str, 0)));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    private static String m3886(int[] iArr, int i) {
        String str;
        synchronized (d.f1608) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[(iArr.length << 1)];
                int[] iArr2 = (int[]) f2874.clone();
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
    public static List<String> m3892(String str, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jSONArray.length()) {
            int i2 = f2876 + 1;
            f2875 = i2 % 128;
            if (i2 % 2 != 0) {
                arrayList.addAll(m3883(str, jSONArray.optString(i), false));
                i += 67;
            } else {
                arrayList.addAll(m3883(str, jSONArray.optString(i), false));
                i++;
            }
            f2876 = (f2875 + 95) % 128;
        }
        return arrayList;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public static boolean m3884(String str, int i) {
        if (TextUtils.isEmpty(str) || str.length() <= 0 || str.length() > i) {
            f2876 = (f2875 + 23) % 128;
            return false;
        }
        f2876 = (f2875 + 47) % 128;
        return true;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static String m3891(String str, JSONArray jSONArray, boolean z) {
        f2875 = (f2876 + 73) % 128;
        int i = 0;
        while (i < jSONArray.length()) {
            int i2 = f2875 + 119;
            f2876 = i2 % 128;
            if (i2 % 2 != 0) {
                String r1 = m3890(str, jSONArray.optString(i), z);
                if (r1 != null) {
                    f2876 = (f2875 + 69) % 128;
                    return r1;
                }
                i++;
            } else {
                m3890(str, jSONArray.optString(i), z);
                throw null;
            }
        }
        return null;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public static String m3890(String str, String str2, boolean z) {
        if (!(!z)) {
            str2 = m3889(str2);
        }
        List<String> r1 = m3883(str, str2, true);
        if (r1.size() <= 0) {
            return null;
        }
        f2875 = (f2876 + 1) % 128;
        String str3 = r1.get(0);
        f2875 = (f2876 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return str3;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    private static String m3889(String str) {
        f2876 = (f2875 + 25) % 128;
        if (!TextUtils.isEmpty(str)) {
            if (!str.startsWith(m3886(new int[]{-868200626, -230600055}, View.resolveSize(0, 0) + 1).intern())) {
                str = C5436HISPj7KHQ7.cWbN6pumKk(new StringBuilder(), m3886(new int[]{-1503753903, -986068475, -1279442120, -436675457}, 8 - Color.argb(0, 0, 0, 0)), str);
            }
            if (!str.endsWith(m3886(new int[]{-696718996, 273500843}, View.resolveSize(0, 0) + 1).intern())) {
                str = C5436HISPj7KHQ7.OooOOOo(C2371HISPj7KHQ7.OooOO0O(str), m3886(new int[]{-397471083, -2042626781, 368099735, -712857515}, 7 - TextUtils.indexOf("", "", 0, 0)));
                f2875 = (f2876 + 91) % 128;
            }
        }
        int i = f2875 + Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2876 = i % 128;
        if (i % 2 != 0) {
            return str;
        }
        throw null;
    }
}
