package oOOO0O0O.OoooooO;

import android.view.Choreographer;
import android.view.View;
import androidx.compose.ui.layout.OooO00o;
import oOOO0O0O.o00oO0o.C3055OoooooO;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;

/* renamed from: oOOO0O0O.OoooooO.OooO0o0  reason: case insensitive filesystem */
public final class C1052OooO0o0 implements C3055OoooooO, Runnable, Choreographer.FrameCallback {
    private static long frameIntervalNs;
    private long averagePrecomposeTimeNs;
    private long averagePremeasureTimeNs;
    private final Choreographer choreographer = Choreographer.getInstance();
    private boolean isActive;
    private final C1056R7N8DF4OVS itemContentFactory;
    private final BsUTWEAMAI prefetchRequests = new BsUTWEAMAI(new C1050OooO0Oo[16]);
    private boolean prefetchScheduled;
    private final C1049OooO0OO prefetchState;
    private final OooO00o subcomposeLayoutState;
    private final View view;

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x004c, code lost:
        if (r3 >= 30.0f) goto L_0x0051;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1052OooO0o0(oOOO0O0O.OoooooO.C1049OooO0OO r3, androidx.compose.ui.layout.OooO00o r4, oOOO0O0O.OoooooO.C1056R7N8DF4OVS r5, android.view.View r6) {
        /*
            r2 = this;
            java.lang.String r0 = "prefetchState"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "subcomposeLayoutState"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            java.lang.String r0 = "itemContentFactory"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "view"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            r2.<init>()
            r2.prefetchState = r3
            r2.subcomposeLayoutState = r4
            r2.itemContentFactory = r5
            r2.view = r6
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r3 = new oOOO0O0O.o0ooOO0.BsUTWEAMAI
            r4 = 16
            oOOO0O0O.OoooooO.OooO0Oo[] r4 = new oOOO0O0O.OoooooO.C1050OooO0Oo[r4]
            r3.<init>(r4)
            r2.prefetchRequests = r3
            android.view.Choreographer r3 = android.view.Choreographer.getInstance()
            r2.choreographer = r3
            long r3 = frameIntervalNs
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 != 0) goto L_0x0059
            android.view.Display r3 = r6.getDisplay()
            boolean r4 = r6.isInEditMode()
            if (r4 != 0) goto L_0x004f
            if (r3 == 0) goto L_0x004f
            float r3 = r3.getRefreshRate()
            r4 = 1106247680(0x41f00000, float:30.0)
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 < 0) goto L_0x004f
            goto L_0x0051
        L_0x004f:
            r3 = 1114636288(0x42700000, float:60.0)
        L_0x0051:
            r4 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r4 = (float) r4
            float r4 = r4 / r3
            long r3 = (long) r4
            frameIntervalNs = r3
        L_0x0059:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooooO.C1052OooO0o0.<init>(oOOO0O0O.OoooooO.OooO0OO, androidx.compose.ui.layout.OooO00o, oOOO0O0O.OoooooO.R7N8DF4OVS, android.view.View):void");
    }

    public final void DxDJysLV5r() {
        this.isActive = false;
        this.prefetchState.Wja3o2vx62((C1052OooO0o0) null);
        this.view.removeCallbacks(this);
        this.choreographer.removeFrameCallback(this);
    }

    public final void HISPj7KHQ7() {
        this.prefetchState.Wja3o2vx62(this);
        this.isActive = true;
    }

    public final void Wja3o2vx62() {
    }

    public final void doFrame(long j) {
        if (this.isActive) {
            this.view.post(this);
        }
    }

    public final C1050OooO0Oo eyd3OXAZgV(int i, long j) {
        C1050OooO0Oo oooO0Oo = new C1050OooO0Oo(i, j);
        this.prefetchRequests.Wja3o2vx62(oooO0Oo);
        if (!this.prefetchScheduled) {
            this.prefetchScheduled = true;
            this.view.post(this);
        }
        return oooO0Oo;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00cc, code lost:
        r10 = r10.o000oOoO();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r15 = this;
            r0 = 1
            r1 = 0
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r2 = r15.prefetchRequests
            boolean r2 = r2.OooO0o()
            r3 = 0
            if (r2 != 0) goto L_0x012b
            boolean r2 = r15.prefetchScheduled
            if (r2 == 0) goto L_0x012b
            boolean r2 = r15.isActive
            if (r2 == 0) goto L_0x012b
            android.view.View r2 = r15.view
            int r2 = r2.getWindowVisibility()
            if (r2 == 0) goto L_0x001d
            goto L_0x012b
        L_0x001d:
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            android.view.View r4 = r15.view
            long r4 = r4.getDrawingTime()
            long r4 = r2.toNanos(r4)
            long r6 = frameIntervalNs
            long r4 = r4 + r6
            r2 = r3
        L_0x002d:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r6 = r15.prefetchRequests
            boolean r6 = r6.OooO0oO()
            if (r6 == 0) goto L_0x0120
            if (r2 != 0) goto L_0x0120
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r6 = r15.prefetchRequests
            java.lang.Object[] r6 = r6.OooO0OO()
            r6 = r6[r3]
            oOOO0O0O.OoooooO.OooO0Oo r6 = (oOOO0O0O.OoooooO.C1050OooO0Oo) r6
            oOOO0O0O.OoooooO.R7N8DF4OVS r7 = r15.itemContentFactory
            kotlin.jvm.functions.Function0 r7 = r7.Wja3o2vx62()
            java.lang.Object r7 = r7.invoke()
            oOOO0O0O.OoooooO.cWbN6pumKk r7 = (oOOO0O0O.OoooooO.C1059cWbN6pumKk) r7
            boolean r8 = r6.HISPj7KHQ7()
            if (r8 != 0) goto L_0x0119
            int r8 = r7.eyd3OXAZgV()
            int r9 = r6.eyd3OXAZgV()
            if (r9 < 0) goto L_0x0119
            if (r9 >= r8) goto L_0x0119
            oOOO0O0O.o0000OO.OooOooO r8 = r6.BsUTWEAMAI()
            if (r8 != 0) goto L_0x008e
            java.lang.String r2 = "compose:lazylist:prefetch:compose"
            android.os.Trace.beginSection(r2)
            long r8 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0080 }
            long r10 = r15.averagePrecomposeTimeNs     // Catch:{ all -> 0x0080 }
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 > 0) goto L_0x0082
            long r8 = r8 + r10
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x0082
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0080 }
            android.os.Trace.endSection()
            r2 = r0
            goto L_0x002d
        L_0x0080:
            r0 = move-exception
            goto L_0x008a
        L_0x0082:
            int r0 = r6.eyd3OXAZgV()     // Catch:{ all -> 0x0080 }
            r7.DxDJysLV5r(r0)     // Catch:{ all -> 0x0080 }
            throw r1     // Catch:{ all -> 0x0080 }
        L_0x008a:
            android.os.Trace.endSection()
            throw r0
        L_0x008e:
            boolean r7 = r6.DxDJysLV5r()
            r7 = r7 ^ r0
            if (r7 == 0) goto L_0x010d
            java.lang.String r7 = "compose:lazylist:prefetch:measure"
            android.os.Trace.beginSection(r7)
            long r7 = java.lang.System.nanoTime()     // Catch:{ all -> 0x00ae }
            long r9 = r15.averagePremeasureTimeNs     // Catch:{ all -> 0x00ae }
            int r11 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r11 > 0) goto L_0x00b0
            long r9 = r9 + r7
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 >= 0) goto L_0x00aa
            goto L_0x00b0
        L_0x00aa:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x00ae }
            r2 = r0
            goto L_0x0104
        L_0x00ae:
            r0 = move-exception
            goto L_0x0109
        L_0x00b0:
            oOOO0O0O.o0000OO.OooOooO r9 = r6.BsUTWEAMAI()     // Catch:{ all -> 0x00ae }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r9)     // Catch:{ all -> 0x00ae }
            r10 = r9
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62 r10 = (oOOO0O0O.HISPj7KHQ7.Wja3o2vx62) r10     // Catch:{ all -> 0x00ae }
            r10.getClass()     // Catch:{ all -> 0x00ae }
            java.util.Map r11 = r1.precomposeMap     // Catch:{ all -> 0x00ae }
            r10.getClass()     // Catch:{ all -> 0x00ae }
            java.lang.Object r10 = r11.get(r1)     // Catch:{ all -> 0x00ae }
            androidx.compose.ui.node.BsUTWEAMAI r10 = (androidx.compose.ui.node.BsUTWEAMAI) r10     // Catch:{ all -> 0x00ae }
            if (r10 == 0) goto L_0x00d7
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r10 = r10.o000oOoO()     // Catch:{ all -> 0x00ae }
            if (r10 == 0) goto L_0x00d7
            int r10 = r10.OooO0Oo()     // Catch:{ all -> 0x00ae }
            goto L_0x00d8
        L_0x00d7:
            r10 = r3
        L_0x00d8:
            r11 = r3
        L_0x00d9:
            if (r11 >= r10) goto L_0x00e7
            long r12 = r6.Wja3o2vx62()     // Catch:{ all -> 0x00ae }
            r14 = r9
            oOOO0O0O.HISPj7KHQ7.Wja3o2vx62 r14 = (oOOO0O0O.HISPj7KHQ7.Wja3o2vx62) r14     // Catch:{ all -> 0x00ae }
            r14.OoooO0(r11, r12)     // Catch:{ all -> 0x00ae }
            int r11 = r11 + r0
            goto L_0x00d9
        L_0x00e7:
            long r9 = java.lang.System.nanoTime()     // Catch:{ all -> 0x00ae }
            long r9 = r9 - r7
            long r6 = r15.averagePremeasureTimeNs     // Catch:{ all -> 0x00ae }
            r11 = 0
            int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r8 != 0) goto L_0x00f5
            goto L_0x00fd
        L_0x00f5:
            r8 = 4
            long r11 = (long) r8     // Catch:{ all -> 0x00ae }
            long r6 = r6 / r11
            r8 = 3
            long r13 = (long) r8     // Catch:{ all -> 0x00ae }
            long r6 = r6 * r13
            long r9 = r9 / r11
            long r9 = r9 + r6
        L_0x00fd:
            r15.averagePremeasureTimeNs = r9     // Catch:{ all -> 0x00ae }
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r6 = r15.prefetchRequests     // Catch:{ all -> 0x00ae }
            r6.OooOO0o(r3)     // Catch:{ all -> 0x00ae }
        L_0x0104:
            android.os.Trace.endSection()
            goto L_0x002d
        L_0x0109:
            android.os.Trace.endSection()
            throw r0
        L_0x010d:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0119:
            oOOO0O0O.o0ooOO0.BsUTWEAMAI r6 = r15.prefetchRequests
            r6.OooOO0o(r3)
            goto L_0x002d
        L_0x0120:
            if (r2 == 0) goto L_0x0128
            android.view.Choreographer r0 = r15.choreographer
            r0.postFrameCallback(r15)
            goto L_0x012a
        L_0x0128:
            r15.prefetchScheduled = r3
        L_0x012a:
            return
        L_0x012b:
            r15.prefetchScheduled = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooooO.C1052OooO0o0.run():void");
    }
}
