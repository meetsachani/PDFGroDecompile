package androidx.recyclerview.widget;

import android.os.Trace;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000OoOO.C1459OyIbF7L6XB;
import oOOO0O0O.o00OoO.C2403OooOoO0;

public final class R7N8DF4OVS implements Runnable {
    public static final ThreadLocal o0000OOo = new ThreadLocal();
    public static final OyIbF7L6XB o0000Oo0 = new OyIbF7L6XB(7);
    private ArrayList<C2403OooOoO0> mTasks = new ArrayList<>();
    public long o0000OO;
    public final ArrayList o0000OO0 = new ArrayList();
    public long o0000OOO;

    public static C0372OooOO0o eyd3OXAZgV(RecyclerView recyclerView, int i, long j) {
        int SJowARcXwM = recyclerView.mChildHelper.SJowARcXwM();
        for (int i2 = 0; i2 < SJowARcXwM; i2++) {
            C0372OooOO0o childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.cWbN6pumKk(i2));
            if (childViewHolderInt.mPosition == i && !childViewHolderInt.isInvalid()) {
                return null;
            }
        }
        OooO0o oooO0o = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            C0372OooOO0o OooO0o0 = oooO0o.OooO0o0(i, j);
            if (OooO0o0 != null) {
                if (!OooO0o0.isBound() || OooO0o0.isInvalid()) {
                    oooO0o.HISPj7KHQ7(OooO0o0, false);
                } else {
                    oooO0o.OooO00o(OooO0o0.itemView);
                }
            }
            return OooO0o0;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public final void HISPj7KHQ7(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.isAttachedToWindow()) {
            if (RecyclerView.sDebugAssertionsEnabled && !this.o0000OO0.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            } else if (this.o0000OO == 0) {
                this.o0000OO = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        BsUTWEAMAI bsUTWEAMAI = recyclerView.mPrefetchRegistry;
        bsUTWEAMAI.HISPj7KHQ7 = i;
        bsUTWEAMAI.Wja3o2vx62 = i2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v4, resolved type: oOOO0O0O.o00OoO.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v9, resolved type: oOOO0O0O.o00OoO.OooOoO0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v10, resolved type: oOOO0O0O.o00OoO.OooOoO0} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(long r16) {
        /*
            r15 = this;
            r1 = r15
            r0 = 1
            java.util.ArrayList r2 = r1.o0000OO0
            int r3 = r2.size()
            r4 = 0
            r5 = r4
            r6 = r5
        L_0x000b:
            if (r5 >= r3) goto L_0x0025
            java.lang.Object r7 = r2.get(r5)
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            int r8 = r7.getWindowVisibility()
            if (r8 != 0) goto L_0x0023
            androidx.recyclerview.widget.BsUTWEAMAI r8 = r7.mPrefetchRegistry
            r8.Wja3o2vx62(r7, r4)
            androidx.recyclerview.widget.BsUTWEAMAI r7 = r7.mPrefetchRegistry
            int r7 = r7.DxDJysLV5r
            int r6 = r6 + r7
        L_0x0023:
            int r5 = r5 + r0
            goto L_0x000b
        L_0x0025:
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r5 = r1.mTasks
            r5.ensureCapacity(r6)
            r5 = r4
            r6 = r5
        L_0x002c:
            if (r5 >= r3) goto L_0x0089
            java.lang.Object r7 = r2.get(r5)
            androidx.recyclerview.widget.RecyclerView r7 = (androidx.recyclerview.widget.RecyclerView) r7
            int r8 = r7.getWindowVisibility()
            if (r8 == 0) goto L_0x003b
            goto L_0x0087
        L_0x003b:
            androidx.recyclerview.widget.BsUTWEAMAI r8 = r7.mPrefetchRegistry
            int r9 = r8.HISPj7KHQ7
            int r9 = java.lang.Math.abs(r9)
            int r10 = r8.Wja3o2vx62
            int r10 = java.lang.Math.abs(r10)
            int r10 = r10 + r9
            r9 = r4
        L_0x004b:
            int r11 = r8.DxDJysLV5r
            int r11 = r11 * 2
            if (r9 >= r11) goto L_0x0087
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r11 = r1.mTasks
            int r11 = r11.size()
            if (r6 < r11) goto L_0x0064
            oOOO0O0O.o00OoO.OooOoO0 r11 = new oOOO0O0O.o00OoO.OooOoO0
            r11.<init>()
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r12 = r1.mTasks
            r12.add(r11)
            goto L_0x006c
        L_0x0064:
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r11 = r1.mTasks
            java.lang.Object r11 = r11.get(r6)
            oOOO0O0O.o00OoO.OooOoO0 r11 = (oOOO0O0O.o00OoO.C2403OooOoO0) r11
        L_0x006c:
            int[] r12 = r8.eyd3OXAZgV
            int r13 = r9 + 1
            r13 = r12[r13]
            if (r13 > r10) goto L_0x0076
            r14 = r0
            goto L_0x0077
        L_0x0076:
            r14 = r4
        L_0x0077:
            r11.HISPj7KHQ7 = r14
            r11.Wja3o2vx62 = r10
            r11.eyd3OXAZgV = r13
            r11.DxDJysLV5r = r7
            r12 = r12[r9]
            r11.BsUTWEAMAI = r12
            int r6 = r6 + r0
            int r9 = r9 + 2
            goto L_0x004b
        L_0x0087:
            int r5 = r5 + r0
            goto L_0x002c
        L_0x0089:
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r2 = r1.mTasks
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.OyIbF7L6XB r3 = o0000Oo0
            java.util.Collections.sort(r2, r3)
            r2 = r4
        L_0x0091:
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r3 = r1.mTasks
            int r3 = r3.size()
            if (r2 >= r3) goto L_0x0138
            java.util.ArrayList<oOOO0O0O.o00OoO.OooOoO0> r3 = r1.mTasks
            java.lang.Object r3 = r3.get(r2)
            oOOO0O0O.o00OoO.OooOoO0 r3 = (oOOO0O0O.o00OoO.C2403OooOoO0) r3
            androidx.recyclerview.widget.RecyclerView r5 = r3.DxDJysLV5r
            if (r5 != 0) goto L_0x00a7
            goto L_0x0138
        L_0x00a7:
            boolean r6 = r3.HISPj7KHQ7
            if (r6 == 0) goto L_0x00b1
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L_0x00b3
        L_0x00b1:
            r6 = r16
        L_0x00b3:
            int r8 = r3.BsUTWEAMAI
            androidx.recyclerview.widget.OooOO0o r5 = eyd3OXAZgV(r5, r8, r6)
            if (r5 == 0) goto L_0x0128
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r6 = r5.mNestedRecyclerView
            if (r6 == 0) goto L_0x0128
            boolean r6 = r5.isBound()
            if (r6 == 0) goto L_0x0128
            boolean r6 = r5.isInvalid()
            if (r6 != 0) goto L_0x0128
            java.lang.ref.WeakReference<androidx.recyclerview.widget.RecyclerView> r5 = r5.mNestedRecyclerView
            java.lang.Object r5 = r5.get()
            androidx.recyclerview.widget.RecyclerView r5 = (androidx.recyclerview.widget.RecyclerView) r5
            if (r5 != 0) goto L_0x00d6
            goto L_0x0128
        L_0x00d6:
            boolean r6 = r5.mDataSetHasChangedAfterLayout
            if (r6 == 0) goto L_0x00e5
            androidx.recyclerview.widget.Wja3o2vx62 r6 = r5.mChildHelper
            int r6 = r6.SJowARcXwM()
            if (r6 == 0) goto L_0x00e5
            r5.removeAndRecycleViews()
        L_0x00e5:
            androidx.recyclerview.widget.BsUTWEAMAI r6 = r5.mPrefetchRegistry
            r6.Wja3o2vx62(r5, r0)
            int r7 = r6.DxDJysLV5r
            if (r7 == 0) goto L_0x0128
            java.lang.String r7 = "RV Nested Prefetch"
            int r8 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7     // Catch:{ all -> 0x011a }
            android.os.Trace.beginSection(r7)     // Catch:{ all -> 0x011a }
            oOOO0O0O.o00OoO.o00o0O r7 = r5.mState     // Catch:{ all -> 0x011a }
            androidx.recyclerview.widget.OooO0OO r8 = r5.mAdapter     // Catch:{ all -> 0x011a }
            r7.DxDJysLV5r = r0     // Catch:{ all -> 0x011a }
            int r8 = r8.getItemCount()     // Catch:{ all -> 0x011a }
            r7.BsUTWEAMAI = r8     // Catch:{ all -> 0x011a }
            r7.cWbN6pumKk = r4     // Catch:{ all -> 0x011a }
            r7.SJowARcXwM = r4     // Catch:{ all -> 0x011a }
            r7.OyIbF7L6XB = r4     // Catch:{ all -> 0x011a }
            r7 = r4
        L_0x0108:
            int r8 = r6.DxDJysLV5r     // Catch:{ all -> 0x011a }
            int r8 = r8 * 2
            if (r7 >= r8) goto L_0x011c
            int[] r8 = r6.eyd3OXAZgV     // Catch:{ all -> 0x011a }
            r8 = r8[r7]     // Catch:{ all -> 0x011a }
            r9 = r16
            eyd3OXAZgV(r5, r8, r9)     // Catch:{ all -> 0x011a }
            int r7 = r7 + 2
            goto L_0x0108
        L_0x011a:
            r0 = move-exception
            goto L_0x0122
        L_0x011c:
            r9 = r16
            android.os.Trace.endSection()
            goto L_0x012a
        L_0x0122:
            int r2 = oOOO0O0O.o000OoOO.C1459OyIbF7L6XB.HISPj7KHQ7
            android.os.Trace.endSection()
            throw r0
        L_0x0128:
            r9 = r16
        L_0x012a:
            r3.HISPj7KHQ7 = r4
            r3.Wja3o2vx62 = r4
            r3.eyd3OXAZgV = r4
            r5 = 0
            r3.DxDJysLV5r = r5
            r3.BsUTWEAMAI = r4
            int r2 = r2 + r0
            goto L_0x0091
        L_0x0138:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.R7N8DF4OVS.Wja3o2vx62(long):void");
    }

    public final void run() {
        try {
            int i = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.o0000OO0;
            if (arrayList.isEmpty()) {
                this.o0000OO = 0;
                Trace.endSection();
                return;
            }
            int size = arrayList.size();
            long j = 0;
            for (int i2 = 0; i2 < size; i2++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                if (recyclerView.getWindowVisibility() == 0) {
                    j = Math.max(recyclerView.getDrawingTime(), j);
                }
            }
            if (j == 0) {
                this.o0000OO = 0;
                Trace.endSection();
                return;
            }
            Wja3o2vx62(TimeUnit.MILLISECONDS.toNanos(j) + this.o0000OOO);
            this.o0000OO = 0;
            Trace.endSection();
        } catch (Throwable th) {
            this.o0000OO = 0;
            int i3 = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.endSection();
            throw th;
        }
    }
}
