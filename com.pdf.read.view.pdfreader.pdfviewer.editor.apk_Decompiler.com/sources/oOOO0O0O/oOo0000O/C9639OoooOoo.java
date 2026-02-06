package oOOO0O0O.oOo0000O;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O0O0Oo.OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo0000O.OoooOoo  reason: case insensitive filesystem */
public class C9639OoooOoo implements C9619OooOooO {
    private C9638OoooOoO delayedListener;
    private C7622o0000oO error;
    private C9620OooOooo listener;
    private volatile boolean passThrough;
    private List<Runnable> pendingCalls = new ArrayList();
    private List<Runnable> preStartPendingCalls = new ArrayList();
    /* access modifiers changed from: private */
    public C9619OooOooO realStream;
    private long startTimeNanos;
    private long streamSetTimeNanos;

    public final void BsUTWEAMAI(C7566OooOOOO oooOOOO) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        this.preStartPendingCalls.add(new C4815DxDJysLV5r(22, this, oooOOOO));
    }

    public final void DxDJysLV5r(int i) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        this.preStartPendingCalls.add(new C9637OoooOo0(this, i, 0));
    }

    public final void OooO(String str) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        C5505OooOOO0.OoooO0O(str, "authority");
        this.preStartPendingCalls.add(new C4815DxDJysLV5r(25, this, str));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void OooO00o(oOOO0O0O.oOo0000O.o0Oo0oo r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            oOOO0O0O.oOo0000O.OooOooo r0 = r5.listener     // Catch:{ all -> 0x0007 }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r5)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r6 = move-exception
            goto L_0x0038
        L_0x0009:
            oOOO0O0O.oOo0000O.OooOooO r0 = r5.realStream     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0021
            java.lang.String r0 = "buffered_nanos"
            long r1 = r5.streamSetTimeNanos     // Catch:{ all -> 0x0007 }
            long r3 = r5.startTimeNanos     // Catch:{ all -> 0x0007 }
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0007 }
            r6.Wja3o2vx62(r0, r1)     // Catch:{ all -> 0x0007 }
            oOOO0O0O.oOo0000O.OooOooO r0 = r5.realStream     // Catch:{ all -> 0x0007 }
            r0.OooO00o(r6)     // Catch:{ all -> 0x0007 }
            goto L_0x0036
        L_0x0021:
            java.lang.String r0 = "buffered_nanos"
            long r1 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0007 }
            long r3 = r5.startTimeNanos     // Catch:{ all -> 0x0007 }
            long r1 = r1 - r3
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch:{ all -> 0x0007 }
            r6.Wja3o2vx62(r0, r1)     // Catch:{ all -> 0x0007 }
            java.lang.String r0 = "waiting_for_connection"
            r6.HISPj7KHQ7(r0)     // Catch:{ all -> 0x0007 }
        L_0x0036:
            monitor-exit(r5)     // Catch:{ all -> 0x0007 }
            return
        L_0x0038:
            monitor-exit(r5)     // Catch:{ all -> 0x0007 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9639OoooOoo.OooO00o(oOOO0O0O.oOo0000O.o0Oo0oo):void");
    }

    public final void OooO0O0() {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        this.preStartPendingCalls.add(new C9636OoooOOo(this, 1));
    }

    public final void OooO0OO(boolean z) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        this.preStartPendingCalls.add(new OooOOO0(2, this, z));
    }

    public void OooO0Oo(C7622o0000oO o0000oo) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002d, code lost:
        if (r6 != null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002f, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
        OyIbF7L6XB(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        return new oOOO0O0O.oOo0000O.C9636OoooOOo(r5, 2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oOo0000O.C9636OoooOOo OooO0o0(oOOO0O0O.oOo0000O.C9619OooOooO r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            oOOO0O0O.oOo0000O.OooOooO r0 = r5.realStream     // Catch:{ all -> 0x0008 }
            r1 = 0
            if (r0 == 0) goto L_0x000a
            monitor-exit(r5)     // Catch:{ all -> 0x0008 }
            return r1
        L_0x0008:
            r6 = move-exception
            goto L_0x003a
        L_0x000a:
            java.lang.String r0 = "stream"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r6, r0)     // Catch:{ all -> 0x0008 }
            oOOO0O0O.oOo0000O.OooOooO r0 = r5.realStream     // Catch:{ all -> 0x0008 }
            r2 = 1
            if (r0 != 0) goto L_0x0016
            r3 = r2
            goto L_0x0017
        L_0x0016:
            r3 = 0
        L_0x0017:
            java.lang.String r4 = "realStream already set to %s"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooOOo(r0, r4, r3)     // Catch:{ all -> 0x0008 }
            r5.realStream = r6     // Catch:{ all -> 0x0008 }
            long r3 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0008 }
            r5.streamSetTimeNanos = r3     // Catch:{ all -> 0x0008 }
            oOOO0O0O.oOo0000O.OooOooo r6 = r5.listener     // Catch:{ all -> 0x0008 }
            if (r6 != 0) goto L_0x002c
            r5.pendingCalls = r1     // Catch:{ all -> 0x0008 }
            r5.passThrough = r2     // Catch:{ all -> 0x0008 }
        L_0x002c:
            monitor-exit(r5)     // Catch:{ all -> 0x0008 }
            if (r6 != 0) goto L_0x0030
            return r1
        L_0x0030:
            r5.OyIbF7L6XB(r6)
            oOOO0O0O.oOo0000O.OoooOOo r6 = new oOOO0O0O.oOo0000O.OoooOOo
            r0 = 2
            r6.<init>(r5, r0)
            return r6
        L_0x003a:
            monitor-exit(r5)     // Catch:{ all -> 0x0008 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9639OoooOoo.OooO0o0(oOOO0O0O.oOo0000O.OooOooO):oOOO0O0O.oOo0000O.OoooOOo");
    }

    public final void OooOO0(C7575OooOo0o oooOo0o) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        this.preStartPendingCalls.add(new C4815DxDJysLV5r(24, this, oooOo0o));
    }

    public final void OooOO0O() {
        C5505OooOOO0.OoooOoO(this.listener != null, "May only be called after start");
        Wja3o2vx62(new C9636OoooOOo(this, 4));
    }

    public final void OooOO0o(C7576OooOoO oooOoO) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        C5505OooOOO0.OoooO0O(oooOoO, "decompressorRegistry");
        this.preStartPendingCalls.add(new C4815DxDJysLV5r(23, this, oooOoO));
    }

    public final void OooOOO(C7661HISPj7KHQ7 hISPj7KHQ7) {
        C5505OooOOO0.OoooOoO(this.listener != null, "May only be called after start");
        if (this.passThrough) {
            this.realStream.OooOOO(hISPj7KHQ7);
        } else {
            Wja3o2vx62(new C4815DxDJysLV5r(26, this, hISPj7KHQ7));
        }
    }

    public final void OyIbF7L6XB(C9620OooOooo oooOooo) {
        for (Runnable run : this.preStartPendingCalls) {
            run.run();
        }
        this.preStartPendingCalls = null;
        this.realStream.cWbN6pumKk(oooOooo);
    }

    public final void R7N8DF4OVS(int i) {
        C5505OooOOO0.OoooOoO(this.listener == null, "May only be called before start");
        this.preStartPendingCalls.add(new C9637OoooOo0(this, i, 1));
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public void SJowARcXwM(C7622o0000oO o0000oo) {
        boolean z = false;
        boolean z2 = true;
        C5505OooOOO0.OoooOoO(this.listener != null, "May only be called after start");
        C5505OooOOO0.OoooO0O(o0000oo, "reason");
        synchronized (this) {
            try {
                C9619OooOooO oooOooO = this.realStream;
                if (oooOooO == null) {
                    C9674o000O0oo o000o0oo = C9674o000O0oo.o0000OO;
                    if (oooOooO != null) {
                        z2 = false;
                    }
                    C5505OooOOO0.OoooOOo(oooOooO, "realStream already set to %s", z2);
                    this.realStream = o000o0oo;
                    this.streamSetTimeNanos = System.nanoTime();
                    this.error = o0000oo;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z) {
            Wja3o2vx62(new C4815DxDJysLV5r(27, this, o0000oo));
            return;
        }
        eyd3OXAZgV();
        OooO0Oo(o0000oo);
        this.listener.OooO0Oo(o0000oo, ClientStreamListener$RpcProgress.PROCESSED, new Object());
    }

    public final void Wja3o2vx62(Runnable runnable) {
        C5505OooOOO0.OoooOoO(this.listener != null, "May only be called after start");
        synchronized (this) {
            try {
                if (!this.passThrough) {
                    this.pendingCalls.add(runnable);
                } else {
                    runnable.run();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void cWbN6pumKk(C9620OooOooo oooOooo) {
        C7622o0000oO o0000oo;
        boolean z;
        C5505OooOOO0.OoooO0O(oooOooo, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5505OooOOO0.OoooOoO(this.listener == null, "already started");
        synchronized (this) {
            try {
                o0000oo = this.error;
                z = this.passThrough;
                if (!z) {
                    C9638OoooOoO ooooOoO = new C9638OoooOoO(oooOooo);
                    this.delayedListener = ooooOoO;
                    oooOooo = ooooOoO;
                }
                this.listener = oooOooo;
                this.startTimeNanos = System.nanoTime();
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (o0000oo != null) {
            oooOooo.OooO0Oo(o0000oo, ClientStreamListener$RpcProgress.PROCESSED, new Object());
        } else if (z) {
            OyIbF7L6XB(oooOooo);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0024, code lost:
        r0 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r0.hasNext() == false) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0017, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        r0.BsUTWEAMAI();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0005:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.pendingCalls     // Catch:{ all -> 0x001d }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x001f
            r0 = 0
            r3.pendingCalls = r0     // Catch:{ all -> 0x001d }
            r0 = 1
            r3.passThrough = r0     // Catch:{ all -> 0x001d }
            oOOO0O0O.oOo0000O.OoooOoO r0 = r3.delayedListener     // Catch:{ all -> 0x001d }
            monitor-exit(r3)     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x001c
            r0.BsUTWEAMAI()
        L_0x001c:
            return
        L_0x001d:
            r0 = move-exception
            goto L_0x003d
        L_0x001f:
            java.util.List<java.lang.Runnable> r1 = r3.pendingCalls     // Catch:{ all -> 0x001d }
            r3.pendingCalls = r0     // Catch:{ all -> 0x001d }
            monitor-exit(r3)     // Catch:{ all -> 0x001d }
            java.util.Iterator r0 = r1.iterator()
        L_0x0028:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0038
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L_0x0028
        L_0x0038:
            r1.clear()
            r0 = r1
            goto L_0x0005
        L_0x003d:
            monitor-exit(r3)     // Catch:{ all -> 0x001d }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9639OoooOoo.eyd3OXAZgV():void");
    }

    public final void flush() {
        C5505OooOOO0.OoooOoO(this.listener != null, "May only be called after start");
        if (this.passThrough) {
            this.realStream.flush();
        } else {
            Wja3o2vx62(new C9636OoooOOo(this, 3));
        }
    }

    public final boolean isReady() {
        if (this.passThrough) {
            return this.realStream.isReady();
        }
        return false;
    }

    public final void request() {
        C5505OooOOO0.OoooOoO(this.listener != null, "May only be called after start");
        if (this.passThrough) {
            this.realStream.request();
        } else {
            Wja3o2vx62(new C9636OoooOOo(this, 0));
        }
    }
}
