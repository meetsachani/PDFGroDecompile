package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class q0 {
    private final Object a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f5645b;
    private final Object c;
    private final Object d;
    public volatile JSONObject e;
    private String f;
    private volatile ConcurrentHashMap<String, Boolean> g;
    private volatile ConcurrentHashMap<String, Integer> h;
    private volatile ConcurrentHashMap<String, String> i;
    private volatile g j;

    public static final class b {
        /* access modifiers changed from: private */
        public static final q0 a = new q0();
    }

    public static q0 a() {
        return b.a;
    }

    private static Integer b(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static String c(String str, ConcurrentHashMap<String, String> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private ConcurrentHashMap<String, String> d() {
        synchronized (this.f5645b) {
            try {
                if (this.i == null) {
                    this.i = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this.i;
    }

    private boolean e() {
        return this.j.D() == 1;
    }

    private q0() {
        this.a = new Object();
        this.f5645b = new Object();
        this.c = new Object();
        this.d = new Object();
    }

    private int a(String str, String str2, int i2) {
        if (a(true)) {
            return i2;
        }
        try {
            String optString = this.e.optString(str, "");
            if (TextUtils.isEmpty(optString)) {
                return i2;
            }
            String a2 = i0.a(optString);
            if (TextUtils.isEmpty(a2)) {
                return i2;
            }
            return new JSONObject(a2).optInt(str2, i2);
        } catch (Exception unused) {
            return i2;
        }
    }

    private ConcurrentHashMap<String, Integer> c() {
        synchronized (this.a) {
            try {
                if (this.h == null) {
                    this.h = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this.h;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r1 = java.lang.Integer.valueOf(r4);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x001f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int b(java.lang.String r3, int r4) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x002b }
            if (r0 == 0) goto L_0x0007
            return r4
        L_0x0007:
            java.util.concurrent.ConcurrentHashMap r0 = r2.c()     // Catch:{ Exception -> 0x002b }
            java.lang.Integer r1 = b((java.lang.String) r3, (java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer>) r0)     // Catch:{ Exception -> 0x002b }
            if (r1 == 0) goto L_0x0016
            int r3 = r1.intValue()     // Catch:{ Exception -> 0x002b }
            return r3
        L_0x0016:
            int r1 = r2.a((java.lang.String) r3, (int) r4)     // Catch:{ Exception -> 0x001f }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x001f }
            goto L_0x0023
        L_0x001f:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x002b }
        L_0x0023:
            r0.put(r3, r1)     // Catch:{ Exception -> 0x002b }
            int r3 = r1.intValue()     // Catch:{ Exception -> 0x002b }
            return r3
        L_0x002b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.q0.b(java.lang.String, int):int");
    }

    private int a(String str, int i2) {
        if (a(true)) {
            return i2;
        }
        try {
            return this.e.optInt(str, i2);
        } catch (Exception unused) {
            return i2;
        }
    }

    public String b(String str, String str2, boolean z) {
        String str3;
        String c2;
        try {
            if (TextUtils.isEmpty(str)) {
                return str2;
            }
            ConcurrentHashMap<String, String> d2 = d();
            if (z && (c2 = c(str, d2)) != null) {
                return c2;
            }
            try {
                str3 = a(str, str2, z);
            } catch (Exception unused) {
                str3 = str2;
            }
            d2.put(str, str3);
            return str3;
        } catch (Exception unused2) {
            return str2;
        }
    }

    private String a(String str, String str2, boolean z) {
        if (a(z)) {
            return str2;
        }
        try {
            return this.e.optString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public boolean a(String str, boolean z) {
        try {
            return b(str, z, true);
        } catch (Exception unused) {
            return z;
        }
    }

    private static Boolean a(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean a(String str, boolean z, boolean z2) {
        if (a(z2)) {
            return z;
        }
        try {
            return this.e.optInt(str, z ? 1 : 0) != 0;
        } catch (Exception unused) {
            return z;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r4 = java.lang.Integer.valueOf(r6);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0039 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int b(java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r3 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x004a }
            if (r0 != 0) goto L_0x0045
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x004a }
            if (r0 == 0) goto L_0x000d
            goto L_0x0045
        L_0x000d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004a }
            r0.<init>()     // Catch:{ Exception -> 0x004a }
            r0.append(r4)     // Catch:{ Exception -> 0x004a }
            java.lang.String r1 = "_"
            r0.append(r1)     // Catch:{ Exception -> 0x004a }
            r0.append(r5)     // Catch:{ Exception -> 0x004a }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x004a }
            java.util.concurrent.ConcurrentHashMap r1 = r3.c()     // Catch:{ Exception -> 0x004a }
            java.lang.Integer r2 = b((java.lang.String) r0, (java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer>) r1)     // Catch:{ Exception -> 0x004a }
            if (r2 == 0) goto L_0x0030
            int r4 = r2.intValue()     // Catch:{ Exception -> 0x004a }
            return r4
        L_0x0030:
            int r4 = r3.a((java.lang.String) r4, (java.lang.String) r5, (int) r6)     // Catch:{ Exception -> 0x0039 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ Exception -> 0x0039 }
            goto L_0x003d
        L_0x0039:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r6)     // Catch:{ Exception -> 0x004a }
        L_0x003d:
            r1.put(r0, r4)     // Catch:{ Exception -> 0x004a }
            int r4 = r4.intValue()     // Catch:{ Exception -> 0x004a }
            return r4
        L_0x0045:
            int r4 = r3.b((java.lang.String) r5, (int) r6)     // Catch:{ Exception -> 0x004a }
            return r4
        L_0x004a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.q0.b(java.lang.String, java.lang.String, int):int");
    }

    private boolean a(boolean z) {
        synchronized (this.d) {
            if (this.j == null || e() || !z) {
                try {
                    if (TextUtils.isEmpty(this.f)) {
                        String b2 = c.m().b();
                        this.f = b2;
                        if (TextUtils.isEmpty(b2)) {
                            this.f = com.mbridge.msdk.foundation.buffer.sharedperference.a.b().a("app_id");
                        }
                    }
                    this.j = h.b().b(this.f);
                } catch (Exception unused) {
                    this.j = null;
                }
            }
            if (this.j != null) {
                this.e = this.j.j0();
            }
        }
        return this.j == null || this.e == null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r5 = java.lang.Boolean.valueOf(r4);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0021 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b(java.lang.String r3, boolean r4, boolean r5) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch:{ Exception -> 0x002d }
            if (r0 == 0) goto L_0x0007
            return r4
        L_0x0007:
            java.util.concurrent.ConcurrentHashMap r0 = r2.b()     // Catch:{ Exception -> 0x002d }
            if (r5 == 0) goto L_0x0018
            java.lang.Boolean r1 = a((java.lang.String) r3, (java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean>) r0)     // Catch:{ Exception -> 0x002d }
            if (r1 == 0) goto L_0x0018
            boolean r3 = r1.booleanValue()     // Catch:{ Exception -> 0x002d }
            return r3
        L_0x0018:
            boolean r5 = r2.a((java.lang.String) r3, (boolean) r4, (boolean) r5)     // Catch:{ Exception -> 0x0021 }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ Exception -> 0x0021 }
            goto L_0x0025
        L_0x0021:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r4)     // Catch:{ Exception -> 0x002d }
        L_0x0025:
            r0.put(r3, r5)     // Catch:{ Exception -> 0x002d }
            boolean r3 = r5.booleanValue()     // Catch:{ Exception -> 0x002d }
            return r3
        L_0x002d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.q0.b(java.lang.String, boolean, boolean):boolean");
    }

    private ConcurrentHashMap<String, Boolean> b() {
        synchronized (this.c) {
            try {
                if (this.g == null) {
                    this.g = new ConcurrentHashMap<>();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this.g;
    }
}
