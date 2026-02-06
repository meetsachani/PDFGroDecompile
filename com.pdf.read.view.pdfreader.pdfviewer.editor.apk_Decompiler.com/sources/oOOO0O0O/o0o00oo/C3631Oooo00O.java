package oOOO0O0O.o0O00OO;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import java.io.IOException;
import java.util.List;
import oOOO0O0O.o0O00O0o.BsUTWEAMAI;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;

/* renamed from: oOOO0O0O.o0O00OO.Oooo00O  reason: case insensitive filesystem */
public final class C3631Oooo00O implements OyIbF7L6XB, SJowARcXwM {
    private static final String TAG = "SourceGenerator";
    private final SJowARcXwM cb;
    private volatile Object dataToCache;
    private final OooO00o helper;
    private volatile C3679OooOoo loadData;
    private volatile int loadDataListIndex;
    private volatile R7N8DF4OVS originalKey;
    private volatile BsUTWEAMAI sourceCacheGenerator;

    public C3631Oooo00O(OooO00o oooO00o, SJowARcXwM sJowARcXwM) {
        this.helper = oooO00o;
        this.cb = sJowARcXwM;
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00dd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean BsUTWEAMAI(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.String r0 = "SourceGenerator"
            java.lang.String r1 = "Attempt to write: "
            java.lang.String r2 = "Finished encoding source to cache, key: "
            int r3 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7
            long r3 = android.os.SystemClock.elapsedRealtimeNanos()
            r5 = 0
            oOOO0O0O.o0O00OO.OooO00o r6 = r12.helper     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00O0o.cWbN6pumKk r6 = r6.OooO0o(r13)     // Catch:{ all -> 0x0073 }
            java.lang.Object r7 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.OooO00o r8 = r12.helper     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0OoO00O.HISPj7KHQ7 r8 = r8.OooO0oo(r7)     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.cWbN6pumKk r9 = new oOOO0O0O.o0O00OO.cWbN6pumKk     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.OooO00o r10 = r12.helper     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0OoO00O.SJowARcXwM r10 = r10.OooO0O0()     // Catch:{ all -> 0x0073 }
            r9.<init>(r8, r7, r10)     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.R7N8DF4OVS r7 = new oOOO0O0O.o0O00OO.R7N8DF4OVS     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00Ooo.OooOoo r10 = r12.loadData     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r10 = r10.HISPj7KHQ7     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.OooO00o r11 = r12.helper     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r11 = r11.OooO0oO()     // Catch:{ all -> 0x0073 }
            r7.<init>(r10, r11)     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.OooO00o r10 = r12.helper     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00Oo.Wja3o2vx62 r10 = r10.DxDJysLV5r()     // Catch:{ all -> 0x0073 }
            r10.OooOOo0(r7, r9)     // Catch:{ all -> 0x0073 }
            r9 = 2
            boolean r9 = android.util.Log.isLoggable(r0, r9)     // Catch:{ all -> 0x0073 }
            java.lang.String r11 = ", data: "
            if (r9 == 0) goto L_0x0075
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ all -> 0x0073 }
            r9.<init>(r2)     // Catch:{ all -> 0x0073 }
            r9.append(r7)     // Catch:{ all -> 0x0073 }
            r9.append(r11)     // Catch:{ all -> 0x0073 }
            r9.append(r13)     // Catch:{ all -> 0x0073 }
            java.lang.String r2 = ", encoder: "
            r9.append(r2)     // Catch:{ all -> 0x0073 }
            r9.append(r8)     // Catch:{ all -> 0x0073 }
            java.lang.String r2 = ", duration: "
            r9.append(r2)     // Catch:{ all -> 0x0073 }
            double r2 = oOOO0O0O.o0O0OO0O.OyIbF7L6XB.HISPj7KHQ7(r3)     // Catch:{ all -> 0x0073 }
            r9.append(r2)     // Catch:{ all -> 0x0073 }
            java.lang.String r2 = r9.toString()     // Catch:{ all -> 0x0073 }
            android.util.Log.v(r0, r2)     // Catch:{ all -> 0x0073 }
            goto L_0x0075
        L_0x0073:
            r13 = move-exception
            goto L_0x00db
        L_0x0075:
            java.io.File r2 = r10.OyIbF7L6XB(r7)     // Catch:{ all -> 0x0073 }
            r3 = 1
            if (r2 == 0) goto L_0x0097
            r12.originalKey = r7     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.BsUTWEAMAI r13 = new oOOO0O0O.o0O00OO.BsUTWEAMAI     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r12.loadData     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r0 = r0.HISPj7KHQ7     // Catch:{ all -> 0x0073 }
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.OooO00o r1 = r12.helper     // Catch:{ all -> 0x0073 }
            r13.<init>(r0, r1, r12)     // Catch:{ all -> 0x0073 }
            r12.sourceCacheGenerator = r13     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00Ooo.OooOoo r13 = r12.loadData
            oOOO0O0O.o0O00O0o.BsUTWEAMAI r13 = r13.eyd3OXAZgV
            r13.Wja3o2vx62()
            return r3
        L_0x0097:
            r2 = 3
            boolean r2 = android.util.Log.isLoggable(r0, r2)     // Catch:{ all -> 0x0073 }
            if (r2 == 0) goto L_0x00ba
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0073 }
            r2.<init>(r1)     // Catch:{ all -> 0x0073 }
            oOOO0O0O.o0O00OO.R7N8DF4OVS r1 = r12.originalKey     // Catch:{ all -> 0x0073 }
            r2.append(r1)     // Catch:{ all -> 0x0073 }
            r2.append(r11)     // Catch:{ all -> 0x0073 }
            r2.append(r13)     // Catch:{ all -> 0x0073 }
            java.lang.String r13 = " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly..."
            r2.append(r13)     // Catch:{ all -> 0x0073 }
            java.lang.String r13 = r2.toString()     // Catch:{ all -> 0x0073 }
            android.util.Log.d(r0, r13)     // Catch:{ all -> 0x0073 }
        L_0x00ba:
            oOOO0O0O.o0O00OO.SJowARcXwM r13 = r12.cb     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r12.loadData     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r7 = r0.HISPj7KHQ7     // Catch:{ all -> 0x00d9 }
            java.lang.Object r8 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r12.loadData     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0O00O0o.BsUTWEAMAI r9 = r0.eyd3OXAZgV     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r12.loadData     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0O00O0o.BsUTWEAMAI r0 = r0.eyd3OXAZgV     // Catch:{ all -> 0x00d9 }
            com.bumptech.glide.load.DataSource r10 = r0.BsUTWEAMAI()     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r12.loadData     // Catch:{ all -> 0x00d9 }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r11 = r0.HISPj7KHQ7     // Catch:{ all -> 0x00d9 }
            r6 = r13
            r6.HISPj7KHQ7(r7, r8, r9, r10, r11)     // Catch:{ all -> 0x00d9 }
            return r5
        L_0x00d9:
            r13 = move-exception
            r5 = r3
        L_0x00db:
            if (r5 != 0) goto L_0x00e4
            oOOO0O0O.o0O00Ooo.OooOoo r0 = r12.loadData
            oOOO0O0O.o0O00O0o.BsUTWEAMAI r0 = r0.eyd3OXAZgV
            r0.Wja3o2vx62()
        L_0x00e4:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O00OO.C3631Oooo00O.BsUTWEAMAI(java.lang.Object):boolean");
    }

    public final void DxDJysLV5r(C4724BsUTWEAMAI bsUTWEAMAI, Exception exc, BsUTWEAMAI bsUTWEAMAI2, DataSource dataSource) {
        this.cb.DxDJysLV5r(bsUTWEAMAI, exc, bsUTWEAMAI2, this.loadData.eyd3OXAZgV.BsUTWEAMAI());
    }

    public final void HISPj7KHQ7(C4724BsUTWEAMAI bsUTWEAMAI, Object obj, BsUTWEAMAI bsUTWEAMAI2, DataSource dataSource, C4724BsUTWEAMAI bsUTWEAMAI3) {
        this.cb.HISPj7KHQ7(bsUTWEAMAI, obj, bsUTWEAMAI2, this.loadData.eyd3OXAZgV.BsUTWEAMAI(), bsUTWEAMAI);
    }

    public final boolean R7N8DF4OVS(C3679OooOoo oooOoo) {
        C3679OooOoo oooOoo2 = this.loadData;
        return oooOoo2 != null && oooOoo2 == oooOoo;
    }

    public final void SJowARcXwM(C3679OooOoo oooOoo, Exception exc) {
        SJowARcXwM sJowARcXwM = this.cb;
        R7N8DF4OVS r7n8df4ovs = this.originalKey;
        BsUTWEAMAI bsUTWEAMAI = oooOoo.eyd3OXAZgV;
        sJowARcXwM.DxDJysLV5r(r7n8df4ovs, exc, bsUTWEAMAI, bsUTWEAMAI.BsUTWEAMAI());
    }

    public final boolean Wja3o2vx62() {
        if (this.dataToCache != null) {
            Object obj = this.dataToCache;
            this.dataToCache = null;
            try {
                if (!BsUTWEAMAI(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable(TAG, 3)) {
                    Log.d(TAG, "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.sourceCacheGenerator != null && this.sourceCacheGenerator.Wja3o2vx62()) {
            return true;
        }
        this.sourceCacheGenerator = null;
        this.loadData = null;
        boolean z = false;
        while (!z && this.loadDataListIndex < this.helper.cWbN6pumKk().size()) {
            List cWbN6pumKk = this.helper.cWbN6pumKk();
            int i = this.loadDataListIndex;
            this.loadDataListIndex = i + 1;
            this.loadData = (C3679OooOoo) cWbN6pumKk.get(i);
            if (this.loadData != null && (this.helper.BsUTWEAMAI().eyd3OXAZgV(this.loadData.eyd3OXAZgV.BsUTWEAMAI()) || this.helper.SJowARcXwM(this.loadData.eyd3OXAZgV.HISPj7KHQ7()) != null)) {
                this.loadData.eyd3OXAZgV.eyd3OXAZgV(this.helper.OooO0OO(), new Wja3o2vx62(this, this.loadData));
                z = true;
            }
        }
        return z;
    }

    public final void cWbN6pumKk(C3679OooOoo oooOoo, Object obj) {
        OooO BsUTWEAMAI = this.helper.BsUTWEAMAI();
        if (obj == null || !BsUTWEAMAI.eyd3OXAZgV(oooOoo.eyd3OXAZgV.BsUTWEAMAI())) {
            SJowARcXwM sJowARcXwM = this.cb;
            C4724BsUTWEAMAI bsUTWEAMAI = oooOoo.HISPj7KHQ7;
            BsUTWEAMAI bsUTWEAMAI2 = oooOoo.eyd3OXAZgV;
            sJowARcXwM.HISPj7KHQ7(bsUTWEAMAI, obj, bsUTWEAMAI2, bsUTWEAMAI2.BsUTWEAMAI(), this.originalKey);
            return;
        }
        this.dataToCache = obj;
        this.cb.eyd3OXAZgV();
    }

    public final void cancel() {
        C3679OooOoo oooOoo = this.loadData;
        if (oooOoo != null) {
            oooOoo.eyd3OXAZgV.cancel();
        }
    }

    public final void eyd3OXAZgV() {
        throw new UnsupportedOperationException();
    }
}
