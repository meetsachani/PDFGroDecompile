package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;
import org.json.JSONObject;

public class m0 {
    private static final List e = Arrays.asList(new String[]{"5.0/i", "4.0/ad", "1.0/mediate"});
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3359b;
    private final q3 c;
    /* access modifiers changed from: private */
    public d d;

    public static class b {
        private long a;

        /* renamed from: b  reason: collision with root package name */
        private long f3360b;

        public long a() {
            return this.a;
        }

        public long b() {
            return this.f3360b;
        }

        /* access modifiers changed from: private */
        public void a(long j) {
            this.a = j;
        }

        /* access modifiers changed from: private */
        public void b(long j) {
            this.f3360b = j;
        }
    }

    public class c implements C1505Wja3o2vx62 {
        private final String a;

        /* renamed from: b  reason: collision with root package name */
        private final com.applovin.impl.sdk.network.a f3361b;
        private final String c;
        private final Object d;
        private final boolean e;
        private final b f;
        private final e g;

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x001f, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:58:0x019a, code lost:
            r2 = r17.b();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
            r3 = r17.f();
            r4 = new java.lang.String(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:61:0x01a7, code lost:
            if (r3 != null) goto L_0x01a9;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:63:0x01ab, code lost:
            if (r1.e != false) goto L_0x01ad;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:64:0x01ad, code lost:
            r4 = com.applovin.impl.i4.b(r3, com.applovin.impl.m0.a(r1.h).i0(), com.applovin.impl.m0.a(r1.h));
         */
        /* JADX WARNING: Code restructure failed: missing block: B:65:0x01c1, code lost:
            r12 = com.applovin.impl.m0.a(r1.h, r4, r1.d);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:68:0x01e1, code lost:
            r0 = e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:69:0x01e2, code lost:
            r6 = 0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:72:0x01ea, code lost:
            com.applovin.impl.m0.a(r1.h, r1.c, r1.a, r6, r10, r0);
            r1.g.a(r1.a, -901, r0.getMessage(), (java.lang.Object) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:73:0x0201, code lost:
            com.applovin.impl.m0.a(r1.h, r1.c, r1.a, r6, r10);
            r1.g.a(r1.a, r1.d, -901);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Removed duplicated region for block: B:12:0x001f A[Catch:{ MalformedURLException -> 0x0022, all -> 0x001f, all -> 0x01c9 }, ExcHandler: all (r0v5 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ MalformedURLException -> 0x0022, all -> 0x001f, all -> 0x01c9 }]), Splitter:B:1:0x0009] */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x01ea  */
        /* JADX WARNING: Removed duplicated region for block: B:73:0x0201  */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void accept(com.applovin.impl.q3.d r17) {
            /*
                r16 = this;
                r1 = r16
                java.lang.String r2 = "Unable to parse response from "
                long r10 = r17.e()
                r12 = 0
                int r13 = r17.c()     // Catch:{ MalformedURLException -> 0x01e1, all -> 0x001f }
                if (r13 <= 0) goto L_0x0185
                r0 = 200(0xc8, float:2.8E-43)
                if (r13 < r0) goto L_0x017c
                r0 = 400(0x190, float:5.6E-43)
                if (r13 >= r0) goto L_0x017c
                com.applovin.impl.m0$b r0 = r1.f     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r0 == 0) goto L_0x0026
                r0.a(r10)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                goto L_0x0026
            L_0x001f:
                r0 = move-exception
                goto L_0x019a
            L_0x0022:
                r0 = move-exception
                r6 = r13
                goto L_0x01e4
            L_0x0026:
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = r1.c     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r5 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r6 = r13
                r7 = r10
                r3.a(r4, r5, r6, r7)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                byte[] r0 = r17.d()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                android.content.Context r3 = com.applovin.impl.sdk.k.o()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                boolean r3 = com.applovin.impl.a7.f((android.content.Context) r3)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = "UTF-8"
                if (r3 == 0) goto L_0x0081
                boolean r3 = r1.e     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r3 == 0) goto L_0x004d
                com.applovin.impl.i4$a r3 = com.applovin.impl.i4.b((byte[]) r0)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.i4$a r5 = com.applovin.impl.i4.a.V2     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r3 == r5) goto L_0x0081
            L_0x004d:
                java.lang.String r3 = ""
                if (r0 == 0) goto L_0x005f
                java.lang.String r5 = new java.lang.String     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                byte[] r6 = r17.d()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.nio.charset.Charset r7 = java.nio.charset.Charset.forName(r4)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r5.<init>(r6, r7)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                goto L_0x0060
            L_0x005f:
                r5 = r3
            L_0x0060:
                com.applovin.impl.sdk.network.a r6 = r1.f3361b     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                org.json.JSONObject r6 = r6.b()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r6 == 0) goto L_0x0072
                com.applovin.impl.sdk.network.a r3 = r1.f3361b     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                org.json.JSONObject r3 = r3.b()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r3 = r3.toString()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
            L_0x0072:
                com.applovin.impl.m0 r6 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.k r6 = r6.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.j r6 = r6.u()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r7 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r6.a(r5, r7, r3)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
            L_0x0081:
                if (r0 == 0) goto L_0x0171
                java.lang.String r9 = new java.lang.String     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                byte[] r3 = r17.d()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.nio.charset.Charset r4 = java.nio.charset.Charset.forName(r4)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r9.<init>(r3, r4)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0$b r3 = r1.f     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r3 == 0) goto L_0x00b5
                int r4 = r0.length     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                long r4 = (long) r4     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.b(r4)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.network.a r3 = r1.f3361b     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                boolean r3 = r3.r()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r3 == 0) goto L_0x00b5
                com.applovin.impl.m0 r14 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0$d r15 = new com.applovin.impl.m0$d     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.network.a r3 = r1.f3361b     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = r3.f()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                int r3 = r0.length     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                long r5 = (long) r3     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3 = r15
                r7 = r10
                r3.<init>(r4, r5, r7)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0.d unused = r14.d = r15     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
            L_0x00b5:
                boolean r3 = r1.e     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r3 == 0) goto L_0x00f5
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.k r3 = r3.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r3 = r3.i0()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0 r4 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.k r4 = r4.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r0 = com.applovin.impl.i4.b(r0, r3, r4)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                if (r0 != 0) goto L_0x00f4
                java.util.HashMap r3 = new java.util.HashMap     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r4 = 2
                r3.<init>(r4)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = "request"
                java.lang.String r5 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r5 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r5)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.put(r4, r5)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = "response"
                r3.put(r4, r9)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0 r4 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.k r4 = r4.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.EventServiceImpl r4 = r4.G()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r5 = "rdf"
                r4.trackEvent(r5, r3)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
            L_0x00f4:
                r9 = r0
            L_0x00f5:
                com.applovin.impl.m0 r0 = com.applovin.impl.m0.this     // Catch:{ all -> 0x0106 }
                java.lang.Object r3 = r1.d     // Catch:{ all -> 0x0106 }
                java.lang.Object r0 = r0.a((java.lang.String) r9, (java.lang.Object) r3)     // Catch:{ all -> 0x0106 }
                com.applovin.impl.m0$e r3 = r1.g     // Catch:{ all -> 0x0106 }
                java.lang.String r4 = r1.a     // Catch:{ all -> 0x0106 }
                r3.a(r4, r0, r13)     // Catch:{ all -> 0x0106 }
                goto L_0x0214
            L_0x0106:
                r0 = move-exception
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.<init>(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.append(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = " because of "
                r3.append(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.Class r2 = r0.getClass()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r2.getName()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.append(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = " : "
                r3.append(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r0.getMessage()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.append(r2)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r3.toString()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.o unused = r3.f3359b     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                boolean r3 = com.applovin.impl.sdk.o.a()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = "ConnectionManager"
                if (r3 == 0) goto L_0x014b
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.o r3 = r3.f3359b     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r3.a(r4, r2, r0)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
            L_0x014b:
                java.lang.String r3 = "url"
                java.lang.String r5 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r5 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r5)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.util.HashMap r3 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r3, r5)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0 r5 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.sdk.k r5 = r5.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m1 r5 = r5.E()     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r6 = "failedToParseResponse"
                r5.a((java.lang.String) r4, (java.lang.String) r6, (java.lang.Throwable) r0, (java.util.Map) r3)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0$e r0 = r1.g     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r3 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r4 = -800(0xfffffffffffffce0, float:NaN)
                r0.a(r3, r4, r2, r12)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                goto L_0x0214
            L_0x0171:
                com.applovin.impl.m0$e r0 = r1.g     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.Object r3 = r1.d     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r0.a(r2, r3, r13)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                goto L_0x0214
            L_0x017c:
                com.applovin.impl.m0$e r0 = r1.g     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r0.a(r2, r13, r12, r12)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                goto L_0x0214
            L_0x0185:
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r4 = r1.c     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r5 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r9 = 0
                r6 = r13
                r7 = r10
                r3.a((java.lang.String) r4, (java.lang.String) r5, (int) r6, (long) r7, (java.lang.Throwable) r9)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                com.applovin.impl.m0$e r0 = r1.g     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                java.lang.String r2 = r1.a     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                r0.a(r2, r13, r12, r12)     // Catch:{ MalformedURLException -> 0x0022, all -> 0x001f }
                goto L_0x0214
            L_0x019a:
                int r2 = r17.b()
                byte[] r3 = r17.f()     // Catch:{ all -> 0x01c9 }
                java.lang.String r4 = new java.lang.String     // Catch:{ all -> 0x01c9 }
                r4.<init>(r3)     // Catch:{ all -> 0x01c9 }
                if (r3 == 0) goto L_0x01c9
                boolean r5 = r1.e     // Catch:{ all -> 0x01c9 }
                if (r5 == 0) goto L_0x01c1
                com.applovin.impl.m0 r4 = com.applovin.impl.m0.this     // Catch:{ all -> 0x01c9 }
                com.applovin.impl.sdk.k r4 = r4.a     // Catch:{ all -> 0x01c9 }
                java.lang.String r4 = r4.i0()     // Catch:{ all -> 0x01c9 }
                com.applovin.impl.m0 r5 = com.applovin.impl.m0.this     // Catch:{ all -> 0x01c9 }
                com.applovin.impl.sdk.k r5 = r5.a     // Catch:{ all -> 0x01c9 }
                java.lang.String r4 = com.applovin.impl.i4.b(r3, r4, r5)     // Catch:{ all -> 0x01c9 }
            L_0x01c1:
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this     // Catch:{ all -> 0x01c9 }
                java.lang.Object r5 = r1.d     // Catch:{ all -> 0x01c9 }
                java.lang.Object r12 = r3.a((java.lang.String) r4, (java.lang.Object) r5)     // Catch:{ all -> 0x01c9 }
            L_0x01c9:
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this
                java.lang.String r4 = r1.c
                java.lang.String r5 = r1.a
                r6 = r2
                r7 = r10
                r9 = r0
                r3.a((java.lang.String) r4, (java.lang.String) r5, (int) r6, (long) r7, (java.lang.Throwable) r9)
                com.applovin.impl.m0$e r3 = r1.g
                java.lang.String r4 = r1.a
                java.lang.String r0 = r0.getMessage()
                r3.a(r4, r2, r0, r12)
                goto L_0x0214
            L_0x01e1:
                r0 = move-exception
                r2 = 0
                r6 = r2
            L_0x01e4:
                java.lang.Object r2 = r1.d
                r13 = -901(0xfffffffffffffc7b, float:NaN)
                if (r2 == 0) goto L_0x0201
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this
                java.lang.String r4 = r1.c
                java.lang.String r5 = r1.a
                r7 = r10
                r9 = r0
                r3.a((java.lang.String) r4, (java.lang.String) r5, (int) r6, (long) r7, (java.lang.Throwable) r9)
                com.applovin.impl.m0$e r2 = r1.g
                java.lang.String r3 = r1.a
                java.lang.String r0 = r0.getMessage()
                r2.a(r3, r13, r0, r12)
                goto L_0x0214
            L_0x0201:
                com.applovin.impl.m0 r3 = com.applovin.impl.m0.this
                java.lang.String r4 = r1.c
                java.lang.String r5 = r1.a
                r7 = r10
                r3.a(r4, r5, r6, r7)
                com.applovin.impl.m0$e r0 = r1.g
                java.lang.String r2 = r1.a
                java.lang.Object r3 = r1.d
                r0.a(r2, r3, r13)
            L_0x0214:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.m0.c.accept(com.applovin.impl.q3$d):void");
        }

        private c(String str, com.applovin.impl.sdk.network.a aVar, String str2, Object obj, boolean z, b bVar, e eVar) {
            this.a = str;
            this.f3361b = aVar;
            this.c = str2;
            this.d = obj;
            this.e = z;
            this.f = bVar;
            this.g = eVar;
        }
    }

    public static class d {
        private final long a = System.currentTimeMillis();

        /* renamed from: b  reason: collision with root package name */
        private final String f3362b;
        private final long c;
        private final long d;

        public d(String str, long j, long j2) {
            this.f3362b = str;
            this.c = j;
            this.d = j2;
        }

        public boolean a(Object obj) {
            return obj instanceof d;
        }

        public long b() {
            return this.c;
        }

        public long c() {
            return this.a;
        }

        public String d() {
            return this.f3362b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            if (!dVar.a(this) || c() != dVar.c() || b() != dVar.b() || a() != dVar.a()) {
                return false;
            }
            String d2 = d();
            String d3 = dVar.d();
            return d2 != null ? d2.equals(d3) : d3 == null;
        }

        public int hashCode() {
            long c2 = c();
            long b2 = b();
            long a2 = a();
            String d2 = d();
            return ((((((((int) (c2 ^ (c2 >>> 32))) + 59) * 59) + ((int) (b2 ^ (b2 >>> 32)))) * 59) + ((int) ((a2 >>> 32) ^ a2))) * 59) + (d2 == null ? 43 : d2.hashCode());
        }

        public String toString() {
            return "ConnectionManager.RequestMeasurement(timestampMillis=" + c() + ", urlHostAndPathString=" + d() + ", responseSizeBytes=" + b() + ", connectionTimeMillis=" + a() + ")";
        }

        public long a() {
            return this.d;
        }
    }

    public interface e {
        void a(String str, int i, String str2, Object obj);

        void a(String str, Object obj, int i);
    }

    public m0(k kVar) {
        this.a = kVar;
        this.f3359b = kVar.O();
        q3 q3Var = new q3(kVar);
        this.c = q3Var;
        q3Var.a();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x01a9, code lost:
        if (r5 != com.applovin.impl.i4.a.d) goto L_0x01ab;
     */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0214 A[Catch:{ all -> 0x01c9, all -> 0x0141 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.applovin.impl.sdk.network.a r24, com.applovin.impl.m0.b r25, com.applovin.impl.m0.e r26) {
        /*
            r23 = this;
            r11 = r23
            r12 = r26
            java.lang.String r1 = "Failed to gzip POST body for request "
            java.lang.String r0 = "Sending "
            if (r24 == 0) goto L_0x0299
            java.lang.String r2 = r24.f()
            java.lang.String r13 = r24.h()
            if (r2 == 0) goto L_0x0291
            if (r13 == 0) goto L_0x0289
            if (r12 == 0) goto L_0x0281
            java.lang.String r3 = r2.toLowerCase()
            java.lang.String r4 = "http"
            boolean r3 = r3.startsWith(r4)
            r14 = 0
            java.lang.String r4 = "ConnectionManager"
            if (r3 != 0) goto L_0x0043
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Requested postback submission to non HTTP endpoint "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = "; skipping..."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.applovin.impl.sdk.o.h(r4, r0)
            r1 = -900(0xfffffffffffffc7c, float:NaN)
            r12.a(r2, r1, r0, r14)
            return
        L_0x0043:
            java.lang.String r2 = com.applovin.impl.sdk.utils.StringUtils.toHttpsString(r2)
            java.util.HashMap r3 = new java.util.HashMap
            r5 = 2
            r3.<init>(r5)
            boolean r7 = r24.m()
            com.applovin.impl.sdk.k r5 = r11.a
            com.applovin.impl.l4 r6 = com.applovin.impl.l4.P4
            java.lang.Object r5 = r5.a((com.applovin.impl.l4) r6)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L_0x0074
            com.applovin.impl.sdk.k r5 = r11.a
            com.applovin.impl.l4 r6 = com.applovin.impl.l4.M4
            java.lang.Object r5 = r5.a((com.applovin.impl.l4) r6)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            com.applovin.impl.i4$a r5 = com.applovin.impl.i4.a.a(r5)
            goto L_0x0078
        L_0x0074:
            com.applovin.impl.i4$a r5 = r24.e()
        L_0x0078:
            com.applovin.impl.sdk.k r6 = r11.a
            long r8 = com.applovin.impl.a7.a((com.applovin.impl.sdk.k) r6)
            java.util.Map r6 = r24.i()
            if (r6 == 0) goto L_0x008e
            java.util.Map r6 = r24.i()
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L_0x0094
        L_0x008e:
            int r6 = r24.c()
            if (r6 <= 0) goto L_0x00eb
        L_0x0094:
            java.util.Map r6 = r24.i()
            com.applovin.impl.sdk.k r10 = r11.a
            com.applovin.impl.l4 r15 = com.applovin.impl.l4.a3
            java.lang.Object r10 = r10.a((com.applovin.impl.l4) r15)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            if (r6 == 0) goto L_0x00b7
            int r15 = r24.c()
            if (r15 <= 0) goto L_0x00b7
            int r15 = r24.c()
            java.lang.String r15 = java.lang.String.valueOf(r15)
            java.lang.String r14 = "current_retry_attempt"
            r6.put(r14, r15)
        L_0x00b7:
            if (r7 == 0) goto L_0x00ed
            boolean r10 = r10.booleanValue()
            java.lang.String r6 = com.applovin.impl.a7.a((java.util.Map) r6, (boolean) r10)
            com.applovin.impl.sdk.k r10 = r11.a
            java.lang.String r19 = r10.i0()
            com.applovin.impl.sdk.k r10 = r11.a
            r15 = r6
            r16 = r8
            r18 = r5
            r20 = r10
            java.lang.String r10 = com.applovin.impl.i4.b(r15, r16, r18, r19, r20)
            boolean r14 = com.applovin.impl.sdk.utils.StringUtils.isValidString(r6)
            if (r14 == 0) goto L_0x00e5
            boolean r14 = android.text.TextUtils.isEmpty(r10)
            if (r14 == 0) goto L_0x00e5
            java.lang.String r14 = "query"
            r3.put(r14, r6)
        L_0x00e5:
            java.lang.String r6 = "p"
            java.lang.String r2 = com.applovin.impl.sdk.utils.StringUtils.appendQueryParameter(r2, r6, r10)
        L_0x00eb:
            r14 = r2
            goto L_0x00f6
        L_0x00ed:
            boolean r10 = r10.booleanValue()
            java.lang.String r2 = com.applovin.impl.sdk.utils.StringUtils.appendQueryParameters(r2, r6, r10)
            goto L_0x00eb
        L_0x00f6:
            long r21 = android.os.SystemClock.elapsedRealtime()
            java.lang.String r2 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r14)     // Catch:{ all -> 0x0141 }
            java.util.List r6 = e     // Catch:{ all -> 0x0141 }
            java.lang.Boolean r2 = com.applovin.impl.sdk.utils.StringUtils.endsWith(r2, r6)     // Catch:{ all -> 0x0141 }
            boolean r6 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0141 }
            if (r6 == 0) goto L_0x0144
            com.applovin.impl.sdk.o r6 = r11.f3359b     // Catch:{ all -> 0x0141 }
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x0141 }
            r10.<init>(r0)     // Catch:{ all -> 0x0141 }
            r10.append(r13)     // Catch:{ all -> 0x0141 }
            java.lang.String r0 = " request to id=#"
            r10.append(r0)     // Catch:{ all -> 0x0141 }
            int r0 = r14.hashCode()     // Catch:{ all -> 0x0141 }
            r10.append(r0)     // Catch:{ all -> 0x0141 }
            java.lang.String r0 = " \""
            r10.append(r0)     // Catch:{ all -> 0x0141 }
            boolean r0 = r2.booleanValue()     // Catch:{ all -> 0x0141 }
            if (r0 == 0) goto L_0x012d
            r0 = r14
            goto L_0x0131
        L_0x012d:
            java.lang.String r0 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r14)     // Catch:{ all -> 0x0141 }
        L_0x0131:
            r10.append(r0)     // Catch:{ all -> 0x0141 }
            java.lang.String r0 = "\"..."
            r10.append(r0)     // Catch:{ all -> 0x0141 }
            java.lang.String r0 = r10.toString()     // Catch:{ all -> 0x0141 }
            r6.d(r4, r0)     // Catch:{ all -> 0x0141 }
            goto L_0x0144
        L_0x0141:
            r0 = move-exception
            goto L_0x0266
        L_0x0144:
            com.applovin.impl.q3$c$a r0 = new com.applovin.impl.q3$c$a     // Catch:{ all -> 0x0141 }
            r0.<init>()     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c$a r0 = r0.a((java.lang.String) r14)     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c$a r0 = r0.b((java.lang.String) r13)     // Catch:{ all -> 0x0141 }
            java.util.Map r2 = r24.g()     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c$a r0 = r0.a((java.util.Map) r2)     // Catch:{ all -> 0x0141 }
            int r2 = r24.l()     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c$a r10 = r0.a((int) r2)     // Catch:{ all -> 0x0141 }
            org.json.JSONObject r0 = r24.b()     // Catch:{ all -> 0x0141 }
            if (r0 == 0) goto L_0x0217
            if (r7 == 0) goto L_0x0194
            org.json.JSONObject r0 = r24.b()     // Catch:{ all -> 0x0141 }
            java.lang.String r15 = r0.toString()     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.k r0 = r11.a     // Catch:{ all -> 0x0141 }
            java.lang.String r19 = r0.i0()     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.k r0 = r11.a     // Catch:{ all -> 0x0141 }
            r16 = r8
            r18 = r5
            r20 = r0
            byte[] r0 = com.applovin.impl.i4.a((java.lang.String) r15, (long) r16, (com.applovin.impl.i4.a) r18, (java.lang.String) r19, (com.applovin.impl.sdk.k) r20)     // Catch:{ all -> 0x0141 }
            if (r0 != 0) goto L_0x0192
            java.lang.String r2 = "body"
            org.json.JSONObject r6 = r24.b()     // Catch:{ all -> 0x0141 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0141 }
            r3.put(r2, r6)     // Catch:{ all -> 0x0141 }
        L_0x0192:
            r2 = r0
            goto L_0x01a3
        L_0x0194:
            org.json.JSONObject r0 = r24.b()     // Catch:{ all -> 0x0141 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0141 }
            java.lang.String r2 = "UTF-8"
            byte[] r0 = r0.getBytes(r2)     // Catch:{ all -> 0x0141 }
            goto L_0x0192
        L_0x01a3:
            java.lang.String r6 = "gzip"
            if (r7 == 0) goto L_0x01ab
            com.applovin.impl.i4$a r0 = com.applovin.impl.i4.a.V2     // Catch:{ all -> 0x0141 }
            if (r5 == r0) goto L_0x01f9
        L_0x01ab:
            boolean r0 = r24.o()     // Catch:{ all -> 0x0141 }
            if (r0 == 0) goto L_0x01f9
            if (r2 == 0) goto L_0x01f9
            int r0 = r2.length     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.k r5 = r11.a     // Catch:{ all -> 0x0141 }
            com.applovin.impl.l4 r8 = com.applovin.impl.l4.j5     // Catch:{ all -> 0x0141 }
            java.lang.Object r5 = r5.a((com.applovin.impl.l4) r8)     // Catch:{ all -> 0x0141 }
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch:{ all -> 0x0141 }
            int r5 = r5.intValue()     // Catch:{ all -> 0x0141 }
            if (r0 <= r5) goto L_0x01f9
            byte[] r0 = com.applovin.impl.a7.a((byte[]) r2)     // Catch:{ all -> 0x01c9 }
            goto L_0x01fa
        L_0x01c9:
            r0 = move-exception
            r5 = r0
            boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0141 }
            if (r0 == 0) goto L_0x01e6
            com.applovin.impl.sdk.o r0 = r11.f3359b     // Catch:{ all -> 0x0141 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0141 }
            r8.<init>(r1)     // Catch:{ all -> 0x0141 }
            java.lang.String r1 = r11.a((java.lang.String) r14)     // Catch:{ all -> 0x0141 }
            r8.append(r1)     // Catch:{ all -> 0x0141 }
            java.lang.String r1 = r8.toString()     // Catch:{ all -> 0x0141 }
            r0.a(r4, r1, r5)     // Catch:{ all -> 0x0141 }
        L_0x01e6:
            java.lang.String r0 = "url"
            java.lang.String r1 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r14)     // Catch:{ all -> 0x0141 }
            java.util.HashMap r0 = com.applovin.impl.sdk.utils.CollectionUtils.hashMap(r0, r1)     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.k r1 = r11.a     // Catch:{ all -> 0x0141 }
            com.applovin.impl.m1 r1 = r1.E()     // Catch:{ all -> 0x0141 }
            r1.a((java.lang.String) r4, (java.lang.String) r6, (java.lang.Throwable) r5, (java.util.Map) r0)     // Catch:{ all -> 0x0141 }
        L_0x01f9:
            r0 = 0
        L_0x01fa:
            java.lang.String r1 = "Content-Type"
            java.lang.String r4 = "application/json; charset=utf-8"
            r10.a(r1, r4)     // Catch:{ all -> 0x0141 }
            boolean r1 = r24.o()     // Catch:{ all -> 0x0141 }
            if (r1 == 0) goto L_0x0212
            if (r0 == 0) goto L_0x0212
            java.lang.String r1 = "Content-Encoding"
            r10.a(r1, r6)     // Catch:{ all -> 0x0141 }
            r10.a((byte[]) r0)     // Catch:{ all -> 0x0141 }
            goto L_0x0217
        L_0x0212:
            if (r2 == 0) goto L_0x0217
            r10.a((byte[]) r2)     // Catch:{ all -> 0x0141 }
        L_0x0217:
            boolean r0 = r3.isEmpty()     // Catch:{ all -> 0x0141 }
            if (r0 != 0) goto L_0x0231
            java.lang.String r0 = "request"
            java.lang.String r1 = com.applovin.impl.sdk.utils.StringUtils.getHostAndPath(r14)     // Catch:{ all -> 0x0141 }
            r3.put(r0, r1)     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.k r0 = r11.a     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.EventServiceImpl r0 = r0.G()     // Catch:{ all -> 0x0141 }
            java.lang.String r1 = "ref"
            r0.trackEvent(r1, r3)     // Catch:{ all -> 0x0141 }
        L_0x0231:
            com.applovin.impl.q3 r0 = r11.c     // Catch:{ all -> 0x0141 }
            com.applovin.impl.m0$c r15 = new com.applovin.impl.m0$c     // Catch:{ all -> 0x0141 }
            java.lang.Object r6 = r24.d()     // Catch:{ all -> 0x0141 }
            r16 = 0
            r1 = r15
            r2 = r23
            r3 = r14
            r4 = r24
            r5 = r13
            r8 = r25
            r9 = r26
            r12 = r10
            r10 = r16
            r1.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c$a r1 = r12.a((oOOO0O0O.o000OooO.C1505Wja3o2vx62) r15)     // Catch:{ all -> 0x0141 }
            com.applovin.impl.sdk.k r2 = r11.a     // Catch:{ all -> 0x0141 }
            com.applovin.impl.r5 r2 = r2.q0()     // Catch:{ all -> 0x0141 }
            java.util.concurrent.Executor r2 = r2.c()     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c$a r1 = r1.a((java.util.concurrent.Executor) r2)     // Catch:{ all -> 0x0141 }
            com.applovin.impl.q3$c r1 = r1.a()     // Catch:{ all -> 0x0141 }
            r0.a(r1)     // Catch:{ all -> 0x0141 }
            goto L_0x0280
        L_0x0266:
            long r1 = android.os.SystemClock.elapsedRealtime()
            long r5 = r1 - r21
            r4 = 0
            r1 = r23
            r2 = r13
            r3 = r14
            r7 = r0
            r1.a((java.lang.String) r2, (java.lang.String) r3, (int) r4, (long) r5, (java.lang.Throwable) r7)
            java.lang.String r0 = r0.getMessage()
            r1 = 0
            r2 = r26
            r3 = 0
            r2.a(r14, r1, r0, r3)
        L_0x0280:
            return
        L_0x0281:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No callback specified"
            r0.<init>(r1)
            throw r0
        L_0x0289:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No method specified"
            r0.<init>(r1)
            throw r0
        L_0x0291:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No endpoint specified"
            r0.<init>(r1)
            throw r0
        L_0x0299:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No request specified"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.m0.a(com.applovin.impl.sdk.network.a, com.applovin.impl.m0$b, com.applovin.impl.m0$e):void");
    }

    public d a() {
        return this.d;
    }

    /* access modifiers changed from: private */
    public Object a(String str, Object obj) {
        if (obj == null) {
            return str;
        }
        if (str != null && str.length() >= 3) {
            if (obj instanceof JSONObject) {
                return new JSONObject(str);
            }
            if (obj instanceof c8) {
                return d8.a(str, this.a);
            }
            if (obj instanceof String) {
                return str;
            }
            if (o.a()) {
                o oVar = this.f3359b;
                oVar.b("ConnectionManager", "Failed to process response of type '" + obj.getClass().getName() + "'");
            }
        }
        return obj;
    }

    /* access modifiers changed from: private */
    public void a(String str, String str2, int i, long j) {
        if (o.a()) {
            o oVar = this.f3359b;
            oVar.d("ConnectionManager", "Successful " + str + " returned " + i + " in " + (((float) j) / 1000.0f) + " s over " + n0.g(this.a) + " to " + a(str2));
        }
    }

    /* access modifiers changed from: private */
    public void a(String str, String str2, int i, long j, Throwable th) {
        if (o.a()) {
            o oVar = this.f3359b;
            oVar.a("ConnectionManager", "Failed " + str + " returned " + i + " in " + (((float) j) / 1000.0f) + " s over " + n0.g(this.a) + " to " + a(str2), th);
        }
    }

    private String a(String str) {
        return "#" + str.hashCode() + " \"" + StringUtils.getHostAndPath(str) + "\"";
    }
}
