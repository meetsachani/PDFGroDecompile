package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.thrid.okhttp.internal.http2.h;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.Settings;

public final class g implements Closeable {
    static final /* synthetic */ boolean A = true;
    /* access modifiers changed from: private */
    public static final ExecutorService z = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Http2Connection", true));
    final boolean a;

    /* renamed from: b  reason: collision with root package name */
    final j f5941b;
    final Map<Integer, i> c = new LinkedHashMap();
    final String d;
    int e;
    int f;
    /* access modifiers changed from: private */
    public boolean g;
    /* access modifiers changed from: private */
    public final ScheduledExecutorService h;
    private final ExecutorService i;
    final l j;
    /* access modifiers changed from: private */
    public long k = 0;
    /* access modifiers changed from: private */
    public long l = 0;
    private long m = 0;
    private long n = 0;
    private long o = 0;
    private long p = 0;
    private long q = 0;
    long r = 0;
    long s;
    m t = new m();
    final m u;
    final Socket v;
    final j w;
    final l x;
    final Set<Integer> y;

    public class a extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5942b;
        final /* synthetic */ b c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(String str, Object[] objArr, int i, b bVar) {
            super(str, objArr);
            this.f5942b = i;
            this.c = bVar;
        }

        public void b() {
            try {
                g.this.b(this.f5942b, this.c);
            } catch (IOException unused) {
                g.this.h();
            }
        }
    }

    public class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5943b;
        final /* synthetic */ long c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(String str, Object[] objArr, int i, long j) {
            super(str, objArr);
            this.f5943b = i;
            this.c = j;
        }

        public void b() {
            try {
                g.this.w.a(this.f5943b, this.c);
            } catch (IOException unused) {
                g.this.h();
            }
        }
    }

    public class c extends com.mbridge.msdk.thrid.okhttp.internal.b {
        public c(String str, Object... objArr) {
            super(str, objArr);
        }

        public void b() {
            g.this.a(false, 2, 0);
        }
    }

    public class d extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5945b;
        final /* synthetic */ List c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.f5945b = i;
            this.c = list;
        }

        public void b() {
            if (g.this.j.a(this.f5945b, (List<c>) this.c)) {
                try {
                    g.this.w.a(this.f5945b, b.CANCEL);
                    synchronized (g.this) {
                        g.this.y.remove(Integer.valueOf(this.f5945b));
                    }
                } catch (IOException unused) {
                }
            }
        }
    }

    public class e extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5946b;
        final /* synthetic */ List c;
        final /* synthetic */ boolean d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(String str, Object[] objArr, int i, List list, boolean z) {
            super(str, objArr);
            this.f5946b = i;
            this.c = list;
            this.d = z;
        }

        public void b() {
            boolean a = g.this.j.a(this.f5946b, this.c, this.d);
            if (a) {
                try {
                    g.this.w.a(this.f5946b, b.CANCEL);
                } catch (IOException unused) {
                    return;
                }
            }
            if (a || this.d) {
                synchronized (g.this) {
                    g.this.y.remove(Integer.valueOf(this.f5946b));
                }
            }
        }
    }

    public class f extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5947b;
        final /* synthetic */ com.mbridge.msdk.thrid.okio.c c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public f(String str, Object[] objArr, int i, com.mbridge.msdk.thrid.okio.c cVar, int i2, boolean z) {
            super(str, objArr);
            this.f5947b = i;
            this.c = cVar;
            this.d = i2;
            this.e = z;
        }

        public void b() {
            try {
                boolean a = g.this.j.a(this.f5947b, this.c, this.d, this.e);
                if (a) {
                    g.this.w.a(this.f5947b, b.CANCEL);
                }
                if (a || this.e) {
                    synchronized (g.this) {
                        g.this.y.remove(Integer.valueOf(this.f5947b));
                    }
                }
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.mbridge.msdk.thrid.okhttp.internal.http2.g$g  reason: collision with other inner class name */
    public class C0236g extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f5948b;
        final /* synthetic */ b c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public C0236g(String str, Object[] objArr, int i, b bVar) {
            super(str, objArr);
            this.f5948b = i;
            this.c = bVar;
        }

        public void b() {
            g.this.j.a(this.f5948b, this.c);
            synchronized (g.this) {
                g.this.y.remove(Integer.valueOf(this.f5948b));
            }
        }
    }

    public final class i extends com.mbridge.msdk.thrid.okhttp.internal.b {
        public i() {
            super("OkHttp %s ping", g.this.d);
        }

        public void b() {
            boolean z;
            synchronized (g.this) {
                if (g.this.l < g.this.k) {
                    z = true;
                } else {
                    g.e(g.this);
                    z = false;
                }
            }
            if (z) {
                g.this.h();
            } else {
                g.this.a(false, 1, 0);
            }
        }
    }

    public static abstract class j {
        public static final j a = new a();

        public static class a extends j {
            public void a(i iVar) throws IOException {
                iVar.a(b.REFUSED_STREAM);
            }
        }

        public void a(g gVar) {
        }

        public abstract void a(i iVar) throws IOException;
    }

    public final class k extends com.mbridge.msdk.thrid.okhttp.internal.b {

        /* renamed from: b  reason: collision with root package name */
        final boolean f5951b;
        final int c;
        final int d;

        public k(boolean z, int i, int i2) {
            super("OkHttp %s ping %08x%08x", g.this.d, Integer.valueOf(i), Integer.valueOf(i2));
            this.f5951b = z;
            this.c = i;
            this.d = i2;
        }

        public void b() {
            g.this.a(this.f5951b, this.c, this.d);
        }
    }

    public class l extends com.mbridge.msdk.thrid.okhttp.internal.b implements h.b {

        /* renamed from: b  reason: collision with root package name */
        final h f5952b;

        public class a extends com.mbridge.msdk.thrid.okhttp.internal.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ i f5953b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(String str, Object[] objArr, i iVar) {
                super(str, objArr);
                this.f5953b = iVar;
            }

            public void b() {
                try {
                    g.this.f5941b.a(this.f5953b);
                } catch (IOException e) {
                    com.mbridge.msdk.thrid.okhttp.internal.platform.g d = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d();
                    d.a(4, "Http2Connection.Listener failure for " + g.this.d, (Throwable) e);
                    try {
                        this.f5953b.a(b.PROTOCOL_ERROR);
                    } catch (IOException unused) {
                    }
                }
            }
        }

        public class b extends com.mbridge.msdk.thrid.okhttp.internal.b {

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ boolean f5954b;
            final /* synthetic */ m c;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public b(String str, Object[] objArr, boolean z, m mVar) {
                super(str, objArr);
                this.f5954b = z;
                this.c = mVar;
            }

            public void b() {
                l.this.b(this.f5954b, this.c);
            }
        }

        public class c extends com.mbridge.msdk.thrid.okhttp.internal.b {
            public c(String str, Object... objArr) {
                super(str, objArr);
            }

            public void b() {
                g gVar = g.this;
                gVar.f5941b.a(gVar);
            }
        }

        public l(h hVar) {
            super("OkHttp %s", g.this.d);
            this.f5952b = hVar;
        }

        public void a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:11:0x001b, code lost:
            r2 = th;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
            r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            r4.c.a(r0, r0);
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0022 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b() {
            /*
                r4 = this;
                com.mbridge.msdk.thrid.okhttp.internal.http2.b r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.INTERNAL_ERROR
                com.mbridge.msdk.thrid.okhttp.internal.http2.h r1 = r4.f5952b     // Catch:{ IOException -> 0x0021, all -> 0x001d }
                r1.a((com.mbridge.msdk.thrid.okhttp.internal.http2.h.b) r4)     // Catch:{ IOException -> 0x0021, all -> 0x001d }
            L_0x0007:
                com.mbridge.msdk.thrid.okhttp.internal.http2.h r1 = r4.f5952b     // Catch:{ IOException -> 0x0021, all -> 0x001d }
                r2 = 0
                boolean r1 = r1.a((boolean) r2, (com.mbridge.msdk.thrid.okhttp.internal.http2.h.b) r4)     // Catch:{ IOException -> 0x0021, all -> 0x001d }
                if (r1 == 0) goto L_0x0011
                goto L_0x0007
            L_0x0011:
                com.mbridge.msdk.thrid.okhttp.internal.http2.b r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.NO_ERROR     // Catch:{ IOException -> 0x0021, all -> 0x001d }
                com.mbridge.msdk.thrid.okhttp.internal.http2.b r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL     // Catch:{ IOException -> 0x0022 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ IOException -> 0x0029 }
                r2.a((com.mbridge.msdk.thrid.okhttp.internal.http2.b) r1, (com.mbridge.msdk.thrid.okhttp.internal.http2.b) r0)     // Catch:{ IOException -> 0x0029 }
                goto L_0x0029
            L_0x001b:
                r2 = move-exception
                goto L_0x002f
            L_0x001d:
                r1 = move-exception
                r2 = r1
                r1 = r0
                goto L_0x002f
            L_0x0021:
                r1 = r0
            L_0x0022:
                com.mbridge.msdk.thrid.okhttp.internal.http2.b r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.PROTOCOL_ERROR     // Catch:{ all -> 0x001b }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ IOException -> 0x0029 }
                r1.a((com.mbridge.msdk.thrid.okhttp.internal.http2.b) r0, (com.mbridge.msdk.thrid.okhttp.internal.http2.b) r0)     // Catch:{ IOException -> 0x0029 }
            L_0x0029:
                com.mbridge.msdk.thrid.okhttp.internal.http2.h r0 = r4.f5952b
                com.mbridge.msdk.thrid.okhttp.internal.c.a((java.io.Closeable) r0)
                return
            L_0x002f:
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r3 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ IOException -> 0x0034 }
                r3.a((com.mbridge.msdk.thrid.okhttp.internal.http2.b) r1, (com.mbridge.msdk.thrid.okhttp.internal.http2.b) r0)     // Catch:{ IOException -> 0x0034 }
            L_0x0034:
                com.mbridge.msdk.thrid.okhttp.internal.http2.h r0 = r4.f5952b
                com.mbridge.msdk.thrid.okhttp.internal.c.a((java.io.Closeable) r0)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.l.b():void");
        }

        public void a(int i, int i2, int i3, boolean z) {
        }

        public void a(boolean z, int i, com.mbridge.msdk.thrid.okio.e eVar, int i2) throws IOException {
            if (g.this.b(i)) {
                g.this.a(i, eVar, i2, z);
                return;
            }
            i a2 = g.this.a(i);
            if (a2 == null) {
                g.this.c(i, b.PROTOCOL_ERROR);
                long j = (long) i2;
                g.this.g(j);
                eVar.skip(j);
                return;
            }
            a2.a(eVar, i2);
            if (z) {
                a2.i();
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0070, code lost:
            r0.a(r10);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0073, code lost:
            if (r7 == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0075, code lost:
            r0.i();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:37:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a(boolean r7, int r8, int r9, java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> r10) {
            /*
                r6 = this;
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r9 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this
                boolean r9 = r9.b((int) r8)
                if (r9 == 0) goto L_0x000e
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r9 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this
                r9.b(r8, r10, r7)
                return
            L_0x000e:
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r9 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this
                monitor-enter(r9)
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0023 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = r0.a((int) r8)     // Catch:{ all -> 0x0023 }
                if (r0 != 0) goto L_0x006f
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0023 }
                boolean r0 = r0.g     // Catch:{ all -> 0x0023 }
                if (r0 == 0) goto L_0x0025
                monitor-exit(r9)     // Catch:{ all -> 0x0023 }
                return
            L_0x0023:
                r7 = move-exception
                goto L_0x0079
            L_0x0025:
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0023 }
                int r1 = r0.e     // Catch:{ all -> 0x0023 }
                if (r8 > r1) goto L_0x002d
                monitor-exit(r9)     // Catch:{ all -> 0x0023 }
                return
            L_0x002d:
                int r1 = r8 % 2
                int r0 = r0.f     // Catch:{ all -> 0x0023 }
                int r0 = r0 % 2
                if (r1 != r0) goto L_0x0037
                monitor-exit(r9)     // Catch:{ all -> 0x0023 }
                return
            L_0x0037:
                com.mbridge.msdk.thrid.okhttp.p r5 = com.mbridge.msdk.thrid.okhttp.internal.c.b((java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c>) r10)     // Catch:{ all -> 0x0023 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r10 = new com.mbridge.msdk.thrid.okhttp.internal.http2.i     // Catch:{ all -> 0x0023 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0023 }
                r3 = 0
                r0 = r10
                r1 = r8
                r4 = r7
                r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0023 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r7 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0023 }
                r7.e = r8     // Catch:{ all -> 0x0023 }
                java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r7 = r7.c     // Catch:{ all -> 0x0023 }
                java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0023 }
                r7.put(r0, r10)     // Catch:{ all -> 0x0023 }
                java.util.concurrent.ExecutorService r7 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.z     // Catch:{ all -> 0x0023 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g$l$a r0 = new com.mbridge.msdk.thrid.okhttp.internal.http2.g$l$a     // Catch:{ all -> 0x0023 }
                java.lang.String r1 = "OkHttp %s stream %d"
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0023 }
                java.lang.String r2 = r2.d     // Catch:{ all -> 0x0023 }
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0023 }
                java.lang.Object[] r8 = new java.lang.Object[]{r2, r8}     // Catch:{ all -> 0x0023 }
                r0.<init>(r1, r8, r10)     // Catch:{ all -> 0x0023 }
                r7.execute(r0)     // Catch:{ all -> 0x0023 }
                monitor-exit(r9)     // Catch:{ all -> 0x0023 }
                return
            L_0x006f:
                monitor-exit(r9)     // Catch:{ all -> 0x0023 }
                r0.a((java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c>) r10)
                if (r7 == 0) goto L_0x0078
                r0.i()
            L_0x0078:
                return
            L_0x0079:
                monitor-exit(r9)     // Catch:{ all -> 0x0023 }
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.l.a(boolean, int, int, java.util.List):void");
        }

        /* JADX WARNING: type inference failed for: r2v11, types: [java.lang.Object[]] */
        /* JADX WARNING: Can't wrap try/catch for region: R(8:2|3|7|19|20|22|23|24) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:22:0x0067 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(boolean r5, com.mbridge.msdk.thrid.okhttp.internal.http2.m r6) {
            /*
                r4 = this;
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this
                com.mbridge.msdk.thrid.okhttp.internal.http2.j r0 = r0.w
                monitor-enter(r0)
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0065 }
                monitor-enter(r1)     // Catch:{ all -> 0x0065 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.m r2 = r2.u     // Catch:{ all -> 0x001a }
                int r2 = r2.c()     // Catch:{ all -> 0x001a }
                if (r5 == 0) goto L_0x001d
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r5 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.m r5 = r5.u     // Catch:{ all -> 0x001a }
                r5.a()     // Catch:{ all -> 0x001a }
                goto L_0x001d
            L_0x001a:
                r5 = move-exception
                goto L_0x0097
            L_0x001d:
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r5 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.m r5 = r5.u     // Catch:{ all -> 0x001a }
                r5.a((com.mbridge.msdk.thrid.okhttp.internal.http2.m) r6)     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r5 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.m r5 = r5.u     // Catch:{ all -> 0x001a }
                int r5 = r5.c()     // Catch:{ all -> 0x001a }
                r6 = -1
                r3 = 0
                if (r5 == r6) goto L_0x0058
                if (r5 == r2) goto L_0x0058
                int r5 = r5 - r2
                long r5 = (long) r5     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r2 = r2.c     // Catch:{ all -> 0x001a }
                boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x001a }
                if (r2 != 0) goto L_0x005a
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r2 = r2.c     // Catch:{ all -> 0x001a }
                java.util.Collection r2 = r2.values()     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r3 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x001a }
                java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r3 = r3.c     // Catch:{ all -> 0x001a }
                int r3 = r3.size()     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i[] r3 = new com.mbridge.msdk.thrid.okhttp.internal.http2.i[r3]     // Catch:{ all -> 0x001a }
                java.lang.Object[] r2 = r2.toArray(r3)     // Catch:{ all -> 0x001a }
                r3 = r2
                com.mbridge.msdk.thrid.okhttp.internal.http2.i[] r3 = (com.mbridge.msdk.thrid.okhttp.internal.http2.i[]) r3     // Catch:{ all -> 0x001a }
                goto L_0x005a
            L_0x0058:
                r5 = 0
            L_0x005a:
                monitor-exit(r1)     // Catch:{ all -> 0x001a }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ IOException -> 0x0067 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.j r2 = r1.w     // Catch:{ IOException -> 0x0067 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.m r1 = r1.u     // Catch:{ IOException -> 0x0067 }
                r2.a(r1)     // Catch:{ IOException -> 0x0067 }
                goto L_0x006c
            L_0x0065:
                r5 = move-exception
                goto L_0x0099
            L_0x0067:
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this     // Catch:{ all -> 0x0065 }
                r1.h()     // Catch:{ all -> 0x0065 }
            L_0x006c:
                monitor-exit(r0)     // Catch:{ all -> 0x0065 }
                if (r3 == 0) goto L_0x0080
                int r0 = r3.length
                r1 = 0
            L_0x0071:
                if (r1 >= r0) goto L_0x0080
                r2 = r3[r1]
                monitor-enter(r2)
                r2.a((long) r5)     // Catch:{ all -> 0x007d }
                monitor-exit(r2)     // Catch:{ all -> 0x007d }
                int r1 = r1 + 1
                goto L_0x0071
            L_0x007d:
                r5 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x007d }
                throw r5
            L_0x0080:
                java.util.concurrent.ExecutorService r5 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.z
                com.mbridge.msdk.thrid.okhttp.internal.http2.g$l$c r6 = new com.mbridge.msdk.thrid.okhttp.internal.http2.g$l$c
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.g.this
                java.lang.String r0 = r0.d
                java.lang.Object[] r0 = new java.lang.Object[]{r0}
                java.lang.String r1 = "OkHttp %s settings"
                r6.<init>(r1, r0)
                r5.execute(r6)
                return
            L_0x0097:
                monitor-exit(r1)     // Catch:{ all -> 0x001a }
                throw r5     // Catch:{ all -> 0x0065 }
            L_0x0099:
                monitor-exit(r0)     // Catch:{ all -> 0x0065 }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.l.b(boolean, com.mbridge.msdk.thrid.okhttp.internal.http2.m):void");
        }

        public void a(int i, b bVar) {
            if (g.this.b(i)) {
                g.this.a(i, bVar);
                return;
            }
            i c2 = g.this.c(i);
            if (c2 != null) {
                c2.d(bVar);
            }
        }

        public void a(boolean z, m mVar) {
            try {
                g.this.h.execute(new b("OkHttp %s ACK Settings", new Object[]{g.this.d}, z, mVar));
            } catch (RejectedExecutionException unused) {
            }
        }

        public void a(boolean z, int i, int i2) {
            if (z) {
                synchronized (g.this) {
                    if (i == 1) {
                        try {
                            g.c(g.this);
                        } catch (Throwable th) {
                            throw th;
                        }
                    } else if (i == 2) {
                        g.h(g.this);
                    } else if (i == 3) {
                        g.i(g.this);
                        g.this.notifyAll();
                    }
                }
                return;
            }
            try {
                g.this.h.execute(new k(true, i, i2));
            } catch (RejectedExecutionException unused) {
            }
        }

        public void a(int i, b bVar, com.mbridge.msdk.thrid.okio.f fVar) {
            i[] iVarArr;
            fVar.e();
            synchronized (g.this) {
                iVarArr = (i[]) g.this.c.values().toArray(new i[g.this.c.size()]);
                boolean unused = g.this.g = true;
            }
            for (i iVar : iVarArr) {
                if (iVar.c() > i && iVar.f()) {
                    iVar.d(b.REFUSED_STREAM);
                    g.this.c(iVar.c());
                }
            }
        }

        public void a(int i, long j) {
            if (i == 0) {
                synchronized (g.this) {
                    g gVar = g.this;
                    gVar.s += j;
                    gVar.notifyAll();
                }
                return;
            }
            i a2 = g.this.a(i);
            if (a2 != null) {
                synchronized (a2) {
                    a2.a(j);
                }
            }
        }

        public void a(int i, int i2, List<c> list) {
            g.this.a(i2, list);
        }
    }

    public g(h hVar) {
        h hVar2 = hVar;
        m mVar = new m();
        this.u = mVar;
        this.y = new LinkedHashSet();
        this.j = hVar2.f;
        boolean z2 = hVar2.g;
        this.a = z2;
        this.f5941b = hVar2.e;
        int i2 = z2 ? 1 : 2;
        this.f = i2;
        if (z2) {
            this.f = i2 + 2;
        }
        if (z2) {
            this.t.a(7, 16777216);
        }
        String str = hVar2.f5949b;
        this.d = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp %s Writer", str), false));
        this.h = scheduledThreadPoolExecutor;
        if (hVar2.h != 0) {
            i iVar = new i();
            long j2 = (long) hVar2.h;
            scheduledThreadPoolExecutor.scheduleAtFixedRate(iVar, j2, j2, TimeUnit.MILLISECONDS);
        }
        this.i = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a(com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp %s Push Observer", str), true));
        mVar.a(7, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        mVar.a(5, 16384);
        this.s = (long) mVar.c();
        this.v = hVar2.a;
        this.w = new j(hVar2.d, z2);
        this.x = new l(new h(hVar2.c, z2));
    }

    public static /* synthetic */ long c(g gVar) {
        long j2 = gVar.l;
        gVar.l = 1 + j2;
        return j2;
    }

    public static /* synthetic */ long e(g gVar) {
        long j2 = gVar.k;
        gVar.k = 1 + j2;
        return j2;
    }

    public static /* synthetic */ long h(g gVar) {
        long j2 = gVar.n;
        gVar.n = 1 + j2;
        return j2;
    }

    public static /* synthetic */ long i(g gVar) {
        long j2 = gVar.p;
        gVar.p = 1 + j2;
        return j2;
    }

    public boolean b(int i2) {
        return i2 != 0 && (i2 & 1) == 0;
    }

    public void close() throws IOException {
        a(b.NO_ERROR, b.CANCEL);
    }

    public void flush() throws IOException {
        this.w.flush();
    }

    public synchronized int k() {
        return this.u.b(Integer.MAX_VALUE);
    }

    public void l() {
        synchronized (this) {
            try {
                long j2 = this.n;
                long j3 = this.m;
                if (j2 >= j3) {
                    this.m = j3 + 1;
                    this.q = System.nanoTime() + C.NANOS_PER_SECOND;
                    try {
                        this.h.execute(new c("OkHttp %s ping", this.d));
                    } catch (RejectedExecutionException unused) {
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void m() throws IOException {
        a(true);
    }

    /* access modifiers changed from: private */
    public void h() {
        try {
            b bVar = b.PROTOCOL_ERROR;
            a(bVar, bVar);
        } catch (IOException unused) {
        }
    }

    public synchronized i c(int i2) {
        i remove;
        remove = this.c.remove(Integer.valueOf(i2));
        notifyAll();
        return remove;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001b, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean f(long r7) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.g     // Catch:{ all -> 0x0018 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r6)
            return r1
        L_0x0008:
            long r2 = r6.n     // Catch:{ all -> 0x0018 }
            long r4 = r6.m     // Catch:{ all -> 0x0018 }
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x001a
            long r2 = r6.q     // Catch:{ all -> 0x0018 }
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 < 0) goto L_0x001a
            monitor-exit(r6)
            return r1
        L_0x0018:
            r7 = move-exception
            goto L_0x001d
        L_0x001a:
            monitor-exit(r6)
            r7 = 1
            return r7
        L_0x001d:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.f(long):boolean");
    }

    public synchronized void g(long j2) {
        long j3 = this.r + j2;
        this.r = j3;
        if (j3 >= ((long) (this.t.c() / 2))) {
            a(0, this.r);
            this.r = 0;
        }
    }

    public synchronized i a(int i2) {
        return this.c.get(Integer.valueOf(i2));
    }

    public void b(int i2, b bVar) throws IOException {
        this.w.a(i2, bVar);
    }

    public static class h {
        Socket a;

        /* renamed from: b  reason: collision with root package name */
        String f5949b;
        com.mbridge.msdk.thrid.okio.e c;
        com.mbridge.msdk.thrid.okio.d d;
        j e = j.a;
        l f = l.a;
        boolean g;
        int h;

        public h(boolean z) {
            this.g = z;
        }

        public h a(Socket socket, String str, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
            this.a = socket;
            this.f5949b = str;
            this.c = eVar;
            this.d = dVar;
            return this;
        }

        public h a(j jVar) {
            this.e = jVar;
            return this;
        }

        public h a(int i) {
            this.h = i;
            return this;
        }

        public g a() {
            return new g(this);
        }
    }

    public i a(List<c> list, boolean z2) throws IOException {
        return a(0, list, z2);
    }

    public void b(int i2, List<c> list, boolean z2) {
        try {
            a((com.mbridge.msdk.thrid.okhttp.internal.b) new e("OkHttp %s Push Headers[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, list, z2));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void c(int i2, b bVar) {
        try {
            this.h.execute(new a("OkHttp %s stream %d", new Object[]{this.d, Integer.valueOf(i2)}, i2, bVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0044 A[Catch:{ all -> 0x0013, all -> 0x0056 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.thrid.okhttp.internal.http2.i a(int r11, java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c> r12, boolean r13) throws java.io.IOException {
        /*
            r10 = this;
            r6 = r13 ^ 1
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r7 = r10.w
            monitor-enter(r7)
            monitor-enter(r10)     // Catch:{ all -> 0x0056 }
            int r0 = r10.f     // Catch:{ all -> 0x0013 }
            r1 = 1073741823(0x3fffffff, float:1.9999999)
            if (r0 <= r1) goto L_0x0015
            com.mbridge.msdk.thrid.okhttp.internal.http2.b r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM     // Catch:{ all -> 0x0013 }
            r10.a((com.mbridge.msdk.thrid.okhttp.internal.http2.b) r0)     // Catch:{ all -> 0x0013 }
            goto L_0x0015
        L_0x0013:
            r11 = move-exception
            goto L_0x0078
        L_0x0015:
            boolean r0 = r10.g     // Catch:{ all -> 0x0013 }
            if (r0 != 0) goto L_0x0072
            int r8 = r10.f     // Catch:{ all -> 0x0013 }
            int r0 = r8 + 2
            r10.f = r0     // Catch:{ all -> 0x0013 }
            com.mbridge.msdk.thrid.okhttp.internal.http2.i r9 = new com.mbridge.msdk.thrid.okhttp.internal.http2.i     // Catch:{ all -> 0x0013 }
            r5 = 0
            r4 = 0
            r0 = r9
            r1 = r8
            r2 = r10
            r3 = r6
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0013 }
            if (r13 == 0) goto L_0x003d
            long r0 = r10.s     // Catch:{ all -> 0x0013 }
            r2 = 0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x003d
            long r0 = r9.f5958b     // Catch:{ all -> 0x0013 }
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L_0x003b
            goto L_0x003d
        L_0x003b:
            r13 = 0
            goto L_0x003e
        L_0x003d:
            r13 = 1
        L_0x003e:
            boolean r0 = r9.g()     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x004d
            java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r0 = r10.c     // Catch:{ all -> 0x0013 }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x0013 }
            r0.put(r1, r9)     // Catch:{ all -> 0x0013 }
        L_0x004d:
            monitor-exit(r10)     // Catch:{ all -> 0x0013 }
            if (r11 != 0) goto L_0x0058
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r0 = r10.w     // Catch:{ all -> 0x0056 }
            r0.a((boolean) r6, (int) r8, (int) r11, (java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c>) r12)     // Catch:{ all -> 0x0056 }
            goto L_0x0061
        L_0x0056:
            r11 = move-exception
            goto L_0x007a
        L_0x0058:
            boolean r0 = r10.a     // Catch:{ all -> 0x0056 }
            if (r0 != 0) goto L_0x006a
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r0 = r10.w     // Catch:{ all -> 0x0056 }
            r0.a((int) r11, (int) r8, (java.util.List<com.mbridge.msdk.thrid.okhttp.internal.http2.c>) r12)     // Catch:{ all -> 0x0056 }
        L_0x0061:
            monitor-exit(r7)     // Catch:{ all -> 0x0056 }
            if (r13 == 0) goto L_0x0069
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r11 = r10.w
            r11.flush()
        L_0x0069:
            return r9
        L_0x006a:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException     // Catch:{ all -> 0x0056 }
            java.lang.String r12 = "client streams shouldn't have associated stream IDs"
            r11.<init>(r12)     // Catch:{ all -> 0x0056 }
            throw r11     // Catch:{ all -> 0x0056 }
        L_0x0072:
            com.mbridge.msdk.thrid.okhttp.internal.http2.a r11 = new com.mbridge.msdk.thrid.okhttp.internal.http2.a     // Catch:{ all -> 0x0013 }
            r11.<init>()     // Catch:{ all -> 0x0013 }
            throw r11     // Catch:{ all -> 0x0013 }
        L_0x0078:
            monitor-exit(r10)     // Catch:{ all -> 0x0013 }
            throw r11     // Catch:{ all -> 0x0056 }
        L_0x007a:
            monitor-exit(r7)     // Catch:{ all -> 0x0056 }
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.a(int, java.util.List, boolean):com.mbridge.msdk.thrid.okhttp.internal.http2.i");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:27|28|29) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.w.h());
        r6 = (long) r2;
        r8.s -= r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0064, code lost:
        throw new java.io.InterruptedIOException();
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0058 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r9, boolean r10, com.mbridge.msdk.thrid.okio.c r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto L_0x000d
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r12 = r8.w
            r12.a((boolean) r10, (int) r9, (com.mbridge.msdk.thrid.okio.c) r11, (int) r3)
            return
        L_0x000d:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0067
            monitor-enter(r8)
        L_0x0012:
            long r4 = r8.s     // Catch:{ InterruptedException -> 0x0058 }
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L_0x0032
            java.util.Map<java.lang.Integer, com.mbridge.msdk.thrid.okhttp.internal.http2.i> r2 = r8.c     // Catch:{ InterruptedException -> 0x0058 }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch:{ InterruptedException -> 0x0058 }
            boolean r2 = r2.containsKey(r4)     // Catch:{ InterruptedException -> 0x0058 }
            if (r2 == 0) goto L_0x002a
            r8.wait()     // Catch:{ InterruptedException -> 0x0058 }
            goto L_0x0012
        L_0x0028:
            r9 = move-exception
            goto L_0x0065
        L_0x002a:
            java.io.IOException r9 = new java.io.IOException     // Catch:{ InterruptedException -> 0x0058 }
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch:{ InterruptedException -> 0x0058 }
            throw r9     // Catch:{ InterruptedException -> 0x0058 }
        L_0x0032:
            long r4 = java.lang.Math.min(r12, r4)     // Catch:{ all -> 0x0028 }
            int r2 = (int) r4     // Catch:{ all -> 0x0028 }
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r4 = r8.w     // Catch:{ all -> 0x0028 }
            int r4 = r4.h()     // Catch:{ all -> 0x0028 }
            int r2 = java.lang.Math.min(r2, r4)     // Catch:{ all -> 0x0028 }
            long r4 = r8.s     // Catch:{ all -> 0x0028 }
            long r6 = (long) r2     // Catch:{ all -> 0x0028 }
            long r4 = r4 - r6
            r8.s = r4     // Catch:{ all -> 0x0028 }
            monitor-exit(r8)     // Catch:{ all -> 0x0028 }
            long r12 = r12 - r6
            com.mbridge.msdk.thrid.okhttp.internal.http2.j r4 = r8.w
            if (r10 == 0) goto L_0x0053
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L_0x0053
            r5 = 1
            goto L_0x0054
        L_0x0053:
            r5 = r3
        L_0x0054:
            r4.a((boolean) r5, (int) r9, (com.mbridge.msdk.thrid.okio.c) r11, (int) r2)
            goto L_0x000d
        L_0x0058:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0028 }
            r9.interrupt()     // Catch:{ all -> 0x0028 }
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch:{ all -> 0x0028 }
            r9.<init>()     // Catch:{ all -> 0x0028 }
            throw r9     // Catch:{ all -> 0x0028 }
        L_0x0065:
            monitor-exit(r8)     // Catch:{ all -> 0x0028 }
            throw r9
        L_0x0067:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.g.a(int, boolean, com.mbridge.msdk.thrid.okio.c, long):void");
    }

    public void a(int i2, long j2) {
        try {
            this.h.execute(new b("OkHttp Window Update %s stream %d", new Object[]{this.d, Integer.valueOf(i2)}, i2, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    public void a(boolean z2, int i2, int i3) {
        try {
            this.w.a(z2, i2, i3);
        } catch (IOException unused) {
            h();
        }
    }

    public void a(b bVar) throws IOException {
        synchronized (this.w) {
            synchronized (this) {
                if (!this.g) {
                    this.g = true;
                    int i2 = this.e;
                    this.w.a(i2, bVar, com.mbridge.msdk.thrid.okhttp.internal.c.a);
                }
            }
        }
    }

    public void a(b bVar, b bVar2) throws IOException {
        if (A || !Thread.holdsLock(this)) {
            i[] iVarArr = null;
            try {
                a(bVar);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
            synchronized (this) {
                try {
                    if (!this.c.isEmpty()) {
                        iVarArr = (i[]) this.c.values().toArray(new i[this.c.size()]);
                        this.c.clear();
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (iVarArr != null) {
                for (i a2 : iVarArr) {
                    try {
                        a2.a(bVar2);
                    } catch (IOException e3) {
                        if (e != null) {
                            e = e3;
                        }
                    }
                }
            }
            try {
                this.w.close();
            } catch (IOException e4) {
                if (e == null) {
                    e = e4;
                }
            }
            try {
                this.v.close();
            } catch (IOException e5) {
                e = e5;
            }
            this.h.shutdown();
            this.i.shutdown();
            if (e != null) {
                throw e;
            }
            return;
        }
        throw new AssertionError();
    }

    public void a(boolean z2) throws IOException {
        if (z2) {
            this.w.d();
            this.w.b(this.t);
            int c2 = this.t.c();
            if (c2 != 65535) {
                this.w.a(0, (long) (c2 - Settings.DEFAULT_INITIAL_WINDOW_SIZE));
            }
        }
        new Thread(this.x).start();
    }

    public void a(int i2, List<c> list) {
        synchronized (this) {
            try {
                if (this.y.contains(Integer.valueOf(i2))) {
                    c(i2, b.PROTOCOL_ERROR);
                    return;
                }
                this.y.add(Integer.valueOf(i2));
                try {
                    a((com.mbridge.msdk.thrid.okhttp.internal.b) new d("OkHttp %s Push Request[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, list));
                } catch (RejectedExecutionException unused) {
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void a(int i2, com.mbridge.msdk.thrid.okio.e eVar, int i3, boolean z2) throws IOException {
        com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
        long j2 = (long) i3;
        eVar.e(j2);
        eVar.b(cVar, j2);
        if (cVar.size() == j2) {
            a((com.mbridge.msdk.thrid.okhttp.internal.b) new f("OkHttp %s Push Data[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, cVar, i3, z2));
            return;
        }
        throw new IOException(cVar.size() + " != " + i3);
    }

    public void a(int i2, b bVar) {
        a((com.mbridge.msdk.thrid.okhttp.internal.b) new C0236g("OkHttp %s Push Reset[%s]", new Object[]{this.d, Integer.valueOf(i2)}, i2, bVar));
    }

    private synchronized void a(com.mbridge.msdk.thrid.okhttp.internal.b bVar) {
        if (!this.g) {
            this.i.execute(bVar);
        }
    }
}
