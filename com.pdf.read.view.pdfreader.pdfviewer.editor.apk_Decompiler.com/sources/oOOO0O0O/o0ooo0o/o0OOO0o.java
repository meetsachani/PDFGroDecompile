package oOOO0O0O.o0OOo0O;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.HISPj7KHQ7;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4652eyd3OXAZgV;

public final class o0OOO0o {
    private final C4652eyd3OXAZgV clock;
    private boolean deleteAfterDelivery = true;
    private boolean isCanceled;
    private boolean isDelivered;
    private boolean isProcessed;
    private boolean isSent;
    private Looper looper;
    private int mediaItemIndex;
    @Nullable
    private Object payload;
    private long positionMs = C.TIME_UNSET;
    private final o0ooOOo sender;
    private final C4210o0ooOoO target;
    private final C4204o00000oO timeline;
    private int type;

    public o0OOO0o(o0ooOOo o0ooooo, C4210o0ooOoO o0ooooo2, C4204o00000oO o00000oo, int i, C4652eyd3OXAZgV eyd3oxazgv, Looper looper2) {
        this.sender = o0ooooo;
        this.target = o0ooooo2;
        this.timeline = o00000oo;
        this.looper = looper2;
        this.clock = eyd3oxazgv;
        this.mediaItemIndex = i;
    }

    public final Object BsUTWEAMAI() {
        return this.payload;
    }

    public final int DxDJysLV5r() {
        return this.mediaItemIndex;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0048 A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004a A[SYNTHETIC, Splitter:B:17:0x004a] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void HISPj7KHQ7(long r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            boolean r0 = r5.isSent     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r0)     // Catch:{ all -> 0x0044 }
            android.os.Looper r0 = r5.looper     // Catch:{ all -> 0x0044 }
            java.lang.Thread r0 = r0.getThread()     // Catch:{ all -> 0x0044 }
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0044 }
            if (r0 == r1) goto L_0x0014
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r0)     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o0Oo0Oo.eyd3OXAZgV r0 = r5.clock     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o0Oo0Oo.Oooo00O r0 = (oOOO0O0O.o0Oo0Oo.C4646Oooo00O) r0     // Catch:{ all -> 0x0044 }
            r0.getClass()     // Catch:{ all -> 0x0044 }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0044 }
            long r0 = r0 + r6
        L_0x0024:
            boolean r2 = r5.isProcessed     // Catch:{ all -> 0x0044 }
            if (r2 != 0) goto L_0x0046
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0046
            oOOO0O0O.o0Oo0Oo.eyd3OXAZgV r2 = r5.clock     // Catch:{ all -> 0x0044 }
            r2.getClass()     // Catch:{ all -> 0x0044 }
            r5.wait(r6)     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o0Oo0Oo.eyd3OXAZgV r6 = r5.clock     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o0Oo0Oo.Oooo00O r6 = (oOOO0O0O.o0Oo0Oo.C4646Oooo00O) r6     // Catch:{ all -> 0x0044 }
            r6.getClass()     // Catch:{ all -> 0x0044 }
            long r6 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0044 }
            long r6 = r0 - r6
            goto L_0x0024
        L_0x0044:
            r6 = move-exception
            goto L_0x0052
        L_0x0046:
            if (r2 == 0) goto L_0x004a
            monitor-exit(r5)
            return
        L_0x004a:
            java.util.concurrent.TimeoutException r6 = new java.util.concurrent.TimeoutException     // Catch:{ all -> 0x0044 }
            java.lang.String r7 = "Message delivery timed out."
            r6.<init>(r7)     // Catch:{ all -> 0x0044 }
            throw r6     // Catch:{ all -> 0x0044 }
        L_0x0052:
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0O.o0OOO0o.HISPj7KHQ7(long):void");
    }

    public final synchronized boolean OooO00o() {
        return this.isCanceled;
    }

    public final synchronized void OooO0O0(boolean z) {
        this.isDelivered = z | this.isDelivered;
        this.isProcessed = true;
        notifyAll();
    }

    public final void OooO0OO() {
        C3607eyd3OXAZgV.OooO0Oo(!this.isSent);
        if (this.positionMs == C.TIME_UNSET) {
            C3607eyd3OXAZgV.OooO00o(this.deleteAfterDelivery);
        }
        this.isSent = true;
        ((HISPj7KHQ7) this.sender).Oooo0oo(this);
    }

    public final void OooO0Oo(Object obj) {
        C3607eyd3OXAZgV.OooO0Oo(!this.isSent);
        this.payload = obj;
    }

    public final void OooO0o0(int i) {
        C3607eyd3OXAZgV.OooO0Oo(!this.isSent);
        this.type = i;
    }

    public final int OyIbF7L6XB() {
        return this.type;
    }

    public final long R7N8DF4OVS() {
        return this.positionMs;
    }

    public final C4204o00000oO SJowARcXwM() {
        return this.timeline;
    }

    public final boolean Wja3o2vx62() {
        return this.deleteAfterDelivery;
    }

    public final C4210o0ooOoO cWbN6pumKk() {
        return this.target;
    }

    public final Looper eyd3OXAZgV() {
        return this.looper;
    }
}
