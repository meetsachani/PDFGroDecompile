package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.NetworkInfo;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.y;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class c implements Runnable {
    private static final Object t = new Object();
    private static final ThreadLocal<StringBuilder> u = new ThreadLocal<StringBuilder>() {
        /* renamed from: a */
        public StringBuilder initialValue() {
            return new StringBuilder("Picasso-");
        }
    };
    private static final AtomicInteger v = new AtomicInteger();
    private static final y w = new y() {
        public y.a a(w wVar, int i) throws IOException {
            throw new IllegalStateException("Unrecognized type of request: " + wVar);
        }

        public boolean a(w wVar) {
            return true;
        }
    };
    final int a = v.incrementAndGet();

    /* renamed from: b  reason: collision with root package name */
    final Picasso f6860b;
    final i c;
    final d d;
    final aa e;
    final String f;
    final w g;
    final int h;
    int i;
    final y j;
    a k;
    List<a> l;
    Bitmap m;
    Future<?> n;
    Picasso.d o;
    Exception p;
    int q;
    int r;
    Picasso.e s;

    public c(Picasso picasso, i iVar, d dVar, aa aaVar, a aVar, y yVar) {
        this.f6860b = picasso;
        this.c = iVar;
        this.d = dVar;
        this.e = aaVar;
        this.k = aVar;
        this.f = aVar.e();
        this.g = aVar.c();
        this.s = aVar.k();
        this.h = aVar.h();
        this.i = aVar.i();
        this.j = yVar;
        this.r = yVar.a();
    }

    private Picasso.e o() {
        Picasso.e eVar = Picasso.e.LOW;
        List<a> list = this.l;
        boolean z = list != null && !list.isEmpty();
        a aVar = this.k;
        if (aVar == null && !z) {
            return eVar;
        }
        if (aVar != null) {
            eVar = aVar.k();
        }
        if (z) {
            int size = this.l.size();
            for (int i2 = 0; i2 < size; i2++) {
                Picasso.e k2 = this.l.get(i2).k();
                if (k2.ordinal() > eVar.ordinal()) {
                    eVar = k2;
                }
            }
        }
        return eVar;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00cc A[Catch:{ all -> 0x00a7 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.Bitmap a() throws java.io.IOException {
        /*
            r6 = this;
            int r0 = r6.h
            boolean r0 = com.squareup.picasso.p.a(r0)
            if (r0 == 0) goto L_0x0031
            com.squareup.picasso.d r0 = r6.d
            java.lang.String r1 = r6.f
            android.graphics.Bitmap r0 = r0.a(r1)
            if (r0 == 0) goto L_0x0032
            com.squareup.picasso.aa r1 = r6.e
            r1.a()
            com.squareup.picasso.Picasso$d r1 = com.squareup.picasso.Picasso.d.MEMORY
            r6.o = r1
            com.squareup.picasso.Picasso r1 = r6.f6860b
            boolean r1 = r1.loggingEnabled
            if (r1 == 0) goto L_0x0030
            java.lang.String r1 = "Hunter"
            java.lang.String r2 = "decoded"
            com.squareup.picasso.w r3 = r6.g
            java.lang.String r3 = r3.a()
            java.lang.String r4 = "from cache"
            com.squareup.picasso.ag.a(r1, r2, r3, r4)
        L_0x0030:
            return r0
        L_0x0031:
            r0 = 0
        L_0x0032:
            com.squareup.picasso.w r1 = r6.g
            int r2 = r6.r
            if (r2 != 0) goto L_0x003d
            com.squareup.picasso.q r2 = com.squareup.picasso.q.OFFLINE
            int r2 = r2.d
            goto L_0x003f
        L_0x003d:
            int r2 = r6.i
        L_0x003f:
            r1.c = r2
            com.squareup.picasso.y r2 = r6.j
            int r3 = r6.i
            com.squareup.picasso.y$a r1 = r2.a((com.squareup.picasso.w) r1, (int) r3)
            if (r1 == 0) goto L_0x0071
            com.squareup.picasso.Picasso$d r0 = r1.c()
            r6.o = r0
            int r0 = r1.d()
            r6.q = r0
            android.graphics.Bitmap r0 = r1.a()
            if (r0 != 0) goto L_0x0071
            java.io.InputStream r0 = r1.b()
            com.squareup.picasso.w r1 = r6.g     // Catch:{ all -> 0x006c }
            android.graphics.Bitmap r1 = a((java.io.InputStream) r0, (com.squareup.picasso.w) r1)     // Catch:{ all -> 0x006c }
            com.squareup.picasso.ag.a((java.io.InputStream) r0)
            r0 = r1
            goto L_0x0071
        L_0x006c:
            r1 = move-exception
            com.squareup.picasso.ag.a((java.io.InputStream) r0)
            throw r1
        L_0x0071:
            if (r0 == 0) goto L_0x00f4
            com.squareup.picasso.Picasso r1 = r6.f6860b
            boolean r1 = r1.loggingEnabled
            if (r1 == 0) goto L_0x0086
            java.lang.String r1 = "Hunter"
            java.lang.String r2 = "decoded"
            com.squareup.picasso.w r3 = r6.g
            java.lang.String r3 = r3.a()
            com.squareup.picasso.ag.a(r1, r2, r3)
        L_0x0086:
            com.squareup.picasso.aa r1 = r6.e
            r1.a((android.graphics.Bitmap) r0)
            com.squareup.picasso.w r1 = r6.g
            boolean r1 = r1.e()
            if (r1 != 0) goto L_0x0097
            int r1 = r6.q
            if (r1 == 0) goto L_0x00f4
        L_0x0097:
            java.lang.Object r1 = t
            monitor-enter(r1)
            com.squareup.picasso.w r2 = r6.g     // Catch:{ all -> 0x00a7 }
            boolean r2 = r2.f()     // Catch:{ all -> 0x00a7 }
            if (r2 != 0) goto L_0x00a9
            int r2 = r6.q     // Catch:{ all -> 0x00a7 }
            if (r2 == 0) goto L_0x00c4
            goto L_0x00a9
        L_0x00a7:
            r0 = move-exception
            goto L_0x00f2
        L_0x00a9:
            com.squareup.picasso.w r2 = r6.g     // Catch:{ all -> 0x00a7 }
            int r3 = r6.q     // Catch:{ all -> 0x00a7 }
            android.graphics.Bitmap r0 = a(r2, r0, r3)     // Catch:{ all -> 0x00a7 }
            com.squareup.picasso.Picasso r2 = r6.f6860b     // Catch:{ all -> 0x00a7 }
            boolean r2 = r2.loggingEnabled     // Catch:{ all -> 0x00a7 }
            if (r2 == 0) goto L_0x00c4
            java.lang.String r2 = "Hunter"
            java.lang.String r3 = "transformed"
            com.squareup.picasso.w r4 = r6.g     // Catch:{ all -> 0x00a7 }
            java.lang.String r4 = r4.a()     // Catch:{ all -> 0x00a7 }
            com.squareup.picasso.ag.a(r2, r3, r4)     // Catch:{ all -> 0x00a7 }
        L_0x00c4:
            com.squareup.picasso.w r2 = r6.g     // Catch:{ all -> 0x00a7 }
            boolean r2 = r2.g()     // Catch:{ all -> 0x00a7 }
            if (r2 == 0) goto L_0x00e9
            com.squareup.picasso.w r2 = r6.g     // Catch:{ all -> 0x00a7 }
            java.util.List<com.squareup.picasso.ae> r2 = r2.g     // Catch:{ all -> 0x00a7 }
            android.graphics.Bitmap r0 = a((java.util.List<com.squareup.picasso.ae>) r2, (android.graphics.Bitmap) r0)     // Catch:{ all -> 0x00a7 }
            com.squareup.picasso.Picasso r2 = r6.f6860b     // Catch:{ all -> 0x00a7 }
            boolean r2 = r2.loggingEnabled     // Catch:{ all -> 0x00a7 }
            if (r2 == 0) goto L_0x00e9
            java.lang.String r2 = "Hunter"
            java.lang.String r3 = "transformed"
            com.squareup.picasso.w r4 = r6.g     // Catch:{ all -> 0x00a7 }
            java.lang.String r4 = r4.a()     // Catch:{ all -> 0x00a7 }
            java.lang.String r5 = "from custom transformations"
            com.squareup.picasso.ag.a(r2, r3, r4, r5)     // Catch:{ all -> 0x00a7 }
        L_0x00e9:
            monitor-exit(r1)     // Catch:{ all -> 0x00a7 }
            if (r0 == 0) goto L_0x00f4
            com.squareup.picasso.aa r1 = r6.e
            r1.b((android.graphics.Bitmap) r0)
            goto L_0x00f4
        L_0x00f2:
            monitor-exit(r1)     // Catch:{ all -> 0x00a7 }
            throw r0
        L_0x00f4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.c.a():android.graphics.Bitmap");
    }

    public void b(a aVar) {
        boolean z;
        if (this.k == aVar) {
            this.k = null;
            z = true;
        } else {
            List<a> list = this.l;
            z = list != null ? list.remove(aVar) : false;
        }
        if (z && aVar.k() == this.s) {
            this.s = o();
        }
        if (this.f6860b.loggingEnabled) {
            ag.a("Hunter", "removed", aVar.f6854b.a(), ag.a(this, "from "));
        }
    }

    public boolean c() {
        Future<?> future = this.n;
        return future != null && future.isCancelled();
    }

    public boolean d() {
        return this.j.b();
    }

    public Bitmap e() {
        return this.m;
    }

    public String f() {
        return this.f;
    }

    public int g() {
        return this.h;
    }

    public w h() {
        return this.g;
    }

    public a i() {
        return this.k;
    }

    public Picasso j() {
        return this.f6860b;
    }

    public List<a> k() {
        return this.l;
    }

    public Exception l() {
        return this.p;
    }

    public Picasso.d m() {
        return this.o;
    }

    public Picasso.e n() {
        return this.s;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0068, code lost:
        if (r2 != 504) goto L_0x006a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r5 = this;
            java.lang.String r0 = "Picasso-Idle"
            com.squareup.picasso.w r1 = r5.g     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            a((com.squareup.picasso.w) r1)     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            com.squareup.picasso.Picasso r1 = r5.f6860b     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            boolean r1 = r1.loggingEnabled     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            if (r1 == 0) goto L_0x0025
            java.lang.String r1 = "Hunter"
            java.lang.String r2 = "executing"
            java.lang.String r3 = com.squareup.picasso.ag.a((com.squareup.picasso.c) r5)     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            com.squareup.picasso.ag.a(r1, r2, r3)     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            goto L_0x0025
        L_0x0019:
            r1 = move-exception
            goto L_0x0079
        L_0x001b:
            r1 = move-exception
            goto L_0x006a
        L_0x001d:
            r1 = move-exception
            goto L_0x0039
        L_0x001f:
            r1 = move-exception
            goto L_0x0058
        L_0x0021:
            r1 = move-exception
            goto L_0x0058
        L_0x0023:
            r1 = move-exception
            goto L_0x0060
        L_0x0025:
            android.graphics.Bitmap r1 = r5.a()     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            r5.m = r1     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            if (r1 != 0) goto L_0x0033
            com.squareup.picasso.i r1 = r5.c     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            r1.c((com.squareup.picasso.c) r5)     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            goto L_0x0071
        L_0x0033:
            com.squareup.picasso.i r1 = r5.c     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            r1.a((com.squareup.picasso.c) r5)     // Catch:{ b -> 0x0023, a -> 0x0021, IOException -> 0x001f, OutOfMemoryError -> 0x001d, Exception -> 0x001b }
            goto L_0x0071
        L_0x0039:
            java.io.StringWriter r2 = new java.io.StringWriter     // Catch:{ all -> 0x0019 }
            r2.<init>()     // Catch:{ all -> 0x0019 }
            com.squareup.picasso.aa r3 = r5.e     // Catch:{ all -> 0x0019 }
            com.squareup.picasso.ab r3 = r3.f()     // Catch:{ all -> 0x0019 }
            java.io.PrintWriter r4 = new java.io.PrintWriter     // Catch:{ all -> 0x0019 }
            r4.<init>(r2)     // Catch:{ all -> 0x0019 }
            r3.a(r4)     // Catch:{ all -> 0x0019 }
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ all -> 0x0019 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0019 }
            r3.<init>(r2, r1)     // Catch:{ all -> 0x0019 }
            r5.p = r3     // Catch:{ all -> 0x0019 }
            goto L_0x006c
        L_0x0058:
            r5.p = r1     // Catch:{ all -> 0x0019 }
            com.squareup.picasso.i r1 = r5.c     // Catch:{ all -> 0x0019 }
            r1.b((com.squareup.picasso.c) r5)     // Catch:{ all -> 0x0019 }
            goto L_0x0071
        L_0x0060:
            boolean r2 = r1.a     // Catch:{ all -> 0x0019 }
            if (r2 == 0) goto L_0x006a
            int r2 = r1.f6867b     // Catch:{ all -> 0x0019 }
            r3 = 504(0x1f8, float:7.06E-43)
            if (r2 == r3) goto L_0x006c
        L_0x006a:
            r5.p = r1     // Catch:{ all -> 0x0019 }
        L_0x006c:
            com.squareup.picasso.i r1 = r5.c     // Catch:{ all -> 0x0019 }
            r1.c((com.squareup.picasso.c) r5)     // Catch:{ all -> 0x0019 }
        L_0x0071:
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.setName(r0)
            return
        L_0x0079:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.setName(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.c.run():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x00ca  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Bitmap a(com.squareup.picasso.w r16, android.graphics.Bitmap r17, int r18) {
        /*
            r0 = r16
            r1 = r18
            int r2 = r17.getWidth()
            int r3 = r17.getHeight()
            boolean r4 = r0.l
            android.graphics.Matrix r10 = new android.graphics.Matrix
            r10.<init>()
            boolean r5 = r16.f()
            r6 = 0
            if (r5 == 0) goto L_0x00b2
            int r5 = r0.h
            int r7 = r0.i
            float r8 = r0.m
            r9 = 0
            int r9 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r9 == 0) goto L_0x0034
            boolean r9 = r0.p
            if (r9 == 0) goto L_0x0031
            float r9 = r0.n
            float r11 = r0.o
            r10.setRotate(r8, r9, r11)
            goto L_0x0034
        L_0x0031:
            r10.setRotate(r8)
        L_0x0034:
            boolean r8 = r0.j
            if (r8 == 0) goto L_0x0077
            float r0 = (float) r5
            float r8 = (float) r2
            float r9 = r0 / r8
            float r11 = (float) r7
            float r12 = (float) r3
            float r13 = r11 / r12
            int r14 = (r9 > r13 ? 1 : (r9 == r13 ? 0 : -1))
            if (r14 <= 0) goto L_0x0056
            float r13 = r13 / r9
            float r13 = r13 * r12
            double r12 = (double) r13
            double r12 = java.lang.Math.ceil(r12)
            int r0 = (int) r12
            int r8 = r3 - r0
            int r8 = r8 / 2
            float r12 = (float) r0
            float r13 = r11 / r12
            r11 = r9
            r9 = r2
            goto L_0x006a
        L_0x0056:
            float r9 = r9 / r13
            float r9 = r9 * r8
            double r8 = (double) r9
            double r8 = java.lang.Math.ceil(r8)
            int r8 = (int) r8
            int r9 = r2 - r8
            int r9 = r9 / 2
            float r11 = (float) r8
            float r0 = r0 / r11
            r11 = r0
            r0 = r3
            r15 = r8
            r8 = r6
            r6 = r9
            r9 = r15
        L_0x006a:
            boolean r2 = a((boolean) r4, (int) r2, (int) r3, (int) r5, (int) r7)
            if (r2 == 0) goto L_0x0073
            r10.preScale(r11, r13)
        L_0x0073:
            r7 = r8
            r8 = r9
            r9 = r0
            goto L_0x00b5
        L_0x0077:
            boolean r0 = r0.k
            if (r0 == 0) goto L_0x0091
            float r0 = (float) r5
            float r8 = (float) r2
            float r0 = r0 / r8
            float r8 = (float) r7
            float r9 = (float) r3
            float r8 = r8 / r9
            int r9 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r9 >= 0) goto L_0x0086
            goto L_0x0087
        L_0x0086:
            r0 = r8
        L_0x0087:
            boolean r4 = a((boolean) r4, (int) r2, (int) r3, (int) r5, (int) r7)
            if (r4 == 0) goto L_0x00b2
            r10.preScale(r0, r0)
            goto L_0x00b2
        L_0x0091:
            if (r5 != 0) goto L_0x0095
            if (r7 == 0) goto L_0x00b2
        L_0x0095:
            if (r5 != r2) goto L_0x0099
            if (r7 == r3) goto L_0x00b2
        L_0x0099:
            if (r5 == 0) goto L_0x009e
            float r0 = (float) r5
            float r8 = (float) r2
            goto L_0x00a0
        L_0x009e:
            float r0 = (float) r7
            float r8 = (float) r3
        L_0x00a0:
            float r0 = r0 / r8
            if (r7 == 0) goto L_0x00a6
            float r8 = (float) r7
            float r9 = (float) r3
            goto L_0x00a8
        L_0x00a6:
            float r8 = (float) r5
            float r9 = (float) r2
        L_0x00a8:
            float r8 = r8 / r9
            boolean r4 = a((boolean) r4, (int) r2, (int) r3, (int) r5, (int) r7)
            if (r4 == 0) goto L_0x00b2
            r10.preScale(r0, r8)
        L_0x00b2:
            r8 = r2
            r9 = r3
            r7 = r6
        L_0x00b5:
            if (r1 == 0) goto L_0x00bb
            float r0 = (float) r1
            r10.preRotate(r0)
        L_0x00bb:
            r11 = 1
            r5 = r17
            android.graphics.Bitmap r0 = android.graphics.Bitmap.createBitmap(r5, r6, r7, r8, r9, r10, r11)
            r1 = r17
            if (r0 == r1) goto L_0x00ca
            r17.recycle()
            goto L_0x00cb
        L_0x00ca:
            r0 = r1
        L_0x00cb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.c.a(com.squareup.picasso.w, android.graphics.Bitmap, int):android.graphics.Bitmap");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000f, code lost:
        r0 = r2.n;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean b() {
        /*
            r2 = this;
            com.squareup.picasso.a r0 = r2.k
            r1 = 0
            if (r0 != 0) goto L_0x001a
            java.util.List<com.squareup.picasso.a> r0 = r2.l
            if (r0 == 0) goto L_0x000f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x001a
        L_0x000f:
            java.util.concurrent.Future<?> r0 = r2.n
            if (r0 == 0) goto L_0x001a
            boolean r0 = r0.cancel(r1)
            if (r0 == 0) goto L_0x001a
            r1 = 1
        L_0x001a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.picasso.c.b():boolean");
    }

    public static Bitmap a(InputStream inputStream, w wVar) throws IOException {
        n nVar = new n(inputStream);
        long a2 = nVar.a(65536);
        BitmapFactory.Options c2 = y.c(wVar);
        boolean a3 = y.a(c2);
        boolean c3 = ag.c((InputStream) nVar);
        nVar.a(a2);
        if (c3) {
            byte[] b2 = ag.b((InputStream) nVar);
            if (a3) {
                BitmapFactory.decodeByteArray(b2, 0, b2.length, c2);
                y.a(wVar.h, wVar.i, c2, wVar);
            }
            return BitmapFactory.decodeByteArray(b2, 0, b2.length, c2);
        }
        if (a3) {
            BitmapFactory.decodeStream(nVar, (Rect) null, c2);
            y.a(wVar.h, wVar.i, c2, wVar);
            nVar.a(a2);
        }
        Bitmap decodeStream = BitmapFactory.decodeStream(nVar, (Rect) null, c2);
        if (decodeStream != null) {
            return decodeStream;
        }
        throw new IOException("Failed to decode stream.");
    }

    public static Bitmap a(List<ae> list, Bitmap bitmap) {
        int size = list.size();
        int i2 = 0;
        while (i2 < size) {
            final ae aeVar = list.get(i2);
            try {
                Bitmap a2 = aeVar.a(bitmap);
                if (a2 == null) {
                    final StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("Transformation ");
                    OooOO0O.append(aeVar.a());
                    OooOO0O.append(" returned null after ");
                    OooOO0O.append(i2);
                    OooOO0O.append(" previous transformation(s).\n\nTransformation list:\n");
                    for (ae a3 : list) {
                        OooOO0O.append(a3.a());
                        OooOO0O.append(10);
                    }
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            throw new NullPointerException(OooOO0O.toString());
                        }
                    });
                    return null;
                } else if (a2 == bitmap && bitmap.isRecycled()) {
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            throw new IllegalStateException("Transformation " + aeVar.a() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                } else if (a2 == bitmap || bitmap.isRecycled()) {
                    i2++;
                    bitmap = a2;
                } else {
                    Picasso.HANDLER.post(new Runnable() {
                        public void run() {
                            throw new IllegalStateException("Transformation " + aeVar.a() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
            } catch (RuntimeException e2) {
                Picasso.HANDLER.post(new Runnable() {
                    public void run() {
                        throw new RuntimeException("Transformation " + aeVar.a() + " crashed with exception.", e2);
                    }
                });
                return null;
            }
        }
        return bitmap;
    }

    public static c a(Picasso picasso, i iVar, d dVar, aa aaVar, a aVar) {
        w c2 = aVar.c();
        List<y> requestHandlers = picasso.getRequestHandlers();
        int size = requestHandlers.size();
        for (int i2 = 0; i2 < size; i2++) {
            y yVar = requestHandlers.get(i2);
            if (yVar.a(c2)) {
                return new c(picasso, iVar, dVar, aaVar, aVar, yVar);
            }
        }
        return new c(picasso, iVar, dVar, aaVar, aVar, w);
    }

    public void a(a aVar) {
        String str;
        String str2;
        boolean z = this.f6860b.loggingEnabled;
        w wVar = aVar.f6854b;
        if (this.k == null) {
            this.k = aVar;
            if (z) {
                List<a> list = this.l;
                if (list == null || list.isEmpty()) {
                    str = wVar.a();
                    str2 = "to empty hunter";
                } else {
                    str = wVar.a();
                    str2 = ag.a(this, "to ");
                }
                ag.a("Hunter", "joined", str, str2);
                return;
            }
            return;
        }
        if (this.l == null) {
            this.l = new ArrayList(3);
        }
        this.l.add(aVar);
        if (z) {
            ag.a("Hunter", "joined", wVar.a(), ag.a(this, "to "));
        }
        Picasso.e k2 = aVar.k();
        if (k2.ordinal() > this.s.ordinal()) {
            this.s = k2;
        }
    }

    public static void a(w wVar) {
        String c2 = wVar.c();
        StringBuilder sb = u.get();
        sb.ensureCapacity(c2.length() + 8);
        sb.replace(8, sb.length(), c2);
        Thread.currentThread().setName(sb.toString());
    }

    private static boolean a(boolean z, int i2, int i3, int i4, int i5) {
        return !z || i2 > i4 || i3 > i5;
    }

    public boolean a(boolean z, NetworkInfo networkInfo) {
        int i2 = this.r;
        if (i2 <= 0) {
            return false;
        }
        this.r = i2 - 1;
        return this.j.a(z, networkInfo);
    }
}
