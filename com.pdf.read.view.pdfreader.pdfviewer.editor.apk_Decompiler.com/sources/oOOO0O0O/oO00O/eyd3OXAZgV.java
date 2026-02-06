package oOOO0O0O.oo00o;

import android.os.Handler;
import android.os.Looper;

public final class eyd3OXAZgV extends Handler {
    public final /* synthetic */ R7N8DF4OVS HISPj7KHQ7;
    private boolean isReleased;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs, Looper looper) {
        super(looper);
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    public final synchronized void HISPj7KHQ7() {
        removeCallbacksAndMessages((Object) null);
        this.isReleased = true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: androidx.media3.exoplayer.drm.MediaDrmCallbackException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: androidx.media3.exoplayer.drm.MediaDrmCallbackException} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: androidx.media3.exoplayer.drm.MediaDrmCallbackException} */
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
            oOOO0O0O.oo00o.DxDJysLV5r r0 = (oOOO0O0O.oo00o.DxDJysLV5r) r0
            r1 = 1
            int r2 = r9.what     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            if (r2 == r1) goto L_0x002e
            r3 = 2
            if (r2 != r3) goto L_0x0028
            oOOO0O0O.oo00o.R7N8DF4OVS r2 = r8.HISPj7KHQ7     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.OooOoO r2 = r2.callback     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.R7N8DF4OVS r3 = r8.HISPj7KHQ7     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            java.util.UUID r3 = r3.uuid     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            java.lang.Object r4 = r0.eyd3OXAZgV     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.OooOOo r4 = (oOOO0O0O.oo00o.C3526OooOOo) r4     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.OooOoO0 r2 = (oOOO0O0O.oo00o.C3533OooOoO0) r2     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            byte[] r1 = r2.HISPj7KHQ7(r3, r4)     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            goto L_0x00da
        L_0x0024:
            r1 = move-exception
            goto L_0x0045
        L_0x0026:
            r2 = move-exception
            goto L_0x004e
        L_0x0028:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            r2.<init>()     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            throw r2     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
        L_0x002e:
            oOOO0O0O.oo00o.R7N8DF4OVS r2 = r8.HISPj7KHQ7     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.OooOoO r2 = r2.callback     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.R7N8DF4OVS r3 = r8.HISPj7KHQ7     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            java.util.UUID unused = r3.uuid     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            java.lang.Object r3 = r0.eyd3OXAZgV     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.OooOo00 r3 = (oOOO0O0O.oo00o.OooOo00) r3     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            oOOO0O0O.oo00o.OooOoO0 r2 = (oOOO0O0O.oo00o.C3533OooOoO0) r2     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            byte[] r1 = r2.eyd3OXAZgV(r3)     // Catch:{ MediaDrmCallbackException -> 0x0026, Exception -> 0x0024 }
            goto L_0x00da
        L_0x0045:
            java.lang.String r2 = "DefaultDrmSession"
            java.lang.String r3 = "Key/provisioning request produced an unexpected exception. Not retrying."
            oOOO0O0O.o00O00O.OooO.cWbN6pumKk(r2, r3, r1)
            goto L_0x00da
        L_0x004e:
            java.lang.Object r3 = r9.obj
            oOOO0O0O.oo00o.DxDJysLV5r r3 = (oOOO0O0O.oo00o.DxDJysLV5r) r3
            boolean r4 = r3.Wja3o2vx62
            if (r4 != 0) goto L_0x0058
            goto L_0x00d9
        L_0x0058:
            int r4 = r3.DxDJysLV5r
            int r4 = r4 + r1
            r3.DxDJysLV5r = r4
            oOOO0O0O.oo00o.R7N8DF4OVS r5 = r8.HISPj7KHQ7
            oOOO0O0O.o00O0Oo0.OooO0Oo r5 = r5.loadErrorHandlingPolicy
            oOOO0O0O.o00O0Oo0.OooO0OO r5 = (oOOO0O0O.o00O0Oo0.C2151OooO0OO) r5
            r6 = 3
            int r5 = r5.HISPj7KHQ7(r6)
            if (r4 <= r5) goto L_0x006e
            goto L_0x00d9
        L_0x006e:
            oOOO0O0O.o00O0OO0.OooOOOO r4 = new oOOO0O0O.o00O0OO0.OooOOOO
            android.os.SystemClock.elapsedRealtime()
            android.os.SystemClock.elapsedRealtime()
            java.lang.Throwable r4 = r2.getCause()
            boolean r4 = r4 instanceof java.io.IOException
            if (r4 == 0) goto L_0x0085
            java.lang.Throwable r4 = r2.getCause()
            java.io.IOException r4 = (java.io.IOException) r4
            goto L_0x008e
        L_0x0085:
            androidx.media3.exoplayer.drm.DefaultDrmSession$UnexpectedDrmSessionException r4 = new androidx.media3.exoplayer.drm.DefaultDrmSession$UnexpectedDrmSessionException
            java.lang.Throwable r5 = r2.getCause()
            r4.<init>(r5)
        L_0x008e:
            oOOO0O0O.oo00o.R7N8DF4OVS r5 = r8.HISPj7KHQ7
            oOOO0O0O.o00O0Oo0.OooO0Oo r5 = r5.loadErrorHandlingPolicy
            int r3 = r3.DxDJysLV5r
            oOOO0O0O.o00O0Oo0.OooO0OO r5 = (oOOO0O0O.o00O0Oo0.C2151OooO0OO) r5
            r5.getClass()
            boolean r5 = r4 instanceof androidx.media3.common.ParserException
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r5 != 0) goto L_0x00c2
            boolean r5 = r4 instanceof java.io.FileNotFoundException
            if (r5 != 0) goto L_0x00c2
            boolean r5 = r4 instanceof androidx.media3.datasource.HttpDataSource$CleartextNotPermittedException
            if (r5 != 0) goto L_0x00c2
            boolean r5 = r4 instanceof androidx.media3.exoplayer.upstream.Loader$UnexpectedLoaderException
            if (r5 != 0) goto L_0x00c2
            boolean r4 = androidx.media3.datasource.DataSourceException.isCausedByPositionOutOfRange(r4)
            if (r4 == 0) goto L_0x00b7
            goto L_0x00c2
        L_0x00b7:
            int r3 = r3 - r1
            int r3 = r3 * 1000
            r1 = 5000(0x1388, float:7.006E-42)
            int r1 = java.lang.Math.min(r3, r1)
            long r3 = (long) r1
            goto L_0x00c3
        L_0x00c2:
            r3 = r6
        L_0x00c3:
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 != 0) goto L_0x00c8
            goto L_0x00d9
        L_0x00c8:
            monitor-enter(r8)
            boolean r1 = r8.isReleased     // Catch:{ all -> 0x00d6 }
            if (r1 != 0) goto L_0x00d8
            android.os.Message r9 = android.os.Message.obtain(r9)     // Catch:{ all -> 0x00d6 }
            r8.sendMessageDelayed(r9, r3)     // Catch:{ all -> 0x00d6 }
            monitor-exit(r8)     // Catch:{ all -> 0x00d6 }
            return
        L_0x00d6:
            r9 = move-exception
            goto L_0x0106
        L_0x00d8:
            monitor-exit(r8)     // Catch:{ all -> 0x00d6 }
        L_0x00d9:
            r1 = r2
        L_0x00da:
            oOOO0O0O.oo00o.R7N8DF4OVS r2 = r8.HISPj7KHQ7
            oOOO0O0O.o00O0Oo0.OooO0Oo r2 = r2.loadErrorHandlingPolicy
            long r3 = r0.HISPj7KHQ7
            r2.getClass()
            monitor-enter(r8)
            boolean r2 = r8.isReleased     // Catch:{ all -> 0x0100 }
            if (r2 != 0) goto L_0x0102
            oOOO0O0O.oo00o.R7N8DF4OVS r2 = r8.HISPj7KHQ7     // Catch:{ all -> 0x0100 }
            oOOO0O0O.oo00o.BsUTWEAMAI r2 = r2.responseHandler     // Catch:{ all -> 0x0100 }
            int r9 = r9.what     // Catch:{ all -> 0x0100 }
            java.lang.Object r0 = r0.eyd3OXAZgV     // Catch:{ all -> 0x0100 }
            android.util.Pair r0 = android.util.Pair.create(r0, r1)     // Catch:{ all -> 0x0100 }
            android.os.Message r9 = r2.obtainMessage(r9, r0)     // Catch:{ all -> 0x0100 }
            r9.sendToTarget()     // Catch:{ all -> 0x0100 }
            goto L_0x0102
        L_0x0100:
            r9 = move-exception
            goto L_0x0104
        L_0x0102:
            monitor-exit(r8)     // Catch:{ all -> 0x0100 }
            return
        L_0x0104:
            monitor-exit(r8)     // Catch:{ all -> 0x0100 }
            throw r9
        L_0x0106:
            monitor-exit(r8)     // Catch:{ all -> 0x00d6 }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo00o.eyd3OXAZgV.handleMessage(android.os.Message):void");
    }
}
