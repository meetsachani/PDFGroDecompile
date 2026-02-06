package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o0O00OO.C3617OooOOOo;
import oOOO0O0O.o0O00OO.C3618OooOOo;
import oOOO0O0O.o0O00OO.C3620OooOOoo;
import oOOO0O0O.o0O00OO.C3622OooOo0O;
import oOOO0O0O.o0O00OO.C3623OooOo0o;
import oOOO0O0O.o0O00OO.C3627OooOoo;
import oOOO0O0O.o0O00OO.OooO0O0;
import oOOO0O0O.o0O00OO.OooOOO;
import oOOO0O0O.o0O00OO.OooOOOO;
import oOOO0O0O.o0O0O0oO.C3767cWbN6pumKk;
import oOOO0O0O.o0O0OO.C3783Wja3o2vx62;
import oOOO0O0O.o0O0OO.C3784cWbN6pumKk;
import oOOO0O0O.o0O0OO.C3785eyd3OXAZgV;
import oOOO0O0O.o0OoO00O.C4724BsUTWEAMAI;
import oOOO0O0O.o0oO0Ooo.C4819cWbN6pumKk;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class DxDJysLV5r implements OooO0O0, C3785eyd3OXAZgV {
    private static final C3617OooOOOo DEFAULT_FACTORY = new Object();
    private final C4819cWbN6pumKk animationExecutor;
    private Wja3o2vx62 decodeJob;
    private final C4819cWbN6pumKk diskCacheExecutor;
    private final C3620OooOOoo engineJobListener;
    private final C3617OooOOOo engineResourceFactory;
    private boolean hasLoadFailed;
    private boolean hasResource;
    private boolean isCacheable;
    private volatile boolean isCancelled;
    private boolean isLoadedFromAlternateCacheKey;
    private C4724BsUTWEAMAI key;
    public DataSource o0000OO;
    public final C3618OooOOo o0000OO0 = new C3618OooOOo(new ArrayList(2));
    public GlideException o0000OOO;
    public C3623OooOo0o o0000OOo;
    private boolean onlyRetrieveFromCache;
    private final AtomicInteger pendingCallbacks = new AtomicInteger();
    private final C1502DxDJysLV5r pool;
    private C3627OooOoo resource;
    private final C3622OooOo0O resourceListener;
    private final C4819cWbN6pumKk sourceExecutor;
    private final C4819cWbN6pumKk sourceUnlimitedExecutor;
    private final C3784cWbN6pumKk stateVerifier = new Object();
    private boolean useAnimationPool;
    private boolean useUnlimitedSourceGeneratorPool;

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0OO.cWbN6pumKk] */
    public DxDJysLV5r(C4819cWbN6pumKk cwbn6pumkk, C4819cWbN6pumKk cwbn6pumkk2, C4819cWbN6pumKk cwbn6pumkk3, C4819cWbN6pumKk cwbn6pumkk4, C3620OooOOoo oooOOoo, C3622OooOo0O oooOo0O, C3783Wja3o2vx62 wja3o2vx62) {
        C3617OooOOOo oooOOOo = DEFAULT_FACTORY;
        this.diskCacheExecutor = cwbn6pumkk;
        this.sourceExecutor = cwbn6pumkk2;
        this.sourceUnlimitedExecutor = cwbn6pumkk3;
        this.animationExecutor = cwbn6pumkk4;
        this.engineJobListener = oooOOoo;
        this.resourceListener = oooOo0O;
        this.pool = wja3o2vx62;
        this.engineResourceFactory = oooOOOo;
    }

    public final C4819cWbN6pumKk BsUTWEAMAI() {
        return this.useUnlimitedSourceGeneratorPool ? this.sourceUnlimitedExecutor : this.useAnimationPool ? this.animationExecutor : this.sourceExecutor;
    }

    public final void DxDJysLV5r() {
        C3623OooOo0o oooOo0o;
        synchronized (this) {
            try {
                this.stateVerifier.Wja3o2vx62();
                C8368OooOo0o.OooOOOO(SJowARcXwM(), "Not yet complete!");
                int decrementAndGet = this.pendingCallbacks.decrementAndGet();
                C8368OooOo0o.OooOOOO(decrementAndGet >= 0, "Can't decrement below 0");
                if (decrementAndGet == 0) {
                    oooOo0o = this.o0000OOo;
                    OooO0OO();
                } else {
                    oooOo0o = null;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (oooOo0o != null) {
            oooOo0o.R7N8DF4OVS();
        }
    }

    public final synchronized void HISPj7KHQ7(C3767cWbN6pumKk cwbn6pumkk, Executor executor) {
        try {
            this.stateVerifier.Wja3o2vx62();
            this.o0000OO0.HISPj7KHQ7(cwbn6pumkk, executor);
            if (this.hasResource) {
                R7N8DF4OVS(1);
                executor.execute(new OooOOOO(this, cwbn6pumkk));
            } else if (this.hasLoadFailed) {
                R7N8DF4OVS(1);
                executor.execute(new eyd3OXAZgV(this, cwbn6pumkk));
            } else {
                C8368OooOo0o.OooOOOO(!this.isCancelled, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0056, code lost:
        ((oOOO0O0O.o0O00OO.OooOOO) r6.engineJobListener).BsUTWEAMAI(r6, r7, r9);
        r7 = r8.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0065, code lost:
        if (r7.hasNext() == false) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0067, code lost:
        r8 = (oOOO0O0O.o0O00OO.C3619OooOOo0) r7.next();
        r8.Wja3o2vx62.execute(new oOOO0O0O.o0O00OO.OooOOOO(r6, r8.HISPj7KHQ7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007a, code lost:
        DxDJysLV5r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(oOOO0O0O.o0O00OO.C3627OooOoo r7, com.bumptech.glide.load.DataSource r8, boolean r9) {
        /*
            r6 = this;
            monitor-enter(r6)
            r6.resource = r7     // Catch:{ all -> 0x0090 }
            r6.o0000OO = r8     // Catch:{ all -> 0x0090 }
            r6.isLoadedFromAlternateCacheKey = r9     // Catch:{ all -> 0x0090 }
            monitor-exit(r6)     // Catch:{ all -> 0x0090 }
            monitor-enter(r6)
            oOOO0O0O.o0O0OO.cWbN6pumKk r7 = r6.stateVerifier     // Catch:{ all -> 0x001c }
            r7.Wja3o2vx62()     // Catch:{ all -> 0x001c }
            boolean r7 = r6.isCancelled     // Catch:{ all -> 0x001c }
            if (r7 == 0) goto L_0x001e
            oOOO0O0O.o0O00OO.OooOoo r7 = r6.resource     // Catch:{ all -> 0x001c }
            r7.HISPj7KHQ7()     // Catch:{ all -> 0x001c }
            r6.OooO0OO()     // Catch:{ all -> 0x001c }
            monitor-exit(r6)     // Catch:{ all -> 0x001c }
            goto L_0x007d
        L_0x001c:
            r7 = move-exception
            goto L_0x008e
        L_0x001e:
            oOOO0O0O.o0O00OO.OooOOo r7 = r6.o0000OO0     // Catch:{ all -> 0x001c }
            boolean r7 = r7.isEmpty()     // Catch:{ all -> 0x001c }
            if (r7 != 0) goto L_0x0086
            boolean r7 = r6.hasResource     // Catch:{ all -> 0x001c }
            if (r7 != 0) goto L_0x007e
            oOOO0O0O.o0O00OO.OooOOOo r7 = r6.engineResourceFactory     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOoo r1 = r6.resource     // Catch:{ all -> 0x001c }
            boolean r2 = r6.isCacheable     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r4 = r6.key     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOo0O r5 = r6.resourceListener     // Catch:{ all -> 0x001c }
            r7.getClass()     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOo0o r7 = new oOOO0O0O.o0O00OO.OooOo0o     // Catch:{ all -> 0x001c }
            r3 = 1
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x001c }
            r6.o0000OOo = r7     // Catch:{ all -> 0x001c }
            r7 = 1
            r6.hasResource = r7     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOOo r8 = r6.o0000OO0     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOOo r8 = r8.DxDJysLV5r()     // Catch:{ all -> 0x001c }
            int r9 = r8.size()     // Catch:{ all -> 0x001c }
            int r9 = r9 + r7
            r6.R7N8DF4OVS(r9)     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r7 = r6.key     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOo0o r9 = r6.o0000OOo     // Catch:{ all -> 0x001c }
            monitor-exit(r6)     // Catch:{ all -> 0x001c }
            oOOO0O0O.o0O00OO.OooOOoo r0 = r6.engineJobListener
            oOOO0O0O.o0O00OO.OooOOO r0 = (oOOO0O0O.o0O00OO.OooOOO) r0
            r0.BsUTWEAMAI(r6, r7, r9)
            java.util.Iterator r7 = r8.iterator()
        L_0x0061:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L_0x007a
            java.lang.Object r8 = r7.next()
            oOOO0O0O.o0O00OO.OooOOo0 r8 = (oOOO0O0O.o0O00OO.C3619OooOOo0) r8
            java.util.concurrent.Executor r9 = r8.Wja3o2vx62
            oOOO0O0O.o0O00OO.OooOOOO r0 = new oOOO0O0O.o0O00OO.OooOOOO
            oOOO0O0O.o0O0O0oO.cWbN6pumKk r8 = r8.HISPj7KHQ7
            r0.<init>(r6, r8)
            r9.execute(r0)
            goto L_0x0061
        L_0x007a:
            r6.DxDJysLV5r()
        L_0x007d:
            return
        L_0x007e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x001c }
            java.lang.String r8 = "Already have resource"
            r7.<init>(r8)     // Catch:{ all -> 0x001c }
            throw r7     // Catch:{ all -> 0x001c }
        L_0x0086:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException     // Catch:{ all -> 0x001c }
            java.lang.String r8 = "Received a resource without any callbacks to notify"
            r7.<init>(r8)     // Catch:{ all -> 0x001c }
            throw r7     // Catch:{ all -> 0x001c }
        L_0x008e:
            monitor-exit(r6)     // Catch:{ all -> 0x001c }
            throw r7
        L_0x0090:
            r7 = move-exception
            monitor-exit(r6)     // Catch:{ all -> 0x0090 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DxDJysLV5r.OooO00o(oOOO0O0O.o0O00OO.OooOoo, com.bumptech.glide.load.DataSource, boolean):void");
    }

    public final boolean OooO0O0() {
        return this.onlyRetrieveFromCache;
    }

    public final synchronized void OooO0OO() {
        if (this.key != null) {
            this.o0000OO0.clear();
            this.key = null;
            this.o0000OOo = null;
            this.resource = null;
            this.hasLoadFailed = false;
            this.isCancelled = false;
            this.hasResource = false;
            this.isLoadedFromAlternateCacheKey = false;
            this.decodeJob.OooO0o();
            this.decodeJob = null;
            this.o0000OOO = null;
            this.o0000OO = null;
            this.pool.HISPj7KHQ7(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void OooO0Oo(C3767cWbN6pumKk cwbn6pumkk) {
        try {
            this.stateVerifier.Wja3o2vx62();
            this.o0000OO0.BsUTWEAMAI(cwbn6pumkk);
            if (this.o0000OO0.isEmpty()) {
                if (!SJowARcXwM()) {
                    this.isCancelled = true;
                    this.decodeJob.BsUTWEAMAI();
                    ((OooOOO) this.engineJobListener).DxDJysLV5r(this, this.key);
                }
                if (!this.hasResource) {
                    if (this.hasLoadFailed) {
                    }
                }
                if (this.pendingCallbacks.get() == 0) {
                    OooO0OO();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void OooO0o0(Wja3o2vx62 wja3o2vx62) {
        C4819cWbN6pumKk cwbn6pumkk;
        try {
            this.decodeJob = wja3o2vx62;
            DecodeJob$Stage OooO00o = wja3o2vx62.OooO00o(DecodeJob$Stage.INITIALIZE);
            if (OooO00o != DecodeJob$Stage.RESOURCE_CACHE) {
                if (OooO00o != DecodeJob$Stage.DATA_CACHE) {
                    cwbn6pumkk = BsUTWEAMAI();
                    cwbn6pumkk.execute(wja3o2vx62);
                }
            }
            cwbn6pumkk = this.diskCacheExecutor;
            cwbn6pumkk.execute(wja3o2vx62);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0035, code lost:
        ((oOOO0O0O.o0O00OO.OooOOO) r3.engineJobListener).BsUTWEAMAI(r3, r0, (oOOO0O0O.o0O00OO.C3623OooOo0o) null);
        r4 = r1.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0045, code lost:
        if (r4.hasNext() == false) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0047, code lost:
        r0 = (oOOO0O0O.o0O00OO.C3619OooOOo0) r4.next();
        r0.Wja3o2vx62.execute(new com.bumptech.glide.load.engine.eyd3OXAZgV(r3, r0.HISPj7KHQ7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005a, code lost:
        DxDJysLV5r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB(com.bumptech.glide.load.engine.GlideException r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            r3.o0000OOO = r4     // Catch:{ all -> 0x0070 }
            monitor-exit(r3)     // Catch:{ all -> 0x0070 }
            monitor-enter(r3)
            oOOO0O0O.o0O0OO.cWbN6pumKk r4 = r3.stateVerifier     // Catch:{ all -> 0x0013 }
            r4.Wja3o2vx62()     // Catch:{ all -> 0x0013 }
            boolean r4 = r3.isCancelled     // Catch:{ all -> 0x0013 }
            if (r4 == 0) goto L_0x0015
            r3.OooO0OO()     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            goto L_0x005d
        L_0x0013:
            r4 = move-exception
            goto L_0x006e
        L_0x0015:
            oOOO0O0O.o0O00OO.OooOOo r4 = r3.o0000OO0     // Catch:{ all -> 0x0013 }
            boolean r4 = r4.isEmpty()     // Catch:{ all -> 0x0013 }
            if (r4 != 0) goto L_0x0066
            boolean r4 = r3.hasLoadFailed     // Catch:{ all -> 0x0013 }
            if (r4 != 0) goto L_0x005e
            r4 = 1
            r3.hasLoadFailed = r4     // Catch:{ all -> 0x0013 }
            oOOO0O0O.o0OoO00O.BsUTWEAMAI r0 = r3.key     // Catch:{ all -> 0x0013 }
            oOOO0O0O.o0O00OO.OooOOo r1 = r3.o0000OO0     // Catch:{ all -> 0x0013 }
            oOOO0O0O.o0O00OO.OooOOo r1 = r1.DxDJysLV5r()     // Catch:{ all -> 0x0013 }
            int r2 = r1.size()     // Catch:{ all -> 0x0013 }
            int r2 = r2 + r4
            r3.R7N8DF4OVS(r2)     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            oOOO0O0O.o0O00OO.OooOOoo r4 = r3.engineJobListener
            r2 = 0
            oOOO0O0O.o0O00OO.OooOOO r4 = (oOOO0O0O.o0O00OO.OooOOO) r4
            r4.BsUTWEAMAI(r3, r0, r2)
            java.util.Iterator r4 = r1.iterator()
        L_0x0041:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x005a
            java.lang.Object r0 = r4.next()
            oOOO0O0O.o0O00OO.OooOOo0 r0 = (oOOO0O0O.o0O00OO.C3619OooOOo0) r0
            java.util.concurrent.Executor r1 = r0.Wja3o2vx62
            com.bumptech.glide.load.engine.eyd3OXAZgV r2 = new com.bumptech.glide.load.engine.eyd3OXAZgV
            oOOO0O0O.o0O0O0oO.cWbN6pumKk r0 = r0.HISPj7KHQ7
            r2.<init>(r3, r0)
            r1.execute(r2)
            goto L_0x0041
        L_0x005a:
            r3.DxDJysLV5r()
        L_0x005d:
            return
        L_0x005e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            java.lang.String r0 = "Already failed once"
            r4.<init>(r0)     // Catch:{ all -> 0x0013 }
            throw r4     // Catch:{ all -> 0x0013 }
        L_0x0066:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0013 }
            java.lang.String r0 = "Received an exception without any callbacks to notify"
            r4.<init>(r0)     // Catch:{ all -> 0x0013 }
            throw r4     // Catch:{ all -> 0x0013 }
        L_0x006e:
            monitor-exit(r3)     // Catch:{ all -> 0x0013 }
            throw r4
        L_0x0070:
            r4 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0070 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.load.engine.DxDJysLV5r.OyIbF7L6XB(com.bumptech.glide.load.engine.GlideException):void");
    }

    public final synchronized void R7N8DF4OVS(int i) {
        C3623OooOo0o oooOo0o;
        C8368OooOo0o.OooOOOO(SJowARcXwM(), "Not yet complete!");
        if (this.pendingCallbacks.getAndAdd(i) == 0 && (oooOo0o = this.o0000OOo) != null) {
            oooOo0o.Wja3o2vx62();
        }
    }

    public final boolean SJowARcXwM() {
        return this.hasLoadFailed || this.hasResource || this.isCancelled;
    }

    public final C3784cWbN6pumKk Wja3o2vx62() {
        return this.stateVerifier;
    }

    public final synchronized void cWbN6pumKk(C4724BsUTWEAMAI bsUTWEAMAI, boolean z, boolean z2, boolean z3, boolean z4) {
        this.key = bsUTWEAMAI;
        this.isCacheable = z;
        this.useUnlimitedSourceGeneratorPool = z2;
        this.useAnimationPool = z3;
        this.onlyRetrieveFromCache = z4;
    }

    public final void eyd3OXAZgV(C3767cWbN6pumKk cwbn6pumkk) {
        try {
            ((HISPj7KHQ7) cwbn6pumkk).OooO0O0(this.o0000OOo, this.o0000OO, this.isLoadedFromAlternateCacheKey);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }
}
