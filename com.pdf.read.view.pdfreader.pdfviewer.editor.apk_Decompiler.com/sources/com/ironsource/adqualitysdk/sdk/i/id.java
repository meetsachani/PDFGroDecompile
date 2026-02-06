package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.Cif;
import java.util.HashMap;

public final class id {

    /* renamed from: ﻐ  reason: contains not printable characters */
    private String f2385;

    /* renamed from: ﻛ  reason: contains not printable characters */
    private ii f2386;

    /* renamed from: ｋ  reason: contains not printable characters */
    private Cif f2387 = new Cif(ib.f2377, this.f2388.getPackageName(), ij.m3451(this.f2388), this.f2385);

    /* renamed from: ﾒ  reason: contains not printable characters */
    private Context f2388;

    public id(Context context, String str, String str2) {
        this.f2388 = context.getApplicationContext();
        this.f2385 = str2;
        this.f2386 = new ii(this.f2388, str);
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final int m3413(String str) {
        try {
            return this.f2386.m3444(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final void m3414(String str) {
        try {
            this.f2386.m3443(str);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final HashMap<String, String> m3415(String str, int i) {
        try {
            HashMap<String, String> r5 = this.f2386.m3445(str, i);
            HashMap<String, String> hashMap = new HashMap<>();
            for (String next : r5.keySet()) {
                String str2 = r5.get(next);
                if (str2 != null && !TextUtils.isEmpty(str2)) {
                    try {
                        hashMap.put(next, this.f2387.m3423(str2));
                    } catch (Cif.c unused) {
                    }
                }
            }
            return hashMap;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final String m3416(String str) {
        try {
            String r2 = this.f2386.m3446(str);
            if (r2 == null || TextUtils.isEmpty(r2)) {
                return r2;
            }
            try {
                return this.f2387.m3423(r2);
            } catch (Cif.c unused) {
                return "";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: ﾒ  reason: contains not printable characters */
    public final void m3417(String str, String str2) {
        try {
            this.f2386.m3442(str, this.f2387.m3422(str2));
        } catch (Throwable unused) {
        }
    }
}
