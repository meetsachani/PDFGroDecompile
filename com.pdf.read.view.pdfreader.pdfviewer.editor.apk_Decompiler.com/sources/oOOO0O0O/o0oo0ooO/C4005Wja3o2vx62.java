package oOOO0O0O.o0OO0ooO;

import android.os.Handler;
import android.os.HandlerThread;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;

/* renamed from: oOOO0O0O.o0OO0ooO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4005Wja3o2vx62 {
    public Long BsUTWEAMAI = null;
    public final Handler DxDJysLV5r;
    public final R7N8DF4OVS HISPj7KHQ7;
    public final C3711cWbN6pumKk Wja3o2vx62;
    public final HandlerThread eyd3OXAZgV;

    public C4005Wja3o2vx62(int i, R7N8DF4OVS r7n8df4ovs, C3711cWbN6pumKk cwbn6pumkk) {
        this.HISPj7KHQ7 = r7n8df4ovs;
        this.Wja3o2vx62 = cwbn6pumkk;
        HandlerThread handlerThread = new HandlerThread(C4005Wja3o2vx62.class.getName() + ":" + i);
        this.eyd3OXAZgV = handlerThread;
        handlerThread.start();
        this.DxDJysLV5r = new Handler(handlerThread.getLooper());
    }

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
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:368)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:172)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    public static void HISPj7KHQ7(oOOO0O0O.o0OO0ooO.C4005Wja3o2vx62 r16, boolean r17) {
        /*
            r1 = r16
            r2 = 0
            if (r17 == 0) goto L_0x0007
            r1.BsUTWEAMAI = r2
        L_0x0007:
            oOOO0O0O.o0O00Ooo.cWbN6pumKk r0 = r1.Wja3o2vx62
            r0.getClass()
            long r3 = java.lang.System.currentTimeMillis()
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r1.HISPj7KHQ7
            java.lang.Object r5 = r0.o0000OO
            monitor-enter(r5)
            java.lang.Object r6 = r0.o0000OOO     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch:{ all -> 0x0071 }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x0071 }
            r8 = 3
            r9 = 1
            if (r6 == 0) goto L_0x0024
            r0 = r2
            goto L_0x0089
        L_0x0024:
            java.lang.Object r6 = r0.o0000OOO     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch:{ all -> 0x0071 }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x0071 }
            r13 = r2
        L_0x002d:
            boolean r14 = r6.hasNext()     // Catch:{ all -> 0x0071 }
            if (r14 == 0) goto L_0x0076
            java.lang.Object r14 = r6.next()     // Catch:{ all -> 0x0071 }
            oOOO0O0O.o0OO0ooO.DxDJysLV5r r14 = (oOOO0O0O.o0OO0ooO.C4002DxDJysLV5r) r14     // Catch:{ all -> 0x0071 }
            long r10 = r14.eyd3OXAZgV     // Catch:{ all -> 0x0071 }
            int r10 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r10 > 0) goto L_0x002d
            if (r13 == 0) goto L_0x0074
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r10 = r14.HISPj7KHQ7     // Catch:{ all -> 0x0071 }
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r11 = r13.HISPj7KHQ7     // Catch:{ all -> 0x0071 }
            int r10 = r10.HISPj7KHQ7     // Catch:{ all -> 0x0071 }
            r12 = 5
            r15 = 4
            r7 = 2
            if (r10 == r9) goto L_0x005b
            if (r10 == r7) goto L_0x005b
            if (r10 == r8) goto L_0x0059
            if (r10 == r15) goto L_0x0057
            if (r10 != r12) goto L_0x0056
            r10 = 6
            goto L_0x005c
        L_0x0056:
            throw r2     // Catch:{ all -> 0x0071 }
        L_0x0057:
            r10 = r12
            goto L_0x005c
        L_0x0059:
            r10 = r7
            goto L_0x005c
        L_0x005b:
            r10 = r9
        L_0x005c:
            int r11 = r11.HISPj7KHQ7     // Catch:{ all -> 0x0071 }
            if (r11 == r9) goto L_0x006d
            if (r11 == r7) goto L_0x006d
            if (r11 == r8) goto L_0x006b
            if (r11 == r15) goto L_0x006e
            if (r11 != r12) goto L_0x006a
            r12 = 6
            goto L_0x006e
        L_0x006a:
            throw r2     // Catch:{ all -> 0x0071 }
        L_0x006b:
            r12 = r7
            goto L_0x006e
        L_0x006d:
            r12 = r9
        L_0x006e:
            if (r10 >= r12) goto L_0x002d
            goto L_0x0074
        L_0x0071:
            r0 = move-exception
            goto L_0x01a6
        L_0x0074:
            r13 = r14
            goto L_0x002d
        L_0x0076:
            if (r13 == 0) goto L_0x007f
            java.lang.Object r6 = r0.o0000OOO     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r6 = (java.util.ArrayList) r6     // Catch:{ all -> 0x0071 }
            r6.remove(r13)     // Catch:{ all -> 0x0071 }
        L_0x007f:
            if (r13 == 0) goto L_0x008b
            oOOO0O0O.o00OoO.OooO0O0 r0 = new oOOO0O0O.o00OoO.OooO0O0     // Catch:{ all -> 0x0071 }
            r6 = 1
            r10 = 0
            r0.<init>(r13, r10, r6)     // Catch:{ all -> 0x0071 }
        L_0x0089:
            monitor-exit(r5)     // Catch:{ all -> 0x0071 }
            goto L_0x00bb
        L_0x008b:
            oOOO0O0O.o00OoO.OooO0O0 r6 = new oOOO0O0O.o00OoO.OooO0O0     // Catch:{ all -> 0x0071 }
            java.lang.Object r7 = r0.o0000OOO     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r7 = (java.util.ArrayList) r7     // Catch:{ all -> 0x0071 }
            r10 = 0
            java.lang.Object r7 = r7.get(r10)     // Catch:{ all -> 0x0071 }
            oOOO0O0O.o0OO0ooO.DxDJysLV5r r7 = (oOOO0O0O.o0OO0ooO.C4002DxDJysLV5r) r7     // Catch:{ all -> 0x0071 }
            long r10 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0071 }
            java.lang.Object r0 = r0.o0000OOO     // Catch:{ all -> 0x0071 }
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch:{ all -> 0x0071 }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x0071 }
        L_0x00a2:
            boolean r7 = r0.hasNext()     // Catch:{ all -> 0x0071 }
            if (r7 == 0) goto L_0x00b5
            java.lang.Object r7 = r0.next()     // Catch:{ all -> 0x0071 }
            oOOO0O0O.o0OO0ooO.DxDJysLV5r r7 = (oOOO0O0O.o0OO0ooO.C4002DxDJysLV5r) r7     // Catch:{ all -> 0x0071 }
            long r12 = r7.eyd3OXAZgV     // Catch:{ all -> 0x0071 }
            long r10 = java.lang.Math.min(r10, r12)     // Catch:{ all -> 0x0071 }
            goto L_0x00a2
        L_0x00b5:
            r0 = 1
            r6.<init>(r2, r10, r0)     // Catch:{ all -> 0x0071 }
            monitor-exit(r5)     // Catch:{ all -> 0x0071 }
            r0 = r6
        L_0x00bb:
            if (r0 != 0) goto L_0x00c3
            android.os.HandlerThread r0 = r1.eyd3OXAZgV
            r0.getId()
            goto L_0x0100
        L_0x00c3:
            java.lang.Object r5 = r0.o0000OOO
            oOOO0O0O.o0OO0ooO.DxDJysLV5r r5 = (oOOO0O0O.o0OO0ooO.C4002DxDJysLV5r) r5
            if (r5 != 0) goto L_0x0101
            long r5 = r0.o0000OO
            android.os.HandlerThread r0 = r1.eyd3OXAZgV
            r0.getId()
            java.lang.Long r0 = r1.BsUTWEAMAI
            if (r0 == 0) goto L_0x00e3
            long r7 = r0.longValue()
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 <= 0) goto L_0x00dd
            goto L_0x00e3
        L_0x00dd:
            android.os.HandlerThread r0 = r1.eyd3OXAZgV
            r0.getId()
            goto L_0x0100
        L_0x00e3:
            android.os.HandlerThread r0 = r1.eyd3OXAZgV
            r0.getId()
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r1.BsUTWEAMAI = r0
            android.os.Handler r0 = r1.DxDJysLV5r
            oOOO0O0O.o0OO0ooO.HISPj7KHQ7 r2 = new oOOO0O0O.o0OO0ooO.HISPj7KHQ7
            r7 = 1
            r2.<init>(r1, r7)
            long r5 = r5 - r3
            r3 = 0
            long r3 = java.lang.Math.max(r5, r3)
            r0.postDelayed(r2, r3)
        L_0x0100:
            return
        L_0x0101:
            android.os.HandlerThread r0 = r1.eyd3OXAZgV
            r0.getId()
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7
            r0.toString()
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7     // Catch:{ Exception -> 0x012a }
            boolean r0 = r0.HISPj7KHQ7()     // Catch:{ Exception -> 0x012a }
            if (r0 == 0) goto L_0x012c
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7     // Catch:{ Exception -> 0x012a }
            r0.toString()     // Catch:{ Exception -> 0x012a }
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7     // Catch:{ Exception -> 0x012a }
            oOOO0O0O.o0OO0o00.DxDJysLV5r r0 = r0.Wja3o2vx62     // Catch:{ Exception -> 0x012a }
            if (r0 == 0) goto L_0x0007
            java.lang.Object r3 = r0.cWbN6pumKk     // Catch:{ Exception -> 0x012a }
            monitor-enter(r3)     // Catch:{ Exception -> 0x012a }
            r4 = 0
            r0.SJowARcXwM = r4     // Catch:{ all -> 0x0127 }
            monitor-exit(r3)     // Catch:{ all -> 0x0127 }
            goto L_0x0007
        L_0x0127:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0127 }
            throw r0     // Catch:{ Exception -> 0x012a }
        L_0x012a:
            r0 = move-exception
            goto L_0x016a
        L_0x012c:
            int r0 = r5.DxDJysLV5r
            if (r0 >= r8) goto L_0x0153
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7
            r0.toString()
            int r0 = r5.DxDJysLV5r
            r6 = 60000(0xea60, double:2.9644E-319)
            long r6 = r6 << r0
            long r3 = r3 + r6
            r5.eyd3OXAZgV = r3
            int r0 = r0 + r9
            r5.DxDJysLV5r = r0
            com.moloco.sdk.internal.publisher.R7N8DF4OVS r0 = r1.HISPj7KHQ7
            java.lang.Object r3 = r0.o0000OO
            monitor-enter(r3)
            java.lang.Object r0 = r0.o0000OOO     // Catch:{ all -> 0x0150 }
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch:{ all -> 0x0150 }
            r0.add(r5)     // Catch:{ all -> 0x0150 }
            monitor-exit(r3)     // Catch:{ all -> 0x0150 }
            goto L_0x0007
        L_0x0150:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0150 }
            throw r0
        L_0x0153:
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7
            r0.toString()
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7
            oOOO0O0O.o0OO0o00.DxDJysLV5r r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x0007
            java.lang.Object r3 = r0.cWbN6pumKk
            monitor-enter(r3)
            r4 = 0
            r0.SJowARcXwM = r4     // Catch:{ all -> 0x0167 }
            monitor-exit(r3)     // Catch:{ all -> 0x0167 }
            goto L_0x0007
        L_0x0167:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0167 }
            throw r0
        L_0x016a:
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r3 = r5.HISPj7KHQ7
            r3.toString()
            oOOO0O0O.o0OO.SJowARcXwM r3 = r5.Wja3o2vx62
            r3.getClass()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            java.lang.String r6 = " - "
            r4.append(r6)
            java.lang.String r0 = android.util.Log.getStackTraceString(r0)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            java.lang.Object r3 = r3.o0000OO
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 r3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62) r3
            r4 = 6
            oOOO0O0O.o0OO0Ooo.C3968OooO0oO.Wja3o2vx62(r4, r2, r0, r3)
            oOOO0O0O.o0OO0ooO.R7N8DF4OVS r0 = r5.HISPj7KHQ7
            oOOO0O0O.o0OO0o00.DxDJysLV5r r0 = r0.Wja3o2vx62
            if (r0 == 0) goto L_0x0007
            java.lang.Object r3 = r0.cWbN6pumKk
            monitor-enter(r3)
            r4 = 0
            r0.SJowARcXwM = r4     // Catch:{ all -> 0x01a3 }
            monitor-exit(r3)     // Catch:{ all -> 0x01a3 }
            goto L_0x0007
        L_0x01a3:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x01a3 }
            throw r0
        L_0x01a6:
            monitor-exit(r5)     // Catch:{ all -> 0x0071 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0ooO.C4005Wja3o2vx62.HISPj7KHQ7(oOOO0O0O.o0OO0ooO.Wja3o2vx62, boolean):void");
    }
}
