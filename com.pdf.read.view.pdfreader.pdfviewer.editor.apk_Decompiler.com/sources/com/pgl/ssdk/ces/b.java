package com.pgl.ssdk.ces;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.pgl.ssdk.a0;
import com.pgl.ssdk.b0;
import com.pgl.ssdk.c0;
import com.pgl.ssdk.d0;
import com.pgl.ssdk.e0;
import com.pgl.ssdk.f;
import com.pgl.ssdk.f0;
import com.pgl.ssdk.f1;
import com.pgl.ssdk.g0;
import com.pgl.ssdk.h0;
import com.pgl.ssdk.j0;
import com.pgl.ssdk.k0;
import com.pgl.ssdk.l0;
import com.pgl.ssdk.n0;
import com.pgl.ssdk.o0;
import com.pgl.ssdk.r0;
import com.pgl.ssdk.u;
import com.pgl.ssdk.v;
import com.pgl.ssdk.w;
import com.pgl.ssdk.w0;
import com.pgl.ssdk.x;
import com.pgl.ssdk.x0;
import com.pgl.ssdk.y;
import com.pgl.ssdk.y0;
import com.pgl.ssdk.z;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

public class b {
    private static volatile b a = null;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f6821b = false;
    private static Map<String, Object> c = null;
    private static int d = 1;
    private static w0.a e;
    public boolean f = false;
    public Context g;
    private String h;
    private int i;
    private String j;
    private String k = null;
    private String l = null;
    private boolean m = false;
    private String n;
    private boolean o = false;
    public int p = 2;
    public boolean q = true;

    public static class a implements Runnable {
        public void run() {
            z.b(z.b());
        }
    }

    /* renamed from: com.pgl.ssdk.ces.b$b  reason: collision with other inner class name */
    public class C0287b implements Runnable {
        public C0287b() {
        }

        public void run() {
            try {
                f.c();
            } catch (Throwable unused) {
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            l0.a(b.this.g).a();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            b0.b(b.this.g);
        }
    }

    private b(Context context, String str) {
        this.g = context;
        this.h = str;
    }

    public static b a(Context context, String str, int i2, int i3, String str2) {
        if (a == null) {
            synchronized (b.class) {
                try {
                    if (a == null) {
                        if (context == null) {
                            context = b0.a().getApplicationContext();
                        }
                        if (context == null) {
                            d = 4;
                            return null;
                        }
                        a(i2);
                        w0.a b2 = w0.b(context, "nms");
                        if (b2 != null) {
                            d = b2.a;
                            e = b2;
                            return null;
                        }
                        b bVar = new b(context, str);
                        a = bVar;
                        bVar.i = i3;
                        a.j = str2;
                        a.b(context);
                        a.d(a(context));
                        z.c(context);
                        d = 0;
                        r0.b(new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    private void b(Context context) {
        if (context != null && !f6821b) {
            try {
                a.meta(101, (Context) null, "1");
                a.meta(102, (Context) null, this.h);
                a.meta(114, (Context) null, Integer.valueOf(this.i));
                StringBuilder sb = new StringBuilder();
                sb.append(b0.h(context));
                a.meta(105, (Context) null, sb.toString());
                a.meta(152, (Context) null, b0.i(context));
                a.meta(153, (Context) null, b0.d(context));
                a.meta(106, (Context) null, b0.f(context));
                a.meta(107, (Context) null, b0.e(context));
                a.meta(108, (Context) null, b0.c(context));
                a.meta(109, (Context) null, b0.d());
                a.meta(110, (Context) null, b0.c());
                a.meta(115, (Context) null, this.j);
                f6821b = true;
            } catch (Throwable unused) {
            }
        }
    }

    public static String c() {
        if (h() != null) {
            return h().h;
        }
        return null;
    }

    public static String d() {
        if (h() != null) {
            return h().k;
        }
        return null;
    }

    public static String f() {
        b h2 = h();
        if (h2 == null || !h2.m || TextUtils.isEmpty(h2.l)) {
            return null;
        }
        return h2.l;
    }

    public static int g() {
        return d;
    }

    public static b h() {
        return a;
    }

    public static w0.a i() {
        return e;
    }

    public long e() {
        return z.a(this.g);
    }

    public String j() {
        return z.c();
    }

    public String k() {
        return f1.a();
    }

    public void l() {
        this.o = true;
        f1.a(this.g, this.h);
        a("Start", (Map<String, Object>) null);
    }

    private void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.n = str;
            a.meta(104, (Context) null, str);
        }
    }

    public synchronized void c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.l)) {
            a.meta(111, (Context) null, str);
            this.l = str;
            f1.b();
        }
    }

    public synchronized void b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.k)) {
            this.k = str;
            a.meta(103, (Context) null, str);
            f1.b();
        }
    }

    public void b() {
        r0.b(new d());
    }

    private static String a(Context context) {
        String a2 = x0.a(context, "iid");
        if (!TextUtils.isEmpty(a2)) {
            return a2;
        }
        String uuid = UUID.randomUUID().toString();
        x0.b(context, "iid", uuid);
        return uuid;
    }

    public static void a(int i2) {
        n0.a(i2);
    }

    public void a(String str, String str2, String str3, String str4) {
        b(str2);
        c(str4);
        try {
            l();
        } catch (Throwable unused) {
        }
    }

    public Map<String, String> a(String str, byte[] bArr) {
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        String str2 = (String) a.meta(224, this.g, new Object[]{str, bArr});
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("X-Armors", str2);
        }
        return hashMap;
    }

    public void a(String str, Map<String, Object> map) {
        try {
            long j2 = "Start".equals(str) ? 10000 : 0;
            Handler b2 = r0.b();
            if (b2 != null) {
                b2.postDelayed(new o0(this.g, Sdk$SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE, new Object[]{str, map}), j2);
                if (this.q && "Start".equals(str)) {
                    b2.postDelayed(new C0287b(), j2 * 2);
                }
            }
            a();
            z.a();
        } catch (Throwable unused) {
        }
    }

    public Object a(int i2, Object obj) {
        Object obj2;
        if (i2 == 123) {
            obj2 = f0.a(this.g);
        } else if (i2 == 121) {
            obj2 = d0.a();
        } else if (i2 == 122) {
            obj2 = d0.b();
        } else if (i2 == 126) {
            obj2 = d0.b(this.g);
        } else if (i2 == 128) {
            obj2 = d0.c(this.g);
        } else if (i2 == 120) {
            obj2 = c0.c();
        } else if (i2 == 124) {
            obj2 = g0.c(this.g);
        } else if (i2 == 130) {
            obj2 = g0.a(this.g);
        } else if (i2 == 145) {
            obj2 = h0.c(this.g);
        } else if (i2 == 125) {
            obj2 = g0.b(this.g);
        } else if (i2 == 129) {
            obj2 = e0.f(this.g);
        } else if (i2 == 141) {
            obj2 = e0.e(this.g);
        } else if (i2 == 134) {
            obj2 = k0.a(this.g).b();
        } else if (i2 == 140) {
            obj2 = l0.a(this.g).e();
        } else if (i2 == 144) {
            obj2 = l0.a(this.g).d();
        } else if (i2 == 133) {
            obj2 = a(obj);
        } else if (i2 == 135) {
            return v.f();
        } else {
            if (i2 == 201) {
                obj2 = d0.a(this.g);
            } else if (i2 == 202) {
                obj2 = d0.c();
            } else if (i2 == 236) {
                return y0.a((String) obj);
            } else {
                if (i2 == 142) {
                    obj2 = b0.g(this.g);
                } else if (i2 == 143) {
                    obj2 = h0.a(this.g);
                } else if (i2 == 146) {
                    try {
                        return v.b();
                    } catch (Throwable unused) {
                        return null;
                    }
                } else if (i2 == 147) {
                    obj2 = Boolean.valueOf(b0.j(this.g));
                } else if (i2 == 148) {
                    obj2 = u.b(this.g);
                } else if (i2 == 149) {
                    obj2 = w.a(this.g);
                } else if (i2 == 150) {
                    obj2 = Integer.valueOf(x.a());
                } else if (i2 == 151) {
                    obj2 = w.c();
                } else if (i2 == 161) {
                    obj2 = Boolean.valueOf(v.g());
                } else if (i2 == 163) {
                    obj2 = j0.a();
                } else if (i2 == 169) {
                    obj2 = Boolean.valueOf(a0.a(this.g));
                } else if (i2 == 170) {
                    obj2 = Integer.valueOf(y.b((String) obj));
                } else if (i2 == 203) {
                    obj2 = b0.b();
                } else if (i2 == 205) {
                    obj2 = Integer.valueOf(b0.k(this.g));
                } else if (i2 == 204) {
                    obj2 = Integer.valueOf(e0.a(this.g));
                } else if (i2 != 206) {
                    return null;
                } else {
                    obj2 = h0.b(this.g);
                }
            }
        }
        return obj2;
    }

    public void a(MotionEvent motionEvent) {
        y.a(motionEvent, this.g);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(java.util.Map<java.lang.String, java.lang.Object> r10) {
        /*
            r9 = this;
            monitor-enter(r9)
            if (r10 == 0) goto L_0x0126
            boolean r0 = r10.isEmpty()     // Catch:{ all -> 0x0085 }
            if (r0 != 0) goto L_0x0126
            java.util.Set r0 = r10.keySet()     // Catch:{ all -> 0x0126 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0126 }
        L_0x0011:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x0112
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x0126 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x0126 }
            java.lang.Object r2 = r10.get(r1)     // Catch:{ all -> 0x0126 }
            if (r2 == 0) goto L_0x0011
            int r3 = r1.hashCode()     // Catch:{ all -> 0x0126 }
            r4 = 2
            r5 = 5
            r6 = 3
            r7 = 4
            r8 = 1
            switch(r3) {
                case -2021683300: goto L_0x0062;
                case -1195280656: goto L_0x0058;
                case 156851746: goto L_0x004e;
                case 398905722: goto L_0x0044;
                case 485444716: goto L_0x003a;
                case 500804551: goto L_0x0030;
                default: goto L_0x002f;
            }     // Catch:{ all -> 0x0126 }
        L_0x002f:
            goto L_0x006c
        L_0x0030:
            java.lang.String r3 = "key_ipv6"
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x006c
            r1 = r8
            goto L_0x006d
        L_0x003a:
            java.lang.String r3 = "target-idc"
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x006c
            r1 = r7
            goto L_0x006d
        L_0x0044:
            java.lang.String r3 = "check_clz"
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x006c
            r1 = 0
            goto L_0x006d
        L_0x004e:
            java.lang.String r3 = "fields_allowed"
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x006c
            r1 = r6
            goto L_0x006d
        L_0x0058:
            java.lang.String r3 = "sec_config"
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x006c
            r1 = r5
            goto L_0x006d
        L_0x0062:
            java.lang.String r3 = "key_transfer_host"
            boolean r1 = r1.equals(r3)     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x006c
            r1 = r4
            goto L_0x006d
        L_0x006c:
            r1 = -1
        L_0x006d:
            r3 = 0
            if (r1 == 0) goto L_0x00fb
            if (r1 == r8) goto L_0x00ea
            if (r1 == r4) goto L_0x00df
            if (r1 == r6) goto L_0x0093
            if (r1 == r7) goto L_0x0088
            if (r1 == r5) goto L_0x007b
            goto L_0x0011
        L_0x007b:
            boolean r1 = r2 instanceof java.lang.String     // Catch:{ all -> 0x0085 }
            if (r1 == 0) goto L_0x0011
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0126 }
            r9.a((java.lang.String) r2)     // Catch:{ all -> 0x0126 }
            goto L_0x0011
        L_0x0085:
            r10 = move-exception
            goto L_0x0124
        L_0x0088:
            boolean r1 = r2 instanceof java.lang.String     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x0011
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0126 }
            com.pgl.ssdk.n0.b((java.lang.String) r2)     // Catch:{ all -> 0x0126 }
            goto L_0x0011
        L_0x0093:
            boolean r1 = r2 instanceof java.util.Set     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x0011
            java.util.Set r2 = (java.util.Set) r2     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "boot"
            boolean r1 = r2.contains(r1)     // Catch:{ all -> 0x0011 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0011 }
            r4 = 165(0xa5, float:2.31E-43)
            com.pgl.ssdk.ces.a.meta(r4, r3, r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "mnc"
            boolean r1 = r2.contains(r1)     // Catch:{ all -> 0x0011 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0011 }
            r4 = 166(0xa6, float:2.33E-43)
            com.pgl.ssdk.ces.a.meta(r4, r3, r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "mcc"
            boolean r1 = r2.contains(r1)     // Catch:{ all -> 0x0011 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0011 }
            r4 = 167(0xa7, float:2.34E-43)
            com.pgl.ssdk.ces.a.meta(r4, r3, r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "gaid"
            boolean r1 = r2.contains(r1)     // Catch:{ all -> 0x0011 }
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)     // Catch:{ all -> 0x0011 }
            r4 = 168(0xa8, float:2.35E-43)
            com.pgl.ssdk.ces.a.meta(r4, r3, r1)     // Catch:{ all -> 0x0011 }
            java.lang.String r1 = "gaid"
            boolean r1 = r2.contains(r1)     // Catch:{ all -> 0x0011 }
            r9.m = r1     // Catch:{ all -> 0x0011 }
            goto L_0x0011
        L_0x00df:
            boolean r1 = r2 instanceof java.lang.String     // Catch:{ all -> 0x0085 }
            if (r1 == 0) goto L_0x0011
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0126 }
            com.pgl.ssdk.n0.a((java.lang.String) r2)     // Catch:{ all -> 0x0126 }
            goto L_0x0011
        L_0x00ea:
            boolean r1 = r2 instanceof java.lang.String     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x0011
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0126 }
            boolean r1 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0126 }
            if (r1 != 0) goto L_0x0011
            com.pgl.ssdk.m0.a((java.lang.String) r2)     // Catch:{ all -> 0x0126 }
            goto L_0x0011
        L_0x00fb:
            boolean r1 = r2 instanceof java.lang.String     // Catch:{ all -> 0x0126 }
            if (r1 == 0) goto L_0x0011
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x0126 }
            java.lang.String r1 = com.pgl.ssdk.i0.a(r2)     // Catch:{ all -> 0x0126 }
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x0126 }
            if (r2 != 0) goto L_0x0011
            r2 = 159(0x9f, float:2.23E-43)
            com.pgl.ssdk.ces.a.meta(r2, r3, r1)     // Catch:{ all -> 0x0126 }
            goto L_0x0011
        L_0x0112:
            java.util.Map<java.lang.String, java.lang.Object> r0 = c     // Catch:{ all -> 0x0126 }
            if (r0 != 0) goto L_0x011d
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ all -> 0x0126 }
            r0.<init>()     // Catch:{ all -> 0x0126 }
            c = r0     // Catch:{ all -> 0x0126 }
        L_0x011d:
            java.util.Map<java.lang.String, java.lang.Object> r0 = c     // Catch:{ all -> 0x0126 }
            r0.putAll(r10)     // Catch:{ all -> 0x0126 }
            monitor-exit(r9)
            return
        L_0x0124:
            monitor-exit(r9)
            throw r10
        L_0x0126:
            monitor-exit(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.util.Map):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00a0 A[Catch:{ JSONException -> 0x00ae }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.lang.String r9) {
        /*
            r8 = this;
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00ae }
            r0.<init>(r9)     // Catch:{ JSONException -> 0x00ae }
            java.util.Iterator r9 = r0.keys()     // Catch:{ JSONException -> 0x00ae }
        L_0x0009:
            boolean r1 = r9.hasNext()     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x00ae
            java.lang.Object r1 = r9.next()     // Catch:{ JSONException -> 0x00ae }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ JSONException -> 0x00ae }
            java.lang.Object r2 = r0.get(r1)     // Catch:{ JSONException -> 0x00ae }
            int r3 = r1.hashCode()     // Catch:{ JSONException -> 0x00ae }
            r4 = -93508180(0xfffffffffa6d2dac, float:-3.0787517E35)
            r5 = 3
            r6 = 1
            r7 = 2
            if (r3 == r4) goto L_0x0052
            r4 = 449342513(0x1ac86c31, float:8.2892854E-23)
            if (r3 == r4) goto L_0x0048
            r4 = 944591168(0x384d5140, float:4.895148E-5)
            if (r3 == r4) goto L_0x003e
            r4 = 1286849298(0x4cb3c312, float:9.4247056E7)
            if (r3 != r4) goto L_0x005c
            java.lang.String r3 = "app_switch"
            boolean r1 = r1.equals(r3)     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x005c
            r1 = r7
            goto L_0x005d
        L_0x003e:
            java.lang.String r3 = "report_ratio"
            boolean r1 = r1.equals(r3)     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x005c
            r1 = r6
            goto L_0x005d
        L_0x0048:
            java.lang.String r3 = "craw_ratio"
            boolean r1 = r1.equals(r3)     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x005c
            r1 = r5
            goto L_0x005d
        L_0x0052:
            java.lang.String r3 = "autoctl_detect_enable"
            boolean r1 = r1.equals(r3)     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x005c
            r1 = 0
            goto L_0x005d
        L_0x005c:
            r1 = -1
        L_0x005d:
            if (r1 == 0) goto L_0x00a0
            if (r1 == r6) goto L_0x0089
            if (r1 == r7) goto L_0x007c
            if (r1 == r5) goto L_0x0066
            goto L_0x0009
        L_0x0066:
            boolean r1 = r2 instanceof java.lang.Integer
            if (r1 == 0) goto L_0x0009
            r1 = r2
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JSONException -> 0x00ae }
            int r1 = r1.intValue()     // Catch:{ JSONException -> 0x00ae }
            if (r1 <= 0) goto L_0x0009
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ JSONException -> 0x00ae }
            int r1 = r2.intValue()     // Catch:{ JSONException -> 0x00ae }
            com.pgl.ssdk.f.f6829b = r1     // Catch:{ JSONException -> 0x00ae }
            goto L_0x0009
        L_0x007c:
            boolean r1 = r2 instanceof java.lang.Boolean     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x0009
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ JSONException -> 0x00ae }
            boolean r1 = r2.booleanValue()     // Catch:{ JSONException -> 0x00ae }
            r8.q = r1     // Catch:{ JSONException -> 0x00ae }
            goto L_0x0009
        L_0x0089:
            boolean r1 = r2 instanceof java.lang.Integer     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x0009
            r1 = r2
            java.lang.Integer r1 = (java.lang.Integer) r1     // Catch:{ JSONException -> 0x00ae }
            int r1 = r1.intValue()     // Catch:{ JSONException -> 0x00ae }
            if (r1 <= 0) goto L_0x0009
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ JSONException -> 0x00ae }
            int r1 = r2.intValue()     // Catch:{ JSONException -> 0x00ae }
            r8.p = r1     // Catch:{ JSONException -> 0x00ae }
            goto L_0x0009
        L_0x00a0:
            boolean r1 = r2 instanceof java.lang.Boolean     // Catch:{ JSONException -> 0x00ae }
            if (r1 == 0) goto L_0x0009
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch:{ JSONException -> 0x00ae }
            boolean r1 = r2.booleanValue()     // Catch:{ JSONException -> 0x00ae }
            com.pgl.ssdk.k0.f6832b = r1     // Catch:{ JSONException -> 0x00ae }
            goto L_0x0009
        L_0x00ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.ces.b.a(java.lang.String):void");
    }

    private String a(Object obj) {
        Map<String, Object> map;
        if (!(obj instanceof String) || !"Start".equals((String) obj) || (map = c) == null || map.isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        try {
            return new JSONObject(c).toString();
        } catch (Exception unused) {
            return JsonUtils.EMPTY_JSON;
        }
    }

    public void a() {
        r0.b(new c());
    }
}
