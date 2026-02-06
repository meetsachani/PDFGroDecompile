package androidx.compose.ui.text.font;

import oOOO0O0O.o000.DxDJysLV5r;
import oOOO0O0O.o0000oOO.C1332Wja3o2vx62;
import oOOO0O0O.o0000oOO.C1333eyd3OXAZgV;

public final class HISPj7KHQ7 {
    private final Object PermanentFailure = null;
    private final DxDJysLV5r cacheLock = new Object();
    private final C1333eyd3OXAZgV permanentCache = new C1333eyd3OXAZgV();
    private final C1332Wja3o2vx62 resultCache = new C1332Wja3o2vx62();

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
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    public final java.lang.Object HISPj7KHQ7(oOOO0O0O.o0000oOo.C1347OooOO0O r6, boolean r7, kotlin.jvm.functions.Function1 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = (androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r0 = new androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            r0.<init>(r5, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            boolean r7 = r0.Z$0
            java.lang.Object r6 = r0.L$1
            oOOO0O0O.o0000oOo.BsUTWEAMAI r6 = (oOOO0O0O.o0000oOo.C1334BsUTWEAMAI) r6
            java.lang.Object r8 = r0.L$0
            androidx.compose.ui.text.font.HISPj7KHQ7 r8 = (androidx.compose.ui.text.font.HISPj7KHQ7) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x007d
        L_0x0031:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0039:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.o0000oOo.BsUTWEAMAI r9 = new oOOO0O0O.o0000oOo.BsUTWEAMAI
            oOOO0O0O.o0000oOo.HISPj7KHQ7 r6 = (oOOO0O0O.o0000oOo.C1336HISPj7KHQ7) r6
            java.lang.Object r6 = r6.HISPj7KHQ7()
            r9.<init>(r6)
            oOOO0O0O.o000.DxDJysLV5r r6 = r5.cacheLock
            monitor-enter(r6)
            oOOO0O0O.o0000oOO.Wja3o2vx62 r2 = r5.resultCache     // Catch:{ all -> 0x005d }
            java.lang.Object r2 = r2.HISPj7KHQ7(r9)     // Catch:{ all -> 0x005d }
            oOOO0O0O.o0000oOo.DxDJysLV5r r2 = (oOOO0O0O.o0000oOo.C1335DxDJysLV5r) r2     // Catch:{ all -> 0x005d }
            if (r2 != 0) goto L_0x005f
            oOOO0O0O.o0000oOO.eyd3OXAZgV r2 = r5.permanentCache     // Catch:{ all -> 0x005d }
            java.lang.Object r2 = r2.HISPj7KHQ7(r9)     // Catch:{ all -> 0x005d }
            oOOO0O0O.o0000oOo.DxDJysLV5r r2 = (oOOO0O0O.o0000oOo.C1335DxDJysLV5r) r2     // Catch:{ all -> 0x005d }
            goto L_0x005f
        L_0x005d:
            r7 = move-exception
            goto L_0x00ae
        L_0x005f:
            if (r2 == 0) goto L_0x0067
            java.lang.Object r7 = r2.HISPj7KHQ7()     // Catch:{ all -> 0x005d }
            monitor-exit(r6)
            return r7
        L_0x0067:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x005d }
            monitor-exit(r6)
            r0.L$0 = r5
            r0.L$1 = r9
            r0.Z$0 = r7
            r0.label = r3
            java.lang.Object r6 = r8.invoke(r0)
            if (r6 != r1) goto L_0x0079
            return r1
        L_0x0079:
            r8 = r5
            r4 = r9
            r9 = r6
            r6 = r4
        L_0x007d:
            oOOO0O0O.o000.DxDJysLV5r r0 = r8.cacheLock
            monitor-enter(r0)
            if (r9 != 0) goto L_0x0091
            oOOO0O0O.o0000oOO.eyd3OXAZgV r7 = r8.permanentCache     // Catch:{ all -> 0x008f }
            java.lang.Object r8 = r8.PermanentFailure     // Catch:{ all -> 0x008f }
            oOOO0O0O.o0000oOo.DxDJysLV5r r1 = new oOOO0O0O.o0000oOo.DxDJysLV5r     // Catch:{ all -> 0x008f }
            r1.<init>(r8)     // Catch:{ all -> 0x008f }
            r7.DxDJysLV5r(r6, r1)     // Catch:{ all -> 0x008f }
            goto L_0x00a8
        L_0x008f:
            r6 = move-exception
            goto L_0x00ac
        L_0x0091:
            if (r7 == 0) goto L_0x009e
            oOOO0O0O.o0000oOO.eyd3OXAZgV r7 = r8.permanentCache     // Catch:{ all -> 0x008f }
            oOOO0O0O.o0000oOo.DxDJysLV5r r8 = new oOOO0O0O.o0000oOo.DxDJysLV5r     // Catch:{ all -> 0x008f }
            r8.<init>(r9)     // Catch:{ all -> 0x008f }
            r7.DxDJysLV5r(r6, r8)     // Catch:{ all -> 0x008f }
            goto L_0x00a8
        L_0x009e:
            oOOO0O0O.o0000oOO.Wja3o2vx62 r7 = r8.resultCache     // Catch:{ all -> 0x008f }
            oOOO0O0O.o0000oOo.DxDJysLV5r r8 = new oOOO0O0O.o0000oOo.DxDJysLV5r     // Catch:{ all -> 0x008f }
            r8.<init>(r9)     // Catch:{ all -> 0x008f }
            r7.Wja3o2vx62(r6, r8)     // Catch:{ all -> 0x008f }
        L_0x00a8:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x008f }
            monitor-exit(r0)
            return r9
        L_0x00ac:
            monitor-exit(r0)
            throw r6
        L_0x00ae:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.HISPj7KHQ7.HISPj7KHQ7(oOOO0O0O.o0000oOo.OooOO0O, boolean, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
