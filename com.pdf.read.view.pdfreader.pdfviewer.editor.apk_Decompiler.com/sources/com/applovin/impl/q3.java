package com.applovin.impl;

import android.os.Process;
import com.applovin.impl.sdk.k;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o000OooO.C1505Wja3o2vx62;

public class q3 {
    private final PriorityBlockingQueue a = new PriorityBlockingQueue();

    /* renamed from: b  reason: collision with root package name */
    private final k f3444b;

    public static class b extends Thread {
        private final BlockingQueue a;

        /* renamed from: b  reason: collision with root package name */
        private final k f3445b;

        private void a() {
            b((c) this.a.take());
        }

        /* JADX WARNING: Removed duplicated region for block: B:66:0x00d3 A[Catch:{ all -> 0x00f8, all -> 0x0100, all -> 0x00f4, all -> 0x00df }] */
        /* JADX WARNING: Removed duplicated region for block: B:69:0x00e4 A[SYNTHETIC, Splitter:B:69:0x00e4] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void b(com.applovin.impl.q3.c r17) {
            /*
                r16 = this;
                r1 = r16
                java.lang.String r2 = "processRequest"
                java.lang.String r3 = "details"
                java.lang.String r4 = "NetworkCommunicationThread"
                long r5 = android.os.SystemClock.elapsedRealtime()
                r7 = 0
                r8 = 0
                java.net.HttpURLConnection r9 = r16.a(r17)     // Catch:{ all -> 0x00b7 }
                byte[] r0 = r17.d     // Catch:{ all -> 0x005e }
                if (r0 == 0) goto L_0x0063
                byte[] r0 = r17.d     // Catch:{ all -> 0x005e }
                int r0 = r0.length     // Catch:{ all -> 0x005e }
                if (r0 <= 0) goto L_0x0063
                r0 = 1
                r9.setDoOutput(r0)     // Catch:{ all -> 0x005e }
                byte[] r0 = r17.d     // Catch:{ all -> 0x005e }
                int r0 = r0.length     // Catch:{ all -> 0x005e }
                r9.setFixedLengthStreamingMode(r0)     // Catch:{ all -> 0x005e }
                java.io.OutputStream r10 = r9.getOutputStream()     // Catch:{ all -> 0x003a }
                byte[] r0 = r17.d     // Catch:{ all -> 0x003c }
                r10.write(r0)     // Catch:{ all -> 0x003c }
                r10.close()     // Catch:{ all -> 0x003a }
                goto L_0x0063
            L_0x003a:
                r0 = move-exception
                goto L_0x004a
            L_0x003c:
                r0 = move-exception
                r11 = r0
                if (r10 == 0) goto L_0x0049
                r10.close()     // Catch:{ all -> 0x0044 }
                goto L_0x0049
            L_0x0044:
                r0 = move-exception
                r10 = r0
                r11.addSuppressed(r10)     // Catch:{ all -> 0x003a }
            L_0x0049:
                throw r11     // Catch:{ all -> 0x003a }
            L_0x004a:
                java.util.HashMap r10 = new java.util.HashMap     // Catch:{ all -> 0x005e }
                r10.<init>()     // Catch:{ all -> 0x005e }
                java.lang.String r11 = "outputStream"
                com.applovin.impl.sdk.utils.CollectionUtils.putStringIfValid(r3, r11, r10)     // Catch:{ all -> 0x005e }
                com.applovin.impl.sdk.k r11 = r1.f3445b     // Catch:{ all -> 0x005e }
                com.applovin.impl.m1 r11 = r11.E()     // Catch:{ all -> 0x005e }
                r11.a((java.lang.String) r4, (java.lang.String) r2, (java.lang.Throwable) r0, (java.util.Map) r10)     // Catch:{ all -> 0x005e }
                throw r0     // Catch:{ all -> 0x005e }
            L_0x005e:
                r0 = move-exception
                r10 = r0
                r13 = r8
                goto L_0x00bb
            L_0x0063:
                long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x005e }
                int r7 = r9.getResponseCode()     // Catch:{ all -> 0x005e }
                long r10 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x005e }
                if (r7 <= 0) goto L_0x00b2
                java.io.InputStream r12 = r9.getInputStream()     // Catch:{ all -> 0x0097 }
                com.applovin.impl.sdk.k r0 = r1.f3445b     // Catch:{ all -> 0x0089 }
                byte[] r13 = com.applovin.impl.n0.a((java.io.InputStream) r12, (com.applovin.impl.sdk.k) r0)     // Catch:{ all -> 0x0089 }
                if (r12 == 0) goto L_0x0083
                r12.close()     // Catch:{ all -> 0x0081 }
                goto L_0x0083
            L_0x0081:
                r0 = move-exception
                goto L_0x009b
            L_0x0083:
                r0 = r8
                r11 = r10
                r10 = r0
            L_0x0086:
                r8 = r13
                goto L_0x0123
            L_0x0089:
                r0 = move-exception
                r10 = r0
                if (r12 == 0) goto L_0x009a
                r12.close()     // Catch:{ all -> 0x0091 }
                goto L_0x009a
            L_0x0091:
                r0 = move-exception
                r11 = r0
                r10.addSuppressed(r11)     // Catch:{ all -> 0x0097 }
                goto L_0x009a
            L_0x0097:
                r0 = move-exception
                r13 = r8
                goto L_0x009b
            L_0x009a:
                throw r10     // Catch:{ all -> 0x0097 }
            L_0x009b:
                java.util.HashMap r10 = new java.util.HashMap     // Catch:{ all -> 0x00af }
                r10.<init>()     // Catch:{ all -> 0x00af }
                java.lang.String r11 = "responseDataInputStream"
                com.applovin.impl.sdk.utils.CollectionUtils.putStringIfValid(r3, r11, r10)     // Catch:{ all -> 0x00af }
                com.applovin.impl.sdk.k r11 = r1.f3445b     // Catch:{ all -> 0x00af }
                com.applovin.impl.m1 r11 = r11.E()     // Catch:{ all -> 0x00af }
                r11.a((java.lang.String) r4, (java.lang.String) r2, (java.lang.Throwable) r0, (java.util.Map) r10)     // Catch:{ all -> 0x00af }
                throw r0     // Catch:{ all -> 0x00af }
            L_0x00af:
                r0 = move-exception
                r10 = r0
                goto L_0x00bb
            L_0x00b2:
                r0 = r8
                r11 = r10
                r10 = r0
                goto L_0x0123
            L_0x00b7:
                r0 = move-exception
                r10 = r0
                r9 = r8
                r13 = r9
            L_0x00bb:
                long r11 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00df }
                com.applovin.impl.sdk.k r0 = r1.f3445b     // Catch:{ all -> 0x00df }
                com.applovin.impl.sdk.o r0 = r0.O()     // Catch:{ all -> 0x00df }
                r0.a((java.lang.String) r4, (java.lang.Throwable) r10)     // Catch:{ all -> 0x00df }
                com.applovin.impl.sdk.k r0 = r1.f3445b     // Catch:{ all -> 0x00df }
                r0.O()     // Catch:{ all -> 0x00df }
                boolean r0 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x00df }
                if (r0 == 0) goto L_0x00e2
                com.applovin.impl.sdk.k r0 = r1.f3445b     // Catch:{ all -> 0x00df }
                com.applovin.impl.sdk.o r0 = r0.O()     // Catch:{ all -> 0x00df }
                java.lang.String r14 = "Failed to make HTTP request"
                r0.d(r4, r14, r10)     // Catch:{ all -> 0x00df }
                goto L_0x00e2
            L_0x00df:
                r0 = move-exception
                goto L_0x0155
            L_0x00e2:
                if (r9 == 0) goto L_0x00f6
                java.io.InputStream r14 = r9.getErrorStream()     // Catch:{ all -> 0x00f4 }
                com.applovin.impl.sdk.k r0 = r1.f3445b     // Catch:{ all -> 0x00f8 }
                byte[] r8 = com.applovin.impl.n0.a((java.io.InputStream) r14, (com.applovin.impl.sdk.k) r0)     // Catch:{ all -> 0x00f8 }
                if (r14 == 0) goto L_0x00f6
                r14.close()     // Catch:{ all -> 0x00f4 }
                goto L_0x00f6
            L_0x00f4:
                r0 = move-exception
                goto L_0x0106
            L_0x00f6:
                r0 = r8
                goto L_0x0086
            L_0x00f8:
                r0 = move-exception
                r15 = r0
                if (r14 == 0) goto L_0x0105
                r14.close()     // Catch:{ all -> 0x0100 }
                goto L_0x0105
            L_0x0100:
                r0 = move-exception
                r14 = r0
                r15.addSuppressed(r14)     // Catch:{ all -> 0x00f4 }
            L_0x0105:
                throw r15     // Catch:{ all -> 0x00f4 }
            L_0x0106:
                com.applovin.impl.sdk.k r14 = r1.f3445b     // Catch:{ all -> 0x00df }
                com.applovin.impl.sdk.o r14 = r14.O()     // Catch:{ all -> 0x00df }
                r14.a((java.lang.String) r4, (java.lang.Throwable) r10)     // Catch:{ all -> 0x00df }
                java.util.HashMap r14 = new java.util.HashMap     // Catch:{ all -> 0x00df }
                r14.<init>()     // Catch:{ all -> 0x00df }
                java.lang.String r15 = "responseErrorDataInputStream"
                com.applovin.impl.sdk.utils.CollectionUtils.putStringIfValid(r3, r15, r14)     // Catch:{ all -> 0x00df }
                com.applovin.impl.sdk.k r3 = r1.f3445b     // Catch:{ all -> 0x00df }
                com.applovin.impl.m1 r3 = r3.E()     // Catch:{ all -> 0x00df }
                r3.a((java.lang.String) r4, (java.lang.String) r2, (java.lang.Throwable) r0, (java.util.Map) r14)     // Catch:{ all -> 0x00df }
                goto L_0x00f6
            L_0x0123:
                com.applovin.impl.sdk.k r2 = r1.f3445b
                com.applovin.impl.a7.a((java.net.HttpURLConnection) r9, (com.applovin.impl.sdk.k) r2)
                com.applovin.impl.q3$d$a r2 = com.applovin.impl.q3.d.a()
                com.applovin.impl.q3$d$a r2 = r2.a((int) r7)
                com.applovin.impl.q3$d$a r2 = r2.a((byte[]) r8)
                com.applovin.impl.q3$d$a r0 = r2.b((byte[]) r0)
                long r11 = r11 - r5
                com.applovin.impl.q3$d$a r0 = r0.a((long) r11)
                com.applovin.impl.q3$d$a r0 = r0.a((java.lang.Throwable) r10)
                com.applovin.impl.q3$d r0 = r0.a()
                java.util.concurrent.Executor r2 = r17.g
                com.applovin.impl.Wja3o2vx62 r3 = new com.applovin.impl.Wja3o2vx62
                r4 = 1
                r5 = r17
                r3.<init>(r4, r5, r0)
                r2.execute(r3)
                return
            L_0x0155:
                com.applovin.impl.sdk.k r2 = r1.f3445b
                com.applovin.impl.a7.a((java.net.HttpURLConnection) r9, (com.applovin.impl.sdk.k) r2)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.q3.b.b(com.applovin.impl.q3$c):void");
        }

        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    a();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        private b(BlockingQueue blockingQueue, int i, k kVar) {
            super("AppLovinSdk:network");
            if (blockingQueue == null) {
                throw new IllegalArgumentException("No request queue specified");
            } else if (kVar != null) {
                this.a = blockingQueue;
                this.f3445b = kVar;
                setPriority(((Integer) kVar.a(l4.Q)).intValue());
            } else {
                throw new IllegalArgumentException("No sdk specified");
            }
        }

        private HttpURLConnection a(c cVar) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(cVar.a).openConnection();
            httpURLConnection.setRequestMethod(cVar.f3446b);
            httpURLConnection.setConnectTimeout(cVar.e);
            httpURLConnection.setReadTimeout(cVar.e);
            httpURLConnection.setDefaultUseCaches(false);
            httpURLConnection.setAllowUserInteraction(false);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setDoInput(true);
            if (!cVar.c.isEmpty()) {
                for (Map.Entry entry : cVar.c.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            return httpURLConnection;
        }
    }

    public static class c implements Comparable {
        private static final AtomicInteger i = new AtomicInteger();
        /* access modifiers changed from: private */
        public final String a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final String f3446b;
        /* access modifiers changed from: private */
        public final Map c;
        /* access modifiers changed from: private */
        public final byte[] d;
        /* access modifiers changed from: private */
        public final int e;
        /* access modifiers changed from: private */
        public final C1505Wja3o2vx62 f;
        /* access modifiers changed from: private */
        public final Executor g;
        private final int h;

        public static class a {
            /* access modifiers changed from: private */
            public String a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public String f3447b;
            /* access modifiers changed from: private */
            public Map c = new HashMap();
            /* access modifiers changed from: private */
            public byte[] d;
            /* access modifiers changed from: private */
            public int e;
            /* access modifiers changed from: private */
            public C1505Wja3o2vx62 f;
            /* access modifiers changed from: private */
            public Executor g;

            public a a(String str) {
                this.a = str;
                return this;
            }

            public a b(String str) {
                this.f3447b = str;
                return this;
            }

            public a a(Map map) {
                if (map == null) {
                    map = new HashMap();
                }
                this.c = map;
                return this;
            }

            public a a(String str, String str2) {
                this.c.put(str, str2);
                return this;
            }

            public a a(byte[] bArr) {
                this.d = bArr;
                return this;
            }

            public a a(int i) {
                this.e = i;
                return this;
            }

            public a a(C1505Wja3o2vx62 wja3o2vx62) {
                this.f = wja3o2vx62;
                return this;
            }

            public a a(Executor executor) {
                this.g = executor;
                return this;
            }

            public c a() {
                return new c(this);
            }
        }

        /* renamed from: h */
        public int compareTo(c cVar) {
            return this.h - cVar.h;
        }

        private c(a aVar) {
            this.a = aVar.a;
            this.f3446b = aVar.f3447b;
            this.c = aVar.c != null ? aVar.c : Collections.emptyMap();
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = i.incrementAndGet();
        }
    }

    public static class d {
        private final int a;

        /* renamed from: b  reason: collision with root package name */
        private final byte[] f3448b;
        private final byte[] c;
        private final long d;
        private final Throwable e;

        public static class a {
            /* access modifiers changed from: private */
            public int a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public byte[] f3449b;
            /* access modifiers changed from: private */
            public byte[] c;
            /* access modifiers changed from: private */
            public long d;
            /* access modifiers changed from: private */
            public Throwable e;

            public a a(int i) {
                this.a = i;
                return this;
            }

            public a b(byte[] bArr) {
                this.c = bArr;
                return this;
            }

            public a a(byte[] bArr) {
                this.f3449b = bArr;
                return this;
            }

            public a a(Throwable th) {
                this.e = th;
                return this;
            }

            public a a(long j) {
                this.d = j;
                return this;
            }

            public d a() {
                return new d(this);
            }
        }

        public static a a() {
            return new a();
        }

        public int b() {
            return this.a;
        }

        public int c() {
            Throwable th = this.e;
            if (th == null) {
                return this.a;
            }
            throw th;
        }

        public byte[] d() {
            Throwable th = this.e;
            if (th == null) {
                return this.f3448b;
            }
            throw th;
        }

        public long e() {
            return this.d;
        }

        public byte[] f() {
            return this.c;
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.f3448b = aVar.f3449b;
            this.c = aVar.c;
            this.d = aVar.d;
            this.e = aVar.e;
        }
    }

    public q3(k kVar) {
        this.f3444b = kVar;
    }

    public void a() {
        for (int i = 0; i < ((Integer) this.f3444b.a(l4.P)).intValue(); i++) {
            new b(this.a, i, this.f3444b).start();
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            this.a.add(cVar);
            return;
        }
        throw new IllegalArgumentException("No request specified");
    }
}
