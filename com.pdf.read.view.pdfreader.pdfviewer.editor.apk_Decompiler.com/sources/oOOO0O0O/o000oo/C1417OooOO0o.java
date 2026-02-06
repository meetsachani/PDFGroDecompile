package oOOO0O0O.o000OO;

import androidx.compose.ui.node.BsUTWEAMAI;
import oOOO0O0O.o0000OOo.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000OO.OooOO0o  reason: case insensitive filesystem */
public final class C1417OooOO0o {
    private final BsUTWEAMAI hitPathTracker;
    private final R7N8DF4OVS hitResult = new R7N8DF4OVS();
    private boolean isProcessing;
    private final OooO pointerInputChangeEventProducer = new OooO();
    private final BsUTWEAMAI root;

    public C1417OooOO0o(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "root");
        this.root = bsUTWEAMAI;
        this.hitPathTracker = new BsUTWEAMAI(bsUTWEAMAI.OooOo00());
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0039 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0062 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b5 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00b6 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x004d A[EDGE_INSN: B:53:0x004d->B:20:0x004d ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int HISPj7KHQ7(oOOO0O0O.o000OO.OooOO0 r13, oOOO0O0O.o000OO.C1419OooOOo r14, boolean r15) {
        /*
            r12 = this;
            java.lang.String r0 = "positionCalculator"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r14, r0)
            boolean r0 = r12.isProcessing
            r1 = 0
            if (r0 == 0) goto L_0x000b
            return r1
        L_0x000b:
            r0 = 1
            r12.isProcessing = r0     // Catch:{ all -> 0x002c }
            oOOO0O0O.o000OO.OooO r2 = r12.pointerInputChangeEventProducer     // Catch:{ all -> 0x002c }
            oOOO0O0O.o000OO.R7N8DF4OVS r13 = r2.Wja3o2vx62(r13, r14)     // Catch:{ all -> 0x002c }
            java.util.Map r14 = r13.HISPj7KHQ7()     // Catch:{ all -> 0x002c }
            java.util.Collection r14 = r14.values()     // Catch:{ all -> 0x002c }
            java.lang.Iterable r14 = (java.lang.Iterable) r14     // Catch:{ all -> 0x002c }
            boolean r2 = r14 instanceof java.util.Collection     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x002f
            r2 = r14
            java.util.Collection r2 = (java.util.Collection) r2     // Catch:{ all -> 0x002c }
            boolean r2 = r2.isEmpty()     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x002f
            goto L_0x004d
        L_0x002c:
            r13 = move-exception
            goto L_0x00ff
        L_0x002f:
            java.util.Iterator r14 = r14.iterator()     // Catch:{ all -> 0x002c }
        L_0x0033:
            boolean r2 = r14.hasNext()     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x004d
            java.lang.Object r2 = r14.next()     // Catch:{ all -> 0x002c }
            oOOO0O0O.o000OO.OooO0oO r2 = (oOOO0O0O.o000OO.C1415OooO0oO) r2     // Catch:{ all -> 0x002c }
            boolean r3 = r2.R7N8DF4OVS()     // Catch:{ all -> 0x002c }
            if (r3 != 0) goto L_0x004b
            boolean r2 = r2.SJowARcXwM()     // Catch:{ all -> 0x002c }
            if (r2 == 0) goto L_0x0033
        L_0x004b:
            r14 = r1
            goto L_0x004e
        L_0x004d:
            r14 = r0
        L_0x004e:
            java.util.Map r2 = r13.HISPj7KHQ7()     // Catch:{ all -> 0x002c }
            java.util.Collection r2 = r2.values()     // Catch:{ all -> 0x002c }
            java.lang.Iterable r2 = (java.lang.Iterable) r2     // Catch:{ all -> 0x002c }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x002c }
        L_0x005c:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x002c }
            if (r3 == 0) goto L_0x00a4
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x002c }
            oOOO0O0O.o000OO.OooO0oO r3 = (oOOO0O0O.o000OO.C1415OooO0oO) r3     // Catch:{ all -> 0x002c }
            if (r14 != 0) goto L_0x0070
            boolean r4 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OooO0oO(r3)     // Catch:{ all -> 0x002c }
            if (r4 == 0) goto L_0x005c
        L_0x0070:
            int r4 = r3.OooO00o()     // Catch:{ all -> 0x002c }
            int r5 = oOOO0O0O.o000OO.C1420OooOOo0.Touch     // Catch:{ all -> 0x002c }
            boolean r10 = oOOO0O0O.o000OO.C1420OooOOo0.R7N8DF4OVS(r4, r5)     // Catch:{ all -> 0x002c }
            androidx.compose.ui.node.BsUTWEAMAI r6 = r12.root     // Catch:{ all -> 0x002c }
            long r7 = r3.BsUTWEAMAI()     // Catch:{ all -> 0x002c }
            oOOO0O0O.o0000OOo.R7N8DF4OVS r9 = r12.hitResult     // Catch:{ all -> 0x002c }
            int r4 = androidx.compose.ui.node.BsUTWEAMAI.o0000OO0     // Catch:{ all -> 0x002c }
            r11 = 1
            r6.OoooOOo(r7, r9, r10, r11)     // Catch:{ all -> 0x002c }
            oOOO0O0O.o0000OOo.R7N8DF4OVS r4 = r12.hitResult     // Catch:{ all -> 0x002c }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x002c }
            r4 = r4 ^ r0
            if (r4 == 0) goto L_0x005c
            oOOO0O0O.o000OO.BsUTWEAMAI r4 = r12.hitPathTracker     // Catch:{ all -> 0x002c }
            long r5 = r3.DxDJysLV5r()     // Catch:{ all -> 0x002c }
            oOOO0O0O.o0000OOo.R7N8DF4OVS r3 = r12.hitResult     // Catch:{ all -> 0x002c }
            r4.HISPj7KHQ7(r5, r3)     // Catch:{ all -> 0x002c }
            oOOO0O0O.o0000OOo.R7N8DF4OVS r3 = r12.hitResult     // Catch:{ all -> 0x002c }
            r3.clear()     // Catch:{ all -> 0x002c }
            goto L_0x005c
        L_0x00a4:
            oOOO0O0O.o000OO.BsUTWEAMAI r14 = r12.hitPathTracker     // Catch:{ all -> 0x002c }
            r14.DxDJysLV5r()     // Catch:{ all -> 0x002c }
            oOOO0O0O.o000OO.BsUTWEAMAI r14 = r12.hitPathTracker     // Catch:{ all -> 0x002c }
            boolean r14 = r14.Wja3o2vx62(r13, r15)     // Catch:{ all -> 0x002c }
            boolean r15 = r13.eyd3OXAZgV()     // Catch:{ all -> 0x002c }
            if (r15 == 0) goto L_0x00b6
            goto L_0x00fa
        L_0x00b6:
            java.util.Map r13 = r13.HISPj7KHQ7()     // Catch:{ all -> 0x002c }
            java.util.Collection r13 = r13.values()     // Catch:{ all -> 0x002c }
            java.lang.Iterable r13 = (java.lang.Iterable) r13     // Catch:{ all -> 0x002c }
            boolean r15 = r13 instanceof java.util.Collection     // Catch:{ all -> 0x002c }
            if (r15 == 0) goto L_0x00ce
            r15 = r13
            java.util.Collection r15 = (java.util.Collection) r15     // Catch:{ all -> 0x002c }
            boolean r15 = r15.isEmpty()     // Catch:{ all -> 0x002c }
            if (r15 == 0) goto L_0x00ce
            goto L_0x00fa
        L_0x00ce:
            java.util.Iterator r13 = r13.iterator()     // Catch:{ all -> 0x002c }
        L_0x00d2:
            boolean r15 = r13.hasNext()     // Catch:{ all -> 0x002c }
            if (r15 == 0) goto L_0x00fa
            java.lang.Object r15 = r13.next()     // Catch:{ all -> 0x002c }
            oOOO0O0O.o000OO.OooO0oO r15 = (oOOO0O0O.o000OO.C1415OooO0oO) r15     // Catch:{ all -> 0x002c }
            java.lang.String r2 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r15, r2)     // Catch:{ all -> 0x002c }
            long r2 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.OoooO0O(r15, r0)     // Catch:{ all -> 0x002c }
            long r4 = oOOO0O0O.o00000OO.eyd3OXAZgV.Zero     // Catch:{ all -> 0x002c }
            boolean r2 = oOOO0O0O.o00000OO.eyd3OXAZgV.DxDJysLV5r(r2, r4)     // Catch:{ all -> 0x002c }
            r2 = r2 ^ r0
            if (r2 == 0) goto L_0x00d2
            boolean r15 = r15.OooO0OO()     // Catch:{ all -> 0x002c }
            if (r15 == 0) goto L_0x00d2
            r13 = 2
            goto L_0x00fb
        L_0x00fa:
            r13 = r1
        L_0x00fb:
            r13 = r13 | r14
            r12.isProcessing = r1
            return r13
        L_0x00ff:
            r12.isProcessing = r1
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OO.C1417OooOO0o.HISPj7KHQ7(oOOO0O0O.o000OO.OooOO0, oOOO0O0O.o000OO.OooOOo, boolean):int");
    }

    public final void Wja3o2vx62() {
        this.pointerInputChangeEventProducer.HISPj7KHQ7();
        this.hitPathTracker.eyd3OXAZgV();
    }
}
