package oOOO0O0O.oOo0000O;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import io.grpc.internal.ClientStreamListener$RpcProgress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.OooOOoo.OooO0O0;
import oOOO0O0O.OoooO00.BsUTWEAMAI;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7566OooOOOO;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7575OooOo0o;
import oOOO0O0O.oO00ooOo.C7576OooOoO;
import oOOO0O0O.oO00ooOo.C7588Oooo0o;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o0000OO0;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o00oO0O;
import oOOO0O0O.oO00ooOo.o0OO00O;
import oOOO0O0O.oO00ooOo.o0ooOOo;
import oOOO0O0O.oO00oooo.C7661HISPj7KHQ7;

public abstract class o0O0ooO implements C9619OooOooO {
    /* access modifiers changed from: private */
    public static final C7622o0000oO CANCELLED_BECAUSE_COMMITTED = C7622o0000oO.Wja3o2vx62.OooO0OO("Stream thrown away because RetriableStream committed");
    public static final o00oO0O o0000OO;
    public static final o00oO0O o0000OO0;
    /* access modifiers changed from: private */
    public static Random random = new Random();
    /* access modifiers changed from: private */
    public final Executor callExecutor;
    private C7622o0000oO cancellationStatus;
    /* access modifiers changed from: private */
    public final long channelBufferLimit;
    /* access modifiers changed from: private */
    public final C9702o000oo channelBufferUsed;
    /* access modifiers changed from: private */
    public final o0Oo0oo closedSubstreamsInsight = new o0Oo0oo();
    private final o0OO00O headers;
    /* access modifiers changed from: private */
    public final o00oO0O hedgingPolicy;
    /* access modifiers changed from: private */
    public final AtomicInteger inFlightSubStreams = new AtomicInteger();
    /* access modifiers changed from: private */
    public boolean isClosed;
    /* access modifiers changed from: private */
    public final boolean isHedging;
    /* access modifiers changed from: private */
    public final Executor listenerSerializeExecutor = new o0000OO0(new Object());
    /* access modifiers changed from: private */
    public final AtomicInteger localOnlyTransparentRetries = new AtomicInteger();
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    /* access modifiers changed from: private */
    public C9620OooOooo masterListener;
    /* access modifiers changed from: private */
    public final o000OOo method;
    /* access modifiers changed from: private */
    public long nextBackoffIntervalNanos;
    /* access modifiers changed from: private */
    public final AtomicBoolean noMoreTransparentRetry = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final long perRpcBufferLimit;
    /* access modifiers changed from: private */
    public long perRpcBufferUsed;
    /* access modifiers changed from: private */
    public final C9727o00oOoo retryPolicy;
    /* access modifiers changed from: private */
    public C9709o000ooOO savedCloseMasterListenerReason;
    /* access modifiers changed from: private */
    public final ScheduledExecutorService scheduledExecutorService;
    /* access modifiers changed from: private */
    public C9708o000ooO0 scheduledHedging;
    /* access modifiers changed from: private */
    public C9708o000ooO0 scheduledRetry;
    /* access modifiers changed from: private */
    public volatile C9710o000ooo state = new C9710o000ooo(new ArrayList(8), Collections.emptyList(), (Collection) null, (o00) null, false, false, false, 0);
    /* access modifiers changed from: private */
    public final o00O0000 throttle;

    static {
        C7588Oooo0o oooo0o = o0OO00O.HISPj7KHQ7;
        int i = o0ooOOo.HISPj7KHQ7;
        o0000OO0 = new o00oO0O("grpc-previous-rpc-attempts", oooo0o);
        o0000OO = new o00oO0O("grpc-retry-pushback-ms", oooo0o);
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Thread$UncaughtExceptionHandler, java.lang.Object] */
    public o0O0ooO(o000OOo o000ooo, o0OO00O o0oo00o, C9702o000oo o000oo, long j, long j2, Executor executor, ScheduledExecutorService scheduledExecutorService2, C9727o00oOoo o00oooo, o00oO0O o00oo0o, o00O0000 o00o0000) {
        C9727o00oOoo o00oooo2 = o00oooo;
        o00oO0O o00oo0o2 = o00oo0o;
        this.method = o000ooo;
        this.channelBufferUsed = o000oo;
        this.perRpcBufferLimit = j;
        this.channelBufferLimit = j2;
        this.callExecutor = executor;
        this.scheduledExecutorService = scheduledExecutorService2;
        this.headers = o0oo00o;
        this.retryPolicy = o00oooo2;
        if (o00oooo2 != null) {
            this.nextBackoffIntervalNanos = o00oooo2.Wja3o2vx62;
        }
        this.hedgingPolicy = o00oo0o2;
        boolean z = true;
        C5505OooOOO0.Oooo0oO(o00oooo2 == null || o00oo0o2 == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.isHedging = o00oo0o2 == null ? false : z;
        this.throttle = o00o0000;
    }

    public static void OooO0o(o0O0ooO o0o0ooo, o00 o00) {
        OooO0O0 Oooo0OO = o0o0ooo.Oooo0OO(o00);
        if (Oooo0OO != null) {
            o0o0ooo.callExecutor.execute(Oooo0OO);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002a, code lost:
        if (r1 == null) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002c, code lost:
        r1.cancel(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0030, code lost:
        r2.HISPj7KHQ7(r4.scheduledExecutorService.schedule(new oOOO0O0O.oOo0000O.oo0o0Oo(5, r4, r2), (long) r5.intValue(), java.util.concurrent.TimeUnit.MILLISECONDS));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void OooOo00(oOOO0O0O.oOo0000O.o0O0ooO r4, java.lang.Integer r5) {
        /*
            r4.getClass()
            if (r5 != 0) goto L_0x0006
            goto L_0x0046
        L_0x0006:
            int r0 = r5.intValue()
            if (r0 >= 0) goto L_0x0010
            r4.Oooo0oo()
            goto L_0x0046
        L_0x0010:
            java.lang.Object r0 = r4.lock
            monitor-enter(r0)
            oOOO0O0O.oOo0000O.o000ooO0 r1 = r4.scheduledHedging     // Catch:{ all -> 0x0019 }
            if (r1 != 0) goto L_0x001b
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            goto L_0x0046
        L_0x0019:
            r4 = move-exception
            goto L_0x0047
        L_0x001b:
            r2 = 1
            r1.eyd3OXAZgV = r2     // Catch:{ all -> 0x0019 }
            java.util.concurrent.Future r1 = r1.Wja3o2vx62     // Catch:{ all -> 0x0019 }
            oOOO0O0O.oOo0000O.o000ooO0 r2 = new oOOO0O0O.oOo0000O.o000ooO0     // Catch:{ all -> 0x0019 }
            java.lang.Object r3 = r4.lock     // Catch:{ all -> 0x0019 }
            r2.<init>(r3)     // Catch:{ all -> 0x0019 }
            r4.scheduledHedging = r2     // Catch:{ all -> 0x0019 }
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            if (r1 == 0) goto L_0x0030
            r0 = 0
            r1.cancel(r0)
        L_0x0030:
            java.util.concurrent.ScheduledExecutorService r0 = r4.scheduledExecutorService
            oOOO0O0O.oOo0000O.oo0o0Oo r1 = new oOOO0O0O.oOo0000O.oo0o0Oo
            r3 = 5
            r1.<init>(r3, r4, r2)
            int r4 = r5.intValue()
            long r4 = (long) r4
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.util.concurrent.ScheduledFuture r4 = r0.schedule(r1, r4, r3)
            r2.HISPj7KHQ7(r4)
        L_0x0046:
            return
        L_0x0047:
            monitor-exit(r0)     // Catch:{ all -> 0x0019 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.o0O0ooO.OooOo00(oOOO0O0O.oOo0000O.o0O0ooO, java.lang.Integer):void");
    }

    public final void BsUTWEAMAI(C7566OooOOOO oooOOOO) {
        Oooo0o(new C9696o000o0o(oooOOOO, 1));
    }

    public final void DxDJysLV5r(int i) {
        Oooo0o(new C9701o000oOoo(i, 0));
    }

    public final void OooO(String str) {
        Oooo0o(new C9696o000o0o(str, 0));
    }

    public final void OooO00o(o0Oo0oo o0oo0oo) {
        C9710o000ooo o000ooo;
        synchronized (this.lock) {
            o0oo0oo.Wja3o2vx62("closed", this.closedSubstreamsInsight);
            o000ooo = this.state;
        }
        if (o000ooo.R7N8DF4OVS != null) {
            o0Oo0oo o0oo0oo2 = new o0Oo0oo();
            o000ooo.R7N8DF4OVS.HISPj7KHQ7.OooO00o(o0oo0oo2);
            o0oo0oo.Wja3o2vx62("committed", o0oo0oo2);
            return;
        }
        o0Oo0oo o0oo0oo3 = new o0Oo0oo();
        for (o00 o00 : o000ooo.eyd3OXAZgV) {
            o0Oo0oo o0oo0oo4 = new o0Oo0oo();
            o00.HISPj7KHQ7.OooO00o(o0oo0oo4);
            o0oo0oo3.HISPj7KHQ7(o0oo0oo4);
        }
        o0oo0oo.Wja3o2vx62(MRAIDPresenter.OPEN, o0oo0oo3);
    }

    public final void OooO0O0() {
        Oooo0o(new C9698o000o0oO(2));
    }

    public final void OooO0OO(boolean z) {
        Oooo0o(new C9699o000o0oo(z));
    }

    public final void OooOO0(C7575OooOo0o oooOo0o) {
        Oooo0o(new C9696o000o0o(oooOo0o, 2));
    }

    public final void OooOO0O() {
        Oooo0o(new C9698o000o0oO(1));
    }

    public final void OooOO0o(C7576OooOoO oooOoO) {
        Oooo0o(new C9696o000o0o(oooOoO, 3));
    }

    public final void OooOOO(C7661HISPj7KHQ7 hISPj7KHQ7) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r2.hedgingPolicy.HISPj7KHQ7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean Oooo(oOOO0O0O.oOo0000O.C9710o000ooo r3) {
        /*
            r2 = this;
            oOOO0O0O.oOo0000O.o00 r0 = r3.R7N8DF4OVS
            if (r0 != 0) goto L_0x0012
            oOOO0O0O.oOo0000O.o00oO0O r0 = r2.hedgingPolicy
            int r0 = r0.HISPj7KHQ7
            int r1 = r3.BsUTWEAMAI
            if (r1 >= r0) goto L_0x0012
            boolean r3 = r3.SJowARcXwM
            if (r3 != 0) goto L_0x0012
            r3 = 1
            goto L_0x0013
        L_0x0012:
            r3 = 0
        L_0x0013:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.o0O0ooO.Oooo(oOOO0O0O.oOo0000O.o000ooo):boolean");
    }

    public final OooO0O0 Oooo0OO(o00 o00) {
        boolean z;
        Set set;
        List list;
        Future future;
        Future future2;
        synchronized (this.lock) {
            try {
                if (this.state.R7N8DF4OVS != null) {
                    return null;
                }
                Collection collection = this.state.eyd3OXAZgV;
                C9710o000ooo o000ooo = this.state;
                C5505OooOOO0.OoooOoO(o000ooo.R7N8DF4OVS == null, "Already committed");
                if (o000ooo.eyd3OXAZgV.contains(o00)) {
                    list = null;
                    set = Collections.singleton(o00);
                    z = true;
                } else {
                    set = Collections.emptyList();
                    z = false;
                    list = o000ooo.Wja3o2vx62;
                }
                this.state = new C9710o000ooo(list, set, o000ooo.DxDJysLV5r, o00, o000ooo.cWbN6pumKk, z, o000ooo.SJowARcXwM, o000ooo.BsUTWEAMAI);
                this.channelBufferUsed.HISPj7KHQ7(-this.perRpcBufferUsed);
                C9708o000ooO0 o000ooo0 = this.scheduledRetry;
                if (o000ooo0 != null) {
                    o000ooo0.eyd3OXAZgV = true;
                    Future future3 = o000ooo0.Wja3o2vx62;
                    this.scheduledRetry = null;
                    future = future3;
                } else {
                    future = null;
                }
                C9708o000ooO0 o000ooo02 = this.scheduledHedging;
                if (o000ooo02 != null) {
                    o000ooo02.eyd3OXAZgV = true;
                    future2 = o000ooo02.Wja3o2vx62;
                    this.scheduledHedging = null;
                } else {
                    future2 = null;
                }
                OooO0O0 oooO0O0 = new OooO0O0(this, collection, o00, future, future2, 2);
                return oooO0O0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Oooo0o(C9705o000oo0O o000oo0o) {
        Collection<o00> collection;
        synchronized (this.lock) {
            try {
                if (!this.state.HISPj7KHQ7) {
                    this.state.Wja3o2vx62.add(o000oo0o);
                }
                collection = this.state.eyd3OXAZgV;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        for (o00 HISPj7KHQ7 : collection) {
            o000oo0o.HISPj7KHQ7(HISPj7KHQ7);
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final o00 Oooo0o0(int i, boolean z) {
        int i2;
        do {
            i2 = this.inFlightSubStreams.get();
            if (i2 < 0) {
                return null;
            }
        } while (!this.inFlightSubStreams.compareAndSet(i2, i2 + 1));
        o00 o00 = new o00(i);
        C9703o000oo0 o000oo0 = new C9703o000oo0(new C9706o000oo0o(this, o00));
        o0OO00O o0oo00o = this.headers;
        ? obj = new Object();
        obj.R7N8DF4OVS(o0oo00o);
        if (i > 0) {
            obj.cWbN6pumKk(o0000OO0, String.valueOf(i));
        }
        o0000O o0000o = (o0000O) this;
        C7611OyIbF7L6XB OooO0Oo = o0000o.o0000OOo.OooO0Oo(o000oo0);
        C7562OooOO0O[] DxDJysLV5r = oo000o.DxDJysLV5r(OooO0Oo, obj, i, z);
        o000OOo o000ooo = o0000o.o0000OOO;
        Oooo000 HISPj7KHQ7 = o0000o.o0000Oo.HISPj7KHQ7(new C9687o000Oooo(o000ooo, obj, OooO0Oo));
        C7573OooOo00 oooOo00 = o0000o.o0000Oo0;
        C7573OooOo00 HISPj7KHQ72 = oooOo00.HISPj7KHQ7();
        try {
            C9619OooOooO R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS(o000ooo, obj, OooO0Oo, DxDJysLV5r);
            oooOo00.eyd3OXAZgV(HISPj7KHQ72);
            o00.HISPj7KHQ7 = R7N8DF4OVS;
            return o00;
        } catch (Throwable th) {
            oooOo00.eyd3OXAZgV(HISPj7KHQ72);
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x008d, code lost:
        r0 = r3.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0095, code lost:
        if (r0.hasNext() == false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0097, code lost:
        r4 = (oOOO0O0O.oOo0000O.C9705o000oo0O) r0.next();
        r4.HISPj7KHQ7(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00a2, code lost:
        if ((r4 instanceof oOOO0O0O.oOo0000O.C9711o000ooo0) == false) goto L_0x00a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00a4, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00a5, code lost:
        r4 = r8.state;
        r5 = r4.R7N8DF4OVS;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00a9, code lost:
        if (r5 == null) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00ab, code lost:
        if (r5 == r9) goto L_0x00ae;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00b0, code lost:
        if (r4.cWbN6pumKk == false) goto L_0x0091;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Oooo0oO(oOOO0O0O.oOo0000O.o00 r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
        L_0x0004:
            java.lang.Object r4 = r8.lock
            monitor-enter(r4)
            oOOO0O0O.oOo0000O.o000ooo r5 = r8.state     // Catch:{ all -> 0x0011 }
            oOOO0O0O.oOo0000O.o00 r6 = r5.R7N8DF4OVS     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x0014
            if (r6 == r9) goto L_0x0014
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
            goto L_0x0038
        L_0x0011:
            r9 = move-exception
            goto L_0x00b5
        L_0x0014:
            boolean r6 = r5.cWbN6pumKk     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x001a
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
            goto L_0x0038
        L_0x001a:
            java.util.List r6 = r5.Wja3o2vx62     // Catch:{ all -> 0x0011 }
            int r6 = r6.size()     // Catch:{ all -> 0x0011 }
            if (r0 != r6) goto L_0x0060
            oOOO0O0O.oOo0000O.o000ooo r0 = r5.BsUTWEAMAI(r9)     // Catch:{ all -> 0x0011 }
            r8.state = r0     // Catch:{ all -> 0x0011 }
            boolean r0 = r8.isReady()     // Catch:{ all -> 0x0011 }
            if (r0 != 0) goto L_0x0030
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
            return
        L_0x0030:
            oOOO0O0O.o0OOO0O0.Wja3o2vx62 r1 = new oOOO0O0O.o0OOO0O0.Wja3o2vx62     // Catch:{ all -> 0x0011 }
            r0 = 25
            r1.<init>(r8, r0)     // Catch:{ all -> 0x0011 }
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
        L_0x0038:
            if (r1 == 0) goto L_0x0040
            java.util.concurrent.Executor r9 = r8.listenerSerializeExecutor
            r9.execute(r1)
            return
        L_0x0040:
            if (r2 != 0) goto L_0x004f
            oOOO0O0O.oOo0000O.OooOooO r0 = r9.HISPj7KHQ7
            oOOO0O0O.o0OOOOOo.HISPj7KHQ7 r1 = new oOOO0O0O.o0OOOOOo.HISPj7KHQ7
            r2 = 20
            r3 = 0
            r1.<init>(r8, r2, r9, r3)
            r0.cWbN6pumKk(r1)
        L_0x004f:
            oOOO0O0O.oOo0000O.OooOooO r0 = r9.HISPj7KHQ7
            oOOO0O0O.oOo0000O.o000ooo r1 = r8.state
            oOOO0O0O.oOo0000O.o00 r1 = r1.R7N8DF4OVS
            if (r1 != r9) goto L_0x005a
            oOOO0O0O.oO00ooOo.o0000oO r9 = r8.cancellationStatus
            goto L_0x005c
        L_0x005a:
            oOOO0O0O.oO00ooOo.o0000oO r9 = CANCELLED_BECAUSE_COMMITTED
        L_0x005c:
            r0.SJowARcXwM(r9)
            return
        L_0x0060:
            boolean r6 = r9.Wja3o2vx62     // Catch:{ all -> 0x0011 }
            if (r6 == 0) goto L_0x0066
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
            return
        L_0x0066:
            int r6 = r0 + 128
            java.util.List r7 = r5.Wja3o2vx62     // Catch:{ all -> 0x0011 }
            int r7 = r7.size()     // Catch:{ all -> 0x0011 }
            int r6 = java.lang.Math.min(r6, r7)     // Catch:{ all -> 0x0011 }
            if (r3 != 0) goto L_0x0080
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0011 }
            java.util.List r5 = r5.Wja3o2vx62     // Catch:{ all -> 0x0011 }
            java.util.List r0 = r5.subList(r0, r6)     // Catch:{ all -> 0x0011 }
            r3.<init>(r0)     // Catch:{ all -> 0x0011 }
            goto L_0x008c
        L_0x0080:
            r3.clear()     // Catch:{ all -> 0x0011 }
            java.util.List r5 = r5.Wja3o2vx62     // Catch:{ all -> 0x0011 }
            java.util.List r0 = r5.subList(r0, r6)     // Catch:{ all -> 0x0011 }
            r3.addAll(r0)     // Catch:{ all -> 0x0011 }
        L_0x008c:
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
            java.util.Iterator r0 = r3.iterator()
        L_0x0091:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x00b2
            java.lang.Object r4 = r0.next()
            oOOO0O0O.oOo0000O.o000oo0O r4 = (oOOO0O0O.oOo0000O.C9705o000oo0O) r4
            r4.HISPj7KHQ7(r9)
            boolean r4 = r4 instanceof oOOO0O0O.oOo0000O.C9711o000ooo0
            if (r4 == 0) goto L_0x00a5
            r2 = 1
        L_0x00a5:
            oOOO0O0O.oOo0000O.o000ooo r4 = r8.state
            oOOO0O0O.oOo0000O.o00 r5 = r4.R7N8DF4OVS
            if (r5 == 0) goto L_0x00ae
            if (r5 == r9) goto L_0x00ae
            goto L_0x00b2
        L_0x00ae:
            boolean r4 = r4.cWbN6pumKk
            if (r4 == 0) goto L_0x0091
        L_0x00b2:
            r0 = r6
            goto L_0x0004
        L_0x00b5:
            monitor-exit(r4)     // Catch:{ all -> 0x0011 }
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.o0O0ooO.Oooo0oO(oOOO0O0O.oOo0000O.o00):void");
    }

    public final void Oooo0oo() {
        Future future;
        synchronized (this.lock) {
            try {
                C9708o000ooO0 o000ooo0 = this.scheduledHedging;
                future = null;
                if (o000ooo0 != null) {
                    o000ooo0.eyd3OXAZgV = true;
                    Future future2 = o000ooo0.Wja3o2vx62;
                    this.scheduledHedging = null;
                    future = future2;
                }
                C9710o000ooo o000ooo = this.state;
                if (!o000ooo.SJowARcXwM) {
                    o000ooo = new C9710o000ooo(o000ooo.Wja3o2vx62, o000ooo.eyd3OXAZgV, o000ooo.DxDJysLV5r, o000ooo.R7N8DF4OVS, o000ooo.cWbN6pumKk, o000ooo.HISPj7KHQ7, true, o000ooo.BsUTWEAMAI);
                }
                this.state = o000ooo;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    public final void OoooO0(Object obj) {
        C9710o000ooo o000ooo = this.state;
        if (o000ooo.HISPj7KHQ7) {
            o000ooo.R7N8DF4OVS.HISPj7KHQ7.OooOOO(this.method.cWbN6pumKk(obj));
        } else {
            Oooo0o(new C9704o000oo00(this, obj));
        }
    }

    public final void OoooO00(C7622o0000oO o0000oo, ClientStreamListener$RpcProgress clientStreamListener$RpcProgress, o0OO00O o0oo00o) {
        this.savedCloseMasterListenerReason = new C9709o000ooOO(o0000oo, clientStreamListener$RpcProgress, o0oo00o);
        if (this.inFlightSubStreams.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.listenerSerializeExecutor.execute(new BsUTWEAMAI(this, o0000oo, clientStreamListener$RpcProgress, o0oo00o, 6));
        }
    }

    public final void R7N8DF4OVS(int i) {
        Oooo0o(new C9701o000oOoo(i, 1));
    }

    /* JADX WARNING: type inference failed for: r1v10, types: [java.lang.Object, oOOO0O0O.oO00ooOo.o0OO00O] */
    public final void SJowARcXwM(C7622o0000oO o0000oo) {
        o00 o00;
        o00 o002 = new o00(0);
        o002.HISPj7KHQ7 = new C9674o000O0oo(0);
        OooO0O0 Oooo0OO = Oooo0OO(o002);
        if (Oooo0OO != null) {
            synchronized (this.lock) {
                this.state = this.state.BsUTWEAMAI(o002);
            }
            Oooo0OO.run();
            OoooO00(o0000oo, ClientStreamListener$RpcProgress.PROCESSED, new Object());
            return;
        }
        synchronized (this.lock) {
            try {
                if (this.state.eyd3OXAZgV.contains(this.state.R7N8DF4OVS)) {
                    o00 = this.state.R7N8DF4OVS;
                } else {
                    this.cancellationStatus = o0000oo;
                    o00 = null;
                }
                C9710o000ooo o000ooo = this.state;
                this.state = new C9710o000ooo(o000ooo.Wja3o2vx62, o000ooo.eyd3OXAZgV, o000ooo.DxDJysLV5r, o000ooo.R7N8DF4OVS, true, o000ooo.HISPj7KHQ7, o000ooo.SJowARcXwM, o000ooo.BsUTWEAMAI);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (o00 != null) {
            o00.HISPj7KHQ7.SJowARcXwM(o0000oo);
        }
    }

    public final void cWbN6pumKk(C9620OooOooo oooOooo) {
        C7622o0000oO o0000oo;
        C9708o000ooO0 o000ooo0;
        o00O0000 o00o0000;
        this.masterListener = oooOooo;
        o0000O o0000o = (o0000O) this;
        C9665o0000oO0 OooOO0O = o0000o.o0000Oo.Wja3o2vx62.uncommittedRetriableStreamsRegistry;
        synchronized (OooOO0O.HISPj7KHQ7) {
            try {
                o0000oo = OooOO0O.eyd3OXAZgV;
                o000ooo0 = null;
                if (o0000oo == null) {
                    OooOO0O.Wja3o2vx62.add(o0000o);
                    o0000oo = null;
                }
            } finally {
                while (true) {
                }
            }
        }
        if (o0000oo != null) {
            SJowARcXwM(o0000oo);
            return;
        }
        synchronized (this.lock) {
            this.state.Wja3o2vx62.add(new C9711o000ooo0(this));
        }
        o00 Oooo0o0 = Oooo0o0(0, false);
        if (Oooo0o0 != null) {
            if (this.isHedging) {
                synchronized (this.lock) {
                    try {
                        this.state = this.state.HISPj7KHQ7(Oooo0o0);
                        if (Oooo(this.state) && ((o00o0000 = this.throttle) == null || o00o0000.DxDJysLV5r.get() > o00o0000.Wja3o2vx62)) {
                            o000ooo0 = new C9708o000ooO0(this.lock);
                            this.scheduledHedging = o000ooo0;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                if (o000ooo0 != null) {
                    o000ooo0.HISPj7KHQ7(this.scheduledExecutorService.schedule(new oo0o0Oo(5, this, o000ooo0), this.hedgingPolicy.Wja3o2vx62, TimeUnit.NANOSECONDS));
                }
            }
            Oooo0oO(Oooo0o0);
        }
    }

    public final void flush() {
        C9710o000ooo o000ooo = this.state;
        if (o000ooo.HISPj7KHQ7) {
            o000ooo.R7N8DF4OVS.HISPj7KHQ7.flush();
        } else {
            Oooo0o(new C9698o000o0oO(0));
        }
    }

    public final boolean isReady() {
        for (o00 o00 : this.state.eyd3OXAZgV) {
            if (o00.HISPj7KHQ7.isReady()) {
                return true;
            }
        }
        return false;
    }

    public final void request() {
        C9710o000ooo o000ooo = this.state;
        if (o000ooo.HISPj7KHQ7) {
            o000ooo.R7N8DF4OVS.HISPj7KHQ7.request();
        } else {
            Oooo0o(new C9698o000o0oO(3));
        }
    }
}
