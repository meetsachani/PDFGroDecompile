package oOOO0O0O.o0OO0ooo;

/* renamed from: oOOO0O0O.o0OO0ooo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4008DxDJysLV5r implements Runnable {
    public final /* synthetic */ C4007BsUTWEAMAI o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C4008DxDJysLV5r(C4007BsUTWEAMAI bsUTWEAMAI, int i) {
        this.o0000OO0 = i;
        this.o0000OO = bsUTWEAMAI;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0078, code lost:
        if (r1 == false) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x007a, code lost:
        r0 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0082, code lost:
        if (r0.hasNext() == false) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0084, code lost:
        ((com.five_corp.ad.internal.cache.m) r0.next()).a(new oOOO0O0O.o0OO0o00.cWbN6pumKk(com.five_corp.ad.internal.n.LOCAL_CACHE_FILE_REQUEST_TO_LOAD_ALL_DATA_ALREADY_DELETED, (java.lang.String) null, (java.lang.Throwable) null));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0096, code lost:
        r0 = r5.o0000OO.eyd3OXAZgV;
        r1 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r0.o0000OO;
        r1.getClass();
        r0 = new java.io.File((java.io.File) r1.o0000OO, (java.lang.String) r0.o0000OOO).getAbsolutePath();
        r1 = r2.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ba, code lost:
        if (r1.hasNext() == false) goto L_0x00c6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00bc, code lost:
        ((com.five_corp.ad.internal.cache.m) r1.next()).a(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r5 = this;
            int r0 = r5.o0000OO0
            switch(r0) {
                case 0: goto L_0x00c9;
                case 1: goto L_0x0059;
                default: goto L_0x0005;
            }
        L_0x0005:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r0 = r5.o0000OO
            java.lang.Object r0 = r0.HISPj7KHQ7
            monitor-enter(r0)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r1 = r5.o0000OO     // Catch:{ all -> 0x0023 }
            java.util.ArrayList r2 = r1.R7N8DF4OVS     // Catch:{ all -> 0x0023 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0023 }
            r3.<init>()     // Catch:{ all -> 0x0023 }
            r1.R7N8DF4OVS = r3     // Catch:{ all -> 0x0023 }
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r1 = r5.o0000OO     // Catch:{ all -> 0x0023 }
            java.lang.ref.WeakReference r1 = r1.SJowARcXwM     // Catch:{ all -> 0x0023 }
            r3 = 0
            if (r1 == 0) goto L_0x0025
            java.lang.Object r1 = r1.get()     // Catch:{ all -> 0x0023 }
            oOOO0O0O.o0OOOO.HISPj7KHQ7 r1 = (oOOO0O0O.o0OOOO.C4019HISPj7KHQ7) r1     // Catch:{ all -> 0x0023 }
            goto L_0x0026
        L_0x0023:
            r1 = move-exception
            goto L_0x0057
        L_0x0025:
            r1 = r3
        L_0x0026:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            if (r1 == 0) goto L_0x002c
            r1.HISPj7KHQ7()
        L_0x002c:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r0 = r5.o0000OO
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r0.eyd3OXAZgV
            java.lang.Object r1 = r0.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r1 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r1
            java.lang.Object r0 = r0.o0000OOO
            java.lang.String r0 = (java.lang.String) r0
            r1.OooO0OO(r0)
            java.util.Iterator r0 = r2.iterator()
        L_0x003f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0056
            java.lang.Object r1 = r0.next()
            com.five_corp.ad.internal.cache.m r1 = (com.five_corp.ad.internal.cache.m) r1
            oOOO0O0O.o0OO0o00.cWbN6pumKk r2 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r4 = com.five_corp.ad.internal.n.LOCAL_CACHE_FILE_REQUEST_TO_LOAD_ALL_DATA_DELETED_FIRST
            r2.<init>(r4, r3, r3)
            r1.a((oOOO0O0O.o0OO0o00.cWbN6pumKk) r2)
            goto L_0x003f
        L_0x0056:
            return
        L_0x0057:
            monitor-exit(r0)     // Catch:{ all -> 0x0023 }
            throw r1
        L_0x0059:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r0 = r5.o0000OO
            java.lang.Object r0 = r0.HISPj7KHQ7
            monitor-enter(r0)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r1 = r5.o0000OO     // Catch:{ all -> 0x006c }
            java.util.ArrayList r2 = r1.R7N8DF4OVS     // Catch:{ all -> 0x006c }
            boolean r1 = r1.BsUTWEAMAI     // Catch:{ all -> 0x006c }
            boolean r3 = r2.isEmpty()     // Catch:{ all -> 0x006c }
            if (r3 == 0) goto L_0x006e
            monitor-exit(r0)     // Catch:{ all -> 0x006c }
            goto L_0x00c6
        L_0x006c:
            r1 = move-exception
            goto L_0x00c7
        L_0x006e:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r3 = r5.o0000OO     // Catch:{ all -> 0x006c }
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ all -> 0x006c }
            r4.<init>()     // Catch:{ all -> 0x006c }
            r3.R7N8DF4OVS = r4     // Catch:{ all -> 0x006c }
            monitor-exit(r0)     // Catch:{ all -> 0x006c }
            if (r1 == 0) goto L_0x0096
            java.util.Iterator r0 = r2.iterator()
        L_0x007e:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00c6
            java.lang.Object r1 = r0.next()
            com.five_corp.ad.internal.cache.m r1 = (com.five_corp.ad.internal.cache.m) r1
            oOOO0O0O.o0OO0o00.cWbN6pumKk r2 = new oOOO0O0O.o0OO0o00.cWbN6pumKk
            com.five_corp.ad.internal.n r3 = com.five_corp.ad.internal.n.LOCAL_CACHE_FILE_REQUEST_TO_LOAD_ALL_DATA_ALREADY_DELETED
            r4 = 0
            r2.<init>(r3, r4, r4)
            r1.a((oOOO0O0O.o0OO0o00.cWbN6pumKk) r2)
            goto L_0x007e
        L_0x0096:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r0 = r5.o0000OO
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r0.eyd3OXAZgV
            java.lang.Object r1 = r0.o0000OO
            com.moloco.sdk.acm.eventprocessing.Wja3o2vx62 r1 = (com.moloco.sdk.acm.eventprocessing.Wja3o2vx62) r1
            java.lang.Object r0 = r0.o0000OOO
            java.lang.String r0 = (java.lang.String) r0
            r1.getClass()
            java.io.File r3 = new java.io.File
            java.lang.Object r1 = r1.o0000OO
            java.io.File r1 = (java.io.File) r1
            r3.<init>(r1, r0)
            java.lang.String r0 = r3.getAbsolutePath()
            java.util.Iterator r1 = r2.iterator()
        L_0x00b6:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x00c6
            java.lang.Object r2 = r1.next()
            com.five_corp.ad.internal.cache.m r2 = (com.five_corp.ad.internal.cache.m) r2
            r2.a((java.lang.String) r0)
            goto L_0x00b6
        L_0x00c6:
            return
        L_0x00c7:
            monitor-exit(r0)     // Catch:{ all -> 0x006c }
            throw r1
        L_0x00c9:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r0 = r5.o0000OO
            java.lang.Object r0 = r0.HISPj7KHQ7
            monitor-enter(r0)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r1 = r5.o0000OO     // Catch:{ all -> 0x00eb }
            java.util.ArrayList r1 = r1.R7N8DF4OVS     // Catch:{ all -> 0x00eb }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x00eb }
            r2 = 1
            r1 = r1 ^ r2
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r3 = r5.o0000OO     // Catch:{ all -> 0x00eb }
            r3.DxDJysLV5r = r2     // Catch:{ all -> 0x00eb }
            monitor-exit(r0)     // Catch:{ all -> 0x00eb }
            if (r1 == 0) goto L_0x00ea
            android.os.Handler r0 = r3.Wja3o2vx62
            oOOO0O0O.o0OO0ooo.DxDJysLV5r r1 = new oOOO0O0O.o0OO0ooo.DxDJysLV5r
            r2 = 1
            r1.<init>(r3, r2)
            r0.post(r1)
        L_0x00ea:
            return
        L_0x00eb:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00eb }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0ooo.C4008DxDJysLV5r.run():void");
    }
}
