package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

public final class iu {

    /* renamed from: ﻛ  reason: contains not printable characters */
    private String f2507;

    /* renamed from: ｋ  reason: contains not printable characters */
    private long f2508;

    /* renamed from: ﾇ  reason: contains not printable characters */
    private b f2509;

    public static class b {

        /* renamed from: ﾇ  reason: contains not printable characters */
        private String f2510;

        /* renamed from: ﾒ  reason: contains not printable characters */
        private int f2511;

        public b(int i, String str) {
            this.f2511 = i;
            this.f2510 = str;
        }

        /* renamed from: ﻐ  reason: contains not printable characters */
        public final int m3472() {
            return this.f2511;
        }

        /* renamed from: ﾒ  reason: contains not printable characters */
        public final String m3473() {
            return this.f2510;
        }
    }

    public iu(String str, int i, String str2, long j) {
        this.f2507 = str;
        this.f2508 = j;
        this.f2509 = new b(i, str2);
    }

    /* renamed from: ﻐ  reason: contains not printable characters */
    public final JSONObject m3468() throws JSONException {
        return !TextUtils.isEmpty(this.f2507) ? new JSONObject(this.f2507) : new JSONObject();
    }

    /* renamed from: ﻛ  reason: contains not printable characters */
    public final long m3469() {
        return this.f2508;
    }

    /* renamed from: ｋ  reason: contains not printable characters */
    public final String m3470() {
        return this.f2507;
    }

    /* renamed from: ﾇ  reason: contains not printable characters */
    public final b m3471() {
        return this.f2509;
    }
}
