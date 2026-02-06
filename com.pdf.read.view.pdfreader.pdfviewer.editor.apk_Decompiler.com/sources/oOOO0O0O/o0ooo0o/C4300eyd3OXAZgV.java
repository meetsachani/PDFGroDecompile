package oOOO0O0O.o0OOo0o;

import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.drm.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOo0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4300eyd3OXAZgV extends Handler {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    private boolean isReleased;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C4300eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7, Looper looper) {
        super(looper);
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public final synchronized void HISPj7KHQ7() {
        removeCallbacksAndMessages((Object) null);
        this.isReleased = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.google.android.exoplayer2.drm.MediaDrmCallbackException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: com.google.android.exoplayer2.drm.MediaDrmCallbackException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: com.google.android.exoplayer2.drm.MediaDrmCallbackException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: byte[]} */
    /* JADX WARNING: type inference failed for: r1v7, types: [java.lang.Throwable, java.lang.Exception] */
    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* JADX WARNING: Multi-variable type inference failed */
    public final void handleMessage(android.os.Message r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r9.obj
            oOOO0O0O.o0OOo0o.DxDJysLV5r r0 = (oOOO0O0O.o0OOo0o.C4270DxDJysLV5r) r0
            r1 = 1
            int r2 = r9.what     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            if (r2 == 0) goto L_0x0027
            if (r2 != r1) goto L_0x0021
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r2 = r8.HISPj7KHQ7     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            oOOO0O0O.o0OOo0o.OooOo0o r3 = r2.Wja3o2vx62     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            java.util.UUID r2 = r2.eyd3OXAZgV     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            java.lang.Object r4 = r0.eyd3OXAZgV     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            oOOO0O0O.o0OOo0o.OooOOOo r4 = (oOOO0O0O.o0OOo0o.C4287OooOOOo) r4     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            oOOO0O0O.o0OOo0o.OooOo0O r3 = (oOOO0O0O.o0OOo0o.C4293OooOo0O) r3     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            byte[] r1 = r3.HISPj7KHQ7(r2, r4)     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            goto L_0x00cc
        L_0x001d:
            r1 = move-exception
            goto L_0x0037
        L_0x001f:
            r2 = move-exception
            goto L_0x0040
        L_0x0021:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            r2.<init>()     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            throw r2     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
        L_0x0027:
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r2 = r8.HISPj7KHQ7     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            oOOO0O0O.o0OOo0o.OooOo0o r2 = r2.Wja3o2vx62     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            java.lang.Object r3 = r0.eyd3OXAZgV     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            oOOO0O0O.o0OOo0o.OooOOo r3 = (oOOO0O0O.o0OOo0o.C4288OooOOo) r3     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            oOOO0O0O.o0OOo0o.OooOo0O r2 = (oOOO0O0O.o0OOo0o.C4293OooOo0O) r2     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            byte[] r1 = r2.eyd3OXAZgV(r3)     // Catch:{ MediaDrmCallbackException -> 0x001f, Exception -> 0x001d }
            goto L_0x00cc
        L_0x0037:
            java.lang.String r2 = "DefaultDrmSession"
            java.lang.String r3 = "Key/provisioning request produced an unexpected exception. Not retrying."
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.cWbN6pumKk(r2, r3, r1)
            goto L_0x00cc
        L_0x0040:
            java.lang.Object r3 = r9.obj
            oOOO0O0O.o0OOo0o.DxDJysLV5r r3 = (oOOO0O0O.o0OOo0o.C4270DxDJysLV5r) r3
            boolean r4 = r3.Wja3o2vx62
            if (r4 != 0) goto L_0x004a
            goto L_0x00cb
        L_0x004a:
            int r4 = r3.DxDJysLV5r
            int r4 = r4 + r1
            r3.DxDJysLV5r = r4
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r5 = r8.HISPj7KHQ7
            oOOO0O0O.o0Oo0Oo0.OooOo0O r5 = r5.loadErrorHandlingPolicy
            oOOO0O0O.o0Oo0Oo0.OooOOo0 r5 = (oOOO0O0O.o0Oo0Oo0.C4663OooOOo0) r5
            r6 = 3
            int r5 = r5.HISPj7KHQ7(r6)
            if (r4 <= r5) goto L_0x0060
            goto L_0x00cb
        L_0x0060:
            oOOO0O0O.o0Oo0.OooOO0 r4 = new oOOO0O0O.o0Oo0.OooOO0
            android.os.SystemClock.elapsedRealtime()
            android.os.SystemClock.elapsedRealtime()
            java.lang.Throwable r4 = r2.getCause()
            boolean r4 = r4 instanceof java.io.IOException
            if (r4 == 0) goto L_0x0077
            java.lang.Throwable r4 = r2.getCause()
            java.io.IOException r4 = (java.io.IOException) r4
            goto L_0x0080
        L_0x0077:
            com.google.android.exoplayer2.drm.DefaultDrmSession$UnexpectedDrmSessionException r4 = new com.google.android.exoplayer2.drm.DefaultDrmSession$UnexpectedDrmSessionException
            java.lang.Throwable r5 = r2.getCause()
            r4.<init>(r5)
        L_0x0080:
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r5 = r8.HISPj7KHQ7
            oOOO0O0O.o0Oo0Oo0.OooOo0O r5 = r5.loadErrorHandlingPolicy
            int r3 = r3.DxDJysLV5r
            oOOO0O0O.o0Oo0Oo0.OooOOo0 r5 = (oOOO0O0O.o0Oo0Oo0.C4663OooOOo0) r5
            r5.getClass()
            boolean r5 = r4 instanceof com.google.android.exoplayer2.ParserException
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 != 0) goto L_0x00b4
            boolean r5 = r4 instanceof java.io.FileNotFoundException
            if (r5 != 0) goto L_0x00b4
            boolean r5 = r4 instanceof com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException
            if (r5 != 0) goto L_0x00b4
            boolean r5 = r4 instanceof com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException
            if (r5 != 0) goto L_0x00b4
            boolean r4 = com.google.android.exoplayer2.upstream.DataSourceException.isCausedByPositionOutOfRange(r4)
            if (r4 == 0) goto L_0x00a9
            goto L_0x00b4
        L_0x00a9:
            int r3 = r3 - r1
            int r3 = r3 * 1000
            r1 = 5000(0x1388, float:7.006E-42)
            int r1 = java.lang.Math.min(r3, r1)
            long r3 = (long) r1
            goto L_0x00b5
        L_0x00b4:
            r3 = r6
        L_0x00b5:
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 != 0) goto L_0x00ba
            goto L_0x00cb
        L_0x00ba:
            monitor-enter(r8)
            boolean r1 = r8.isReleased     // Catch:{ all -> 0x00c8 }
            if (r1 != 0) goto L_0x00ca
            android.os.Message r9 = android.os.Message.obtain(r9)     // Catch:{ all -> 0x00c8 }
            r8.sendMessageDelayed(r9, r3)     // Catch:{ all -> 0x00c8 }
            monitor-exit(r8)     // Catch:{ all -> 0x00c8 }
            return
        L_0x00c8:
            r9 = move-exception
            goto L_0x00f6
        L_0x00ca:
            monitor-exit(r8)     // Catch:{ all -> 0x00c8 }
        L_0x00cb:
            r1 = r2
        L_0x00cc:
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r2 = r8.HISPj7KHQ7
            oOOO0O0O.o0Oo0Oo0.OooOo0O r2 = r2.loadErrorHandlingPolicy
            long r3 = r0.HISPj7KHQ7
            r2.getClass()
            monitor-enter(r8)
            boolean r2 = r8.isReleased     // Catch:{ all -> 0x00f0 }
            if (r2 != 0) goto L_0x00f2
            com.google.android.exoplayer2.drm.HISPj7KHQ7 r2 = r8.HISPj7KHQ7     // Catch:{ all -> 0x00f0 }
            oOOO0O0O.OooOO0.SJowARcXwM r2 = r2.DxDJysLV5r     // Catch:{ all -> 0x00f0 }
            int r9 = r9.what     // Catch:{ all -> 0x00f0 }
            java.lang.Object r0 = r0.eyd3OXAZgV     // Catch:{ all -> 0x00f0 }
            android.util.Pair r0 = android.util.Pair.create(r0, r1)     // Catch:{ all -> 0x00f0 }
            android.os.Message r9 = r2.obtainMessage(r9, r0)     // Catch:{ all -> 0x00f0 }
            r9.sendToTarget()     // Catch:{ all -> 0x00f0 }
            goto L_0x00f2
        L_0x00f0:
            r9 = move-exception
            goto L_0x00f4
        L_0x00f2:
            monitor-exit(r8)     // Catch:{ all -> 0x00f0 }
            return
        L_0x00f4:
            monitor-exit(r8)     // Catch:{ all -> 0x00f0 }
            throw r9
        L_0x00f6:
            monitor-exit(r8)     // Catch:{ all -> 0x00c8 }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0o.C4300eyd3OXAZgV.handleMessage(android.os.Message):void");
    }
}
