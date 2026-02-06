package com.mbridge.msdk.foundation.controller;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.o0;

public class e implements SharedPreferences.OnSharedPreferenceChangeListener {
    private String a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f5532b = "";
    private String c = "";
    private String d = "";
    private int e = 0;
    private boolean f = false;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private a l;
    private final SharedPreferences m;

    public interface a {
        void a();
    }

    public e(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        this.m = defaultSharedPreferences;
        if (defaultSharedPreferences != null) {
            defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
        }
        a();
    }

    private void a() {
        SharedPreferences sharedPreferences = this.m;
        if (sharedPreferences != null) {
            d(sharedPreferences.getString("IABTCF_TCString", ""));
            a(this.m.getInt("IABTCF_gdprApplies", 0));
            c(this.m.getString("IABTCF_PurposeConsents", ""));
            e(this.m.getString("IABTCF_VendorConsents", ""));
            b(this.m.getString("IABTCF_AddtlConsent", ""));
        }
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        this.g = a(str, 1);
        this.h = a(str, 2);
        this.f5532b = str;
    }

    public void d(String str) {
        this.a = str;
    }

    public void e(String str) {
        this.i = a(str, 867);
        this.c = str;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onSharedPreferenceChanged(android.content.SharedPreferences r12, java.lang.String r13) {
        /*
            r11 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r13)     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x008e
            int r0 = r13.hashCode()     // Catch:{ all -> 0x0025 }
            r1 = 2
            java.lang.String r2 = "IABTCF_PurposeConsents"
            r3 = 1
            java.lang.String r4 = "IABTCF_gdprApplies"
            r5 = 0
            java.lang.String r6 = "IABTCF_TCString"
            r7 = 4
            java.lang.String r8 = "IABTCF_AddtlConsent"
            r9 = 3
            java.lang.String r10 = "IABTCF_VendorConsents"
            switch(r0) {
                case -2004976699: goto L_0x0040;
                case 83641339: goto L_0x0038;
                case 1218895378: goto L_0x0030;
                case 1342914771: goto L_0x0028;
                case 1450203731: goto L_0x001d;
                default: goto L_0x001c;
            }
        L_0x001c:
            goto L_0x0048
        L_0x001d:
            boolean r13 = r13.equals(r10)     // Catch:{ all -> 0x0025 }
            if (r13 == 0) goto L_0x0048
            r13 = r9
            goto L_0x0049
        L_0x0025:
            r12 = move-exception
            goto L_0x0085
        L_0x0028:
            boolean r13 = r13.equals(r8)     // Catch:{ all -> 0x0025 }
            if (r13 == 0) goto L_0x0048
            r13 = r7
            goto L_0x0049
        L_0x0030:
            boolean r13 = r13.equals(r6)     // Catch:{ all -> 0x0025 }
            if (r13 == 0) goto L_0x0048
            r13 = r5
            goto L_0x0049
        L_0x0038:
            boolean r13 = r13.equals(r4)     // Catch:{ all -> 0x0025 }
            if (r13 == 0) goto L_0x0048
            r13 = r3
            goto L_0x0049
        L_0x0040:
            boolean r13 = r13.equals(r2)     // Catch:{ all -> 0x0025 }
            if (r13 == 0) goto L_0x0048
            r13 = r1
            goto L_0x0049
        L_0x0048:
            r13 = -1
        L_0x0049:
            java.lang.String r0 = ""
            if (r13 == 0) goto L_0x0076
            if (r13 == r3) goto L_0x006e
            if (r13 == r1) goto L_0x0066
            if (r13 == r9) goto L_0x005e
            if (r13 == r7) goto L_0x0056
            goto L_0x007d
        L_0x0056:
            java.lang.String r12 = r12.getString(r8, r0)     // Catch:{ all -> 0x0025 }
            r11.b(r12)     // Catch:{ all -> 0x0025 }
            goto L_0x007d
        L_0x005e:
            java.lang.String r12 = r12.getString(r10, r0)     // Catch:{ all -> 0x0025 }
            r11.e(r12)     // Catch:{ all -> 0x0025 }
            goto L_0x007d
        L_0x0066:
            java.lang.String r12 = r12.getString(r2, r0)     // Catch:{ all -> 0x0025 }
            r11.c(r12)     // Catch:{ all -> 0x0025 }
            goto L_0x007d
        L_0x006e:
            int r12 = r12.getInt(r4, r5)     // Catch:{ all -> 0x0025 }
            r11.a((int) r12)     // Catch:{ all -> 0x0025 }
            goto L_0x007d
        L_0x0076:
            java.lang.String r12 = r12.getString(r6, r0)     // Catch:{ all -> 0x0025 }
            r11.d(r12)     // Catch:{ all -> 0x0025 }
        L_0x007d:
            com.mbridge.msdk.foundation.controller.e$a r12 = r11.l     // Catch:{ all -> 0x0025 }
            if (r12 == 0) goto L_0x008e
            r12.a()     // Catch:{ all -> 0x0025 }
            goto L_0x008e
        L_0x0085:
            java.lang.String r12 = r12.getMessage()
            java.lang.String r13 = "TCStringManager"
            com.mbridge.msdk.foundation.tools.o0.b(r13, r12)
        L_0x008e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.controller.e.onSharedPreferenceChanged(android.content.SharedPreferences, java.lang.String):void");
    }

    public void b(String str) {
        this.d = str;
        if (TextUtils.isEmpty(str)) {
            this.j = true;
        } else if (MBridgeConstans.GOOGLE_ATP_ID == -1) {
            this.k = false;
        } else {
            this.k = true;
            try {
                String[] split = str.split("~");
                if (split.length <= 1) {
                    return;
                }
                if (TextUtils.isEmpty(split[1])) {
                    this.j = false;
                } else {
                    this.j = str.contains(String.valueOf(MBridgeConstans.GOOGLE_ATP_ID));
                }
            } catch (Throwable th) {
                o0.b("TCStringManager", th.getMessage());
            }
        }
    }

    public boolean c() {
        boolean z = true;
        if (this.e == 0) {
            a(true);
            return this.f;
        }
        if (MBridgeConstans.VERIFY_ATP_CONSENT) {
            boolean z2 = this.k && this.j;
            if ((!this.i && !z2) || !this.g || !this.h) {
                z = false;
            }
            a(z);
        } else {
            if (!this.i || !this.g || !this.h) {
                z = false;
            }
            a(z);
        }
        return this.f;
    }

    public void a(a aVar) {
        if (aVar != null) {
            this.l = aVar;
        }
    }

    public void a(int i2) {
        this.e = i2;
    }

    public void a(boolean z) {
        this.f = z;
    }

    private boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.matches("[01]+");
        }
        return false;
    }

    private boolean a(String str, int i2) {
        if (!a(str) || i2 > str.length() || i2 < 1 || '1' != str.charAt(i2 - 1)) {
            return false;
        }
        return true;
    }
}
