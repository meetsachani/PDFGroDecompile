package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.ViewConfiguration;
import com.ironsource.adqualitysdk.sdk.ISAdQualityDeviceIdType;
import java.util.HashMap;
import java.util.Map;

public final class ao {

    /* renamed from: ﭴ  reason: contains not printable characters */
    private static int f339 = 0;

    /* renamed from: ﮌ  reason: contains not printable characters */
    private static int f340 = 1;

    /* renamed from: ﮐ  reason: contains not printable characters */
    private static char[] f341 = {53450, 34557, 31932, 53881, 34831, 32719, 54676};

    /* renamed from: ﱡ  reason: contains not printable characters */
    private static long f342 = -3457442536816159178L;

    /* renamed from: ﱟ  reason: contains not printable characters */
    private boolean f343 = false;

    /* renamed from: ﺙ  reason: contains not printable characters */
    private ISAdQualityDeviceIdType f344;

    /* renamed from: ﻏ  reason: contains not printable characters */
    private Map<String, String> f345 = new HashMap();

    /* renamed from: ﻐ  reason: contains not printable characters */
    private boolean f346 = false;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f347 = "";

    /* renamed from: ｋ  reason: contains not printable characters */
    private String f348 = "";

    /* renamed from: ﾇ  reason: contains not printable characters */
    private String f349 = m506(TextUtils.lastIndexOf("", '0', 0) + 8, ViewConfiguration.getMinimumFlingVelocity() >> 16, (char) (53380 - TextUtils.getOffsetBefore("", 0))).intern();

    /* renamed from: ﾒ  reason: contains not printable characters */
    private boolean f350 = true;

    /* renamed from: ﱟ  reason: contains not printable characters */
    public final void m507() {
        int i = f339 + 71;
        f340 = i % 128;
        int i2 = i % 2;
        this.f343 = true;
    }

    /* renamed from: ﱡ  reason: contains not printable characters */
    public final Map<String, String> m508() {
        int i = f339 + 89;
        f340 = i % 128;
        if (i % 2 != 0) {
            return this.f345;
        }
        throw null;
    }

    /* renamed from: ﺙ  reason: contains not printable characters */
    public final boolean m509() {
        int i = f340 + 105;
        f339 = i % 128;
        if (i % 2 == 0) {
            return this.f343;
        }
        throw null;
    }

    /* renamed from: ﻏ  reason: contains not printable characters */
    public final ISAdQualityDeviceIdType m510() {
        int i = f340;
        ISAdQualityDeviceIdType iSAdQualityDeviceIdType = this.f344;
        int i2 = i + 89;
        f339 = i2 % 128;
        if (i2 % 2 == 0) {
            return iSAdQualityDeviceIdType;
        }
        throw null;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final void m511(String str) {
        int i = f340 + 71;
        int i2 = i % 128;
        f339 = i2;
        int i3 = i % 2;
        this.f347 = str;
        if (i3 == 0) {
            int i4 = i2 + 3;
            f340 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 28 / 0;
                return;
            }
            return;
        }
        throw null;
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final String m513() {
        int i = f340;
        String str = this.f347;
        int i2 = i + 13;
        f339 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 11 / 0;
        }
        return str;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final synchronized String m514() {
        String str;
        try {
            int i = f340 + 111;
            int i2 = i % 128;
            f339 = i2;
            if (i % 2 != 0) {
                str = this.f349;
                int i3 = 34 / 0;
            } else {
                str = this.f349;
            }
            int i4 = i2 + 29;
            f340 = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return str;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final synchronized void m520(String str) {
        int i = f339;
        int i2 = i + 97;
        f340 = i2 % 128;
        if (i2 % 2 != 0) {
            this.f349 = str;
            f340 = (i + 119) % 128;
        } else {
            this.f349 = str;
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final boolean m522() {
        int i = f339 + 59;
        f340 = i % 128;
        if (i % 2 != 0) {
            return this.f350;
        }
        int i2 = 29 / 0;
        return this.f350;
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final boolean m512() {
        int i = f339;
        boolean z = this.f346;
        f340 = (i + 105) % 128;
        return z;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m515(String str) {
        int i = f339;
        int i2 = i + 9;
        f340 = i2 % 128;
        int i3 = i2 % 2;
        this.f348 = str;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        int i5 = i + 37;
        f340 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final String m518() {
        int i = f340 + 111;
        f339 = i % 128;
        if (i % 2 == 0) {
            return this.f348;
        }
        throw null;
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m521(boolean z) {
        int i = f340;
        this.f350 = z;
        int i2 = i + 105;
        f339 = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    private static String m506(int i, int i2, char c) {
        String str;
        synchronized (a.f90) {
            try {
                char[] cArr = new char[i];
                a.f91 = 0;
                while (true) {
                    int i3 = a.f91;
                    if (i3 < i) {
                        cArr[i3] = (char) ((int) ((((long) f341[i2 + i3]) ^ (((long) i3) * f342)) ^ ((long) c)));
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

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m517(boolean z) {
        int i = (f339 + 7) % 128;
        f340 = i;
        this.f346 = z;
        f339 = (i + 85) % 128;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final void m519(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
        int i = f339 + 85;
        f340 = i % 128;
        int i2 = i % 2;
        this.f344 = iSAdQualityDeviceIdType;
        if (i2 == 0) {
            int i3 = 58 / 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m516(Map<String, String> map) {
        int i = f340 + 21;
        int i2 = i % 128;
        f339 = i2;
        int i3 = i % 2;
        this.f345 = map;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        f340 = (i2 + 51) % 128;
    }
}
