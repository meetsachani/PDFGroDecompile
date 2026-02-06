package oOOO0O0O.o00O00o0;

import android.os.Looper;
import androidx.media3.exoplayer.HISPj7KHQ7;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.Oooooo0  reason: case insensitive filesystem */
public final class C2004Oooooo0 {
    private final Wja3o2vx62 clock;
    private boolean deleteAfterDelivery = true;
    private boolean isCanceled;
    private boolean isDelivered;
    private boolean isProcessed;
    private boolean isSent;
    private Looper looper;
    private int mediaItemIndex;
    private Object payload;
    private long positionMs = C.TIME_UNSET;
    private final C2001OooooOO sender;
    private final C2002OooooOo target;
    private final C1898OoooOO0 timeline;
    private int type;

    public C2004Oooooo0(C2001OooooOO oooooOO, o0OoOo0 o0oooo0, C1898OoooOO0 ooooOO0, int i, Wja3o2vx62 wja3o2vx62, Looper looper2) {
        this.sender = oooooOO;
        this.target = o0oooo0;
        this.timeline = ooooOO0;
        this.looper = looper2;
        this.clock = wja3o2vx62;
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
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r0)     // Catch:{ all -> 0x0044 }
            android.os.Looper r0 = r5.looper     // Catch:{ all -> 0x0044 }
            java.lang.Thread r0 = r0.getThread()     // Catch:{ all -> 0x0044 }
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0044 }
            if (r0 == r1) goto L_0x0014
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r0)     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o00O00O.Wja3o2vx62 r0 = r5.clock     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o00O00O.OooOOo r0 = (oOOO0O0O.o00O00O.C1914OooOOo) r0     // Catch:{ all -> 0x0044 }
            r0.getClass()     // Catch:{ all -> 0x0044 }
            long r0 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0044 }
            long r0 = r0 + r6
        L_0x0024:
            boolean r2 = r5.isProcessed     // Catch:{ all -> 0x0044 }
            if (r2 != 0) goto L_0x0046
            r3 = 0
            int r3 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0046
            oOOO0O0O.o00O00O.Wja3o2vx62 r2 = r5.clock     // Catch:{ all -> 0x0044 }
            r2.getClass()     // Catch:{ all -> 0x0044 }
            r5.wait(r6)     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o00O00O.Wja3o2vx62 r6 = r5.clock     // Catch:{ all -> 0x0044 }
            oOOO0O0O.o00O00O.OooOOo r6 = (oOOO0O0O.o00O00O.C1914OooOOo) r6     // Catch:{ all -> 0x0044 }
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
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00o0.C2004Oooooo0.HISPj7KHQ7(long):void");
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
        C8253OooO0Oo.OooOOO0(!this.isSent);
        if (this.positionMs == C.TIME_UNSET) {
            C8253OooO0Oo.OooO0oo(this.deleteAfterDelivery);
        }
        this.isSent = true;
        ((HISPj7KHQ7) this.sender).OoooOO0(this);
    }

    public final void OooO0Oo(Object obj) {
        C8253OooO0Oo.OooOOO0(!this.isSent);
        this.payload = obj;
    }

    public final void OooO0o0(int i) {
        C8253OooO0Oo.OooOOO0(!this.isSent);
        this.type = i;
    }

    public final int OyIbF7L6XB() {
        return this.type;
    }

    public final long R7N8DF4OVS() {
        return this.positionMs;
    }

    public final C1898OoooOO0 SJowARcXwM() {
        return this.timeline;
    }

    public final boolean Wja3o2vx62() {
        return this.deleteAfterDelivery;
    }

    public final C2002OooooOo cWbN6pumKk() {
        return this.target;
    }

    public final Looper eyd3OXAZgV() {
        return this.looper;
    }
}
