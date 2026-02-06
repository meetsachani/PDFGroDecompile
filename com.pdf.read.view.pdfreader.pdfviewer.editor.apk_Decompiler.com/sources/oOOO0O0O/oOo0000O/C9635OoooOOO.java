package oOOO0O0O.oOo0000O;

import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7595OoooO0O;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0000OO0;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;

/* renamed from: oOOO0O0O.oOo0000O.OoooOOO  reason: case insensitive filesystem */
public final class C9635OoooOOO implements o000O0O {
    private final Executor defaultAppExecutor;
    private C7610Ooooooo lastPicker;
    private long lastPickerVersion;
    /* access modifiers changed from: private */
    public C9684o000Ooo listener;
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    private final C7595OoooO0O logId = C7595OoooO0O.HISPj7KHQ7(C9635OoooOOO.class, (String) null);
    /* access modifiers changed from: private */
    public Collection<C9700o000oOoO> pendingStreams = new LinkedHashSet();
    private Runnable reportTransportInUse;
    /* access modifiers changed from: private */
    public Runnable reportTransportNotInUse;
    /* access modifiers changed from: private */
    public Runnable reportTransportTerminated;
    /* access modifiers changed from: private */
    public C7622o0000oO shutdownStatus;
    /* access modifiers changed from: private */
    public final o0000OO0 syncContext;

    public C9635OoooOOO(Executor executor, o0000OO0 o0000oo0) {
        this.defaultAppExecutor = executor;
        this.syncContext = o0000oo0;
    }

    public final void BsUTWEAMAI(C7622o0000oO o0000oo) {
        Collection<C9700o000oOoO> collection;
        Runnable runnable;
        DxDJysLV5r(o0000oo);
        synchronized (this.lock) {
            try {
                collection = this.pendingStreams;
                runnable = this.reportTransportTerminated;
                this.reportTransportTerminated = null;
                if (!collection.isEmpty()) {
                    this.pendingStreams = Collections.emptyList();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (runnable != null) {
            for (C9700o000oOoO next : collection) {
                C9636OoooOOo OooO0o0 = next.OooO0o0(new C9645Oooooo(o0000oo, ClientStreamListener$RpcProgress.REFUSED, next.tracers));
                if (OooO0o0 != null) {
                    OooO0o0.run();
                }
            }
            this.syncContext.execute(runnable);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        r4.syncContext.HISPj7KHQ7();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void DxDJysLV5r(oOOO0O0O.oO00ooOo.C7622o0000oO r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            oOOO0O0O.oO00ooOo.o0000oO r1 = r4.shutdownStatus     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r5 = move-exception
            goto L_0x0032
        L_0x000b:
            r4.shutdownStatus = r5     // Catch:{ all -> 0x0009 }
            oOOO0O0O.oO00ooOo.o0000OO0 r1 = r4.syncContext     // Catch:{ all -> 0x0009 }
            oOOO0O0O.o0oO0Ooo.DxDJysLV5r r2 = new oOOO0O0O.o0oO0Ooo.DxDJysLV5r     // Catch:{ all -> 0x0009 }
            r3 = 21
            r2.<init>(r3, r4, r5)     // Catch:{ all -> 0x0009 }
            r1.Wja3o2vx62(r2)     // Catch:{ all -> 0x0009 }
            boolean r5 = r4.OooO0oo()     // Catch:{ all -> 0x0009 }
            if (r5 != 0) goto L_0x002b
            java.lang.Runnable r5 = r4.reportTransportTerminated     // Catch:{ all -> 0x0009 }
            if (r5 == 0) goto L_0x002b
            oOOO0O0O.oO00ooOo.o0000OO0 r1 = r4.syncContext     // Catch:{ all -> 0x0009 }
            r1.Wja3o2vx62(r5)     // Catch:{ all -> 0x0009 }
            r5 = 0
            r4.reportTransportTerminated = r5     // Catch:{ all -> 0x0009 }
        L_0x002b:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            oOOO0O0O.oO00ooOo.o0000OO0 r5 = r4.syncContext
            r5.HISPj7KHQ7()
            return
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9635OoooOOO.DxDJysLV5r(oOOO0O0O.oO00ooOo.o0000oO):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001e, code lost:
        r0 = new java.util.ArrayList();
        r1 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r1.hasNext() == false) goto L_0x0066;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
        r2 = (oOOO0O0O.oOo0000O.C9700o000oOoO) r1.next();
        r3 = r8.HISPj7KHQ7(oOOO0O0O.oOo0000O.C9700o000oOoO.OooO0oO(r2));
        r4 = oOOO0O0O.oOo0000O.C9700o000oOoO.OooO0oO(r2).HISPj7KHQ7();
        r3 = oOOO0O0O.oOo0000O.oo000o.cWbN6pumKk(r3, r4.OooO00o());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
        if (r3 == null) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x004d, code lost:
        r5 = r7.defaultAppExecutor;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0053, code lost:
        if (r4.BsUTWEAMAI() == null) goto L_0x0059;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
        r5 = r4.BsUTWEAMAI();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0059, code lost:
        r3 = oOOO0O0O.oOo0000O.C9700o000oOoO.OooO0oo(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x005d, code lost:
        if (r3 == null) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x005f, code lost:
        r5.execute(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0062, code lost:
        r0.add(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0066, code lost:
        r8 = r7.lock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0068, code lost:
        monitor-enter(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x006d, code lost:
        if (OooO0oo() != false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x006f, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0070, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0071, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0073, code lost:
        r7.pendingStreams.removeAll(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007e, code lost:
        if (r7.pendingStreams.isEmpty() == false) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0080, code lost:
        r7.pendingStreams = new java.util.LinkedHashSet();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008b, code lost:
        if (OooO0oo() != false) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008d, code lost:
        r7.syncContext.Wja3o2vx62(r7.reportTransportNotInUse);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0096, code lost:
        if (r7.shutdownStatus == null) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0098, code lost:
        r0 = r7.reportTransportTerminated;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009a, code lost:
        if (r0 == null) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x009c, code lost:
        r7.syncContext.Wja3o2vx62(r0);
        r7.reportTransportTerminated = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a4, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00a5, code lost:
        r7.syncContext.HISPj7KHQ7();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00aa, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ac, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO(oOOO0O0O.oO00ooOo.C7610Ooooooo r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.lock
            monitor-enter(r0)
            r7.lastPicker = r8     // Catch:{ all -> 0x00ad }
            long r1 = r7.lastPickerVersion     // Catch:{ all -> 0x00ad }
            r3 = 1
            long r1 = r1 + r3
            r7.lastPickerVersion = r1     // Catch:{ all -> 0x00ad }
            if (r8 == 0) goto L_0x00af
            boolean r1 = r7.OooO0oo()     // Catch:{ all -> 0x00ad }
            if (r1 != 0) goto L_0x0016
            goto L_0x00af
        L_0x0016:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ all -> 0x00ad }
            java.util.Collection<oOOO0O0O.oOo0000O.o000oOoO> r2 = r7.pendingStreams     // Catch:{ all -> 0x00ad }
            r1.<init>(r2)     // Catch:{ all -> 0x00ad }
            monitor-exit(r0)     // Catch:{ all -> 0x00ad }
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r1.iterator()
        L_0x0027:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0066
            java.lang.Object r2 = r1.next()
            oOOO0O0O.oOo0000O.o000oOoO r2 = (oOOO0O0O.oOo0000O.C9700o000oOoO) r2
            oOOO0O0O.oO00ooOo.OooooOo r3 = r2.args
            oOOO0O0O.oO00ooOo.OooooOO r3 = r8.HISPj7KHQ7(r3)
            oOOO0O0O.oO00ooOo.OooooOo r4 = r2.args
            oOOO0O0O.oO00ooOo.OyIbF7L6XB r4 = r4.HISPj7KHQ7()
            boolean r5 = r4.OooO00o()
            oOOO0O0O.oOo0000O.Oooo000 r3 = oOOO0O0O.oOo0000O.oo000o.cWbN6pumKk(r3, r5)
            if (r3 == 0) goto L_0x0027
            java.util.concurrent.Executor r5 = r7.defaultAppExecutor
            java.util.concurrent.Executor r6 = r4.BsUTWEAMAI()
            if (r6 == 0) goto L_0x0059
            java.util.concurrent.Executor r5 = r4.BsUTWEAMAI()
        L_0x0059:
            oOOO0O0O.oOo0000O.OoooOOo r3 = oOOO0O0O.oOo0000O.C9700o000oOoO.OooO0oo(r2, r3)
            if (r3 == 0) goto L_0x0062
            r5.execute(r3)
        L_0x0062:
            r0.add(r2)
            goto L_0x0027
        L_0x0066:
            java.lang.Object r8 = r7.lock
            monitor-enter(r8)
            boolean r1 = r7.OooO0oo()     // Catch:{ all -> 0x0071 }
            if (r1 != 0) goto L_0x0073
            monitor-exit(r8)     // Catch:{ all -> 0x0071 }
            return
        L_0x0071:
            r0 = move-exception
            goto L_0x00ab
        L_0x0073:
            java.util.Collection<oOOO0O0O.oOo0000O.o000oOoO> r1 = r7.pendingStreams     // Catch:{ all -> 0x0071 }
            r1.removeAll(r0)     // Catch:{ all -> 0x0071 }
            java.util.Collection<oOOO0O0O.oOo0000O.o000oOoO> r0 = r7.pendingStreams     // Catch:{ all -> 0x0071 }
            boolean r0 = r0.isEmpty()     // Catch:{ all -> 0x0071 }
            if (r0 == 0) goto L_0x0087
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet     // Catch:{ all -> 0x0071 }
            r0.<init>()     // Catch:{ all -> 0x0071 }
            r7.pendingStreams = r0     // Catch:{ all -> 0x0071 }
        L_0x0087:
            boolean r0 = r7.OooO0oo()     // Catch:{ all -> 0x0071 }
            if (r0 != 0) goto L_0x00a4
            oOOO0O0O.oO00ooOo.o0000OO0 r0 = r7.syncContext     // Catch:{ all -> 0x0071 }
            java.lang.Runnable r1 = r7.reportTransportNotInUse     // Catch:{ all -> 0x0071 }
            r0.Wja3o2vx62(r1)     // Catch:{ all -> 0x0071 }
            oOOO0O0O.oO00ooOo.o0000oO r0 = r7.shutdownStatus     // Catch:{ all -> 0x0071 }
            if (r0 == 0) goto L_0x00a4
            java.lang.Runnable r0 = r7.reportTransportTerminated     // Catch:{ all -> 0x0071 }
            if (r0 == 0) goto L_0x00a4
            oOOO0O0O.oO00ooOo.o0000OO0 r1 = r7.syncContext     // Catch:{ all -> 0x0071 }
            r1.Wja3o2vx62(r0)     // Catch:{ all -> 0x0071 }
            r0 = 0
            r7.reportTransportTerminated = r0     // Catch:{ all -> 0x0071 }
        L_0x00a4:
            monitor-exit(r8)     // Catch:{ all -> 0x0071 }
            oOOO0O0O.oO00ooOo.o0000OO0 r8 = r7.syncContext
            r8.HISPj7KHQ7()
            return
        L_0x00ab:
            monitor-exit(r8)     // Catch:{ all -> 0x0071 }
            throw r0
        L_0x00ad:
            r8 = move-exception
            goto L_0x00b1
        L_0x00af:
            monitor-exit(r0)     // Catch:{ all -> 0x00ad }
            return
        L_0x00b1:
            monitor-exit(r0)     // Catch:{ all -> 0x00ad }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9635OoooOOO.OooO(oOOO0O0O.oO00ooOo.Ooooooo):void");
    }

    public final C9700o000oOoO OooO0oO(C9687o000Oooo o000oooo, C7562OooOO0O[] oooOO0OArr) {
        int size;
        C9700o000oOoO o000oooo2 = new C9700o000oOoO(this, o000oooo, oooOO0OArr);
        this.pendingStreams.add(o000oooo2);
        synchronized (this.lock) {
            size = this.pendingStreams.size();
        }
        if (size == 1) {
            this.syncContext.Wja3o2vx62(this.reportTransportInUse);
        }
        for (C7562OooOO0O OooO00o : oooOO0OArr) {
            OooO00o.OooO00o();
        }
        return o000oooo2;
    }

    public final boolean OooO0oo() {
        boolean z;
        synchronized (this.lock) {
            z = !this.pendingStreams.isEmpty();
        }
        return z;
    }

    public final C9619OooOooO R7N8DF4OVS(o000OOo o000ooo, o0OO00O o0oo00o, C7611OyIbF7L6XB oyIbF7L6XB, C7562OooOO0O[] oooOO0OArr) {
        C9619OooOooO oooooo;
        try {
            C9687o000Oooo o000oooo = new C9687o000Oooo(o000ooo, o0oo00o, oyIbF7L6XB);
            C7610Ooooooo ooooooo = null;
            long j = -1;
            while (true) {
                synchronized (this.lock) {
                    C7622o0000oO o0000oo = this.shutdownStatus;
                    if (o0000oo == null) {
                        C7610Ooooooo ooooooo2 = this.lastPicker;
                        if (ooooooo2 != null) {
                            if (ooooooo != null && j == this.lastPickerVersion) {
                                oooooo = OooO0oO(o000oooo, oooOO0OArr);
                                break;
                            }
                            j = this.lastPickerVersion;
                            Oooo000 cWbN6pumKk = oo000o.cWbN6pumKk(ooooooo2.HISPj7KHQ7(o000oooo), oyIbF7L6XB.OooO00o());
                            if (cWbN6pumKk != null) {
                                oooooo = cWbN6pumKk.R7N8DF4OVS(o000oooo.eyd3OXAZgV(), o000oooo.Wja3o2vx62(), o000oooo.HISPj7KHQ7(), oooOO0OArr);
                                break;
                            }
                            ooooooo = ooooooo2;
                        } else {
                            oooooo = OooO0oO(o000oooo, oooOO0OArr);
                            break;
                        }
                    } else {
                        oooooo = new C9645Oooooo(o0000oo, oooOO0OArr);
                        break;
                    }
                }
            }
            this.syncContext.HISPj7KHQ7();
            return oooooo;
        } catch (Throwable th) {
            this.syncContext.HISPj7KHQ7();
            throw th;
        }
    }

    public final C7595OoooO0O Wja3o2vx62() {
        return this.logId;
    }

    public final Runnable cWbN6pumKk(C9684o000Ooo o000ooo) {
        this.listener = o000ooo;
        C3471R7N8DF4OVS r7n8df4ovs = (C3471R7N8DF4OVS) o000ooo;
        this.reportTransportInUse = new C9634OoooOO0(r7n8df4ovs, 0);
        this.reportTransportNotInUse = new C9634OoooOO0(r7n8df4ovs, 1);
        this.reportTransportTerminated = new C9634OoooOO0(r7n8df4ovs, 2);
        return null;
    }
}
