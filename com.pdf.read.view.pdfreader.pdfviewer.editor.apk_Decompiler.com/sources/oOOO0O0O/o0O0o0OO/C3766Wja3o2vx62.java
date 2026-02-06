package oOOO0O0O.o0O0O0oO;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator$RequestState;

/* renamed from: oOOO0O0O.o0O0O0oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3766Wja3o2vx62 implements C3762DxDJysLV5r, C3768eyd3OXAZgV {
    private volatile C3768eyd3OXAZgV error;
    private RequestCoordinator$RequestState errorState;
    @Nullable
    private final C3762DxDJysLV5r parent;
    private volatile C3768eyd3OXAZgV primary;
    private RequestCoordinator$RequestState primaryState;
    private final Object requestLock;

    public C3766Wja3o2vx62(Object obj, C3762DxDJysLV5r dxDJysLV5r) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.primaryState = requestCoordinator$RequestState;
        this.errorState = requestCoordinator$RequestState;
        this.requestLock = obj;
        this.parent = dxDJysLV5r;
    }

    public final boolean BsUTWEAMAI() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.primaryState;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.CLEARED;
                z = requestCoordinator$RequestState == requestCoordinator$RequestState2 && this.errorState == requestCoordinator$RequestState2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean DxDJysLV5r(C3768eyd3OXAZgV eyd3oxazgv) {
        boolean z;
        synchronized (this.requestLock) {
            C3762DxDJysLV5r dxDJysLV5r = this.parent;
            if (dxDJysLV5r != null) {
                if (!dxDJysLV5r.DxDJysLV5r(this)) {
                    z = false;
                }
            }
            z = true;
        }
        return z;
    }

    public final boolean HISPj7KHQ7() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                if (!this.primary.HISPj7KHQ7()) {
                    if (!this.error.HISPj7KHQ7()) {
                        z = false;
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void OooO00o(C3768eyd3OXAZgV eyd3oxazgv, C3768eyd3OXAZgV eyd3oxazgv2) {
        this.primary = eyd3oxazgv;
        this.error = eyd3oxazgv2;
    }

    public final boolean OyIbF7L6XB(C3768eyd3OXAZgV eyd3oxazgv) {
        boolean z;
        synchronized (this.requestLock) {
            C3762DxDJysLV5r dxDJysLV5r = this.parent;
            z = (dxDJysLV5r == null || dxDJysLV5r.OyIbF7L6XB(this)) && eyd3oxazgv.equals(this.primary);
        }
        return z;
    }

    public final void R7N8DF4OVS(C3768eyd3OXAZgV eyd3oxazgv) {
        synchronized (this.requestLock) {
            try {
                if (eyd3oxazgv.equals(this.primary)) {
                    this.primaryState = RequestCoordinator$RequestState.SUCCESS;
                } else if (eyd3oxazgv.equals(this.error)) {
                    this.errorState = RequestCoordinator$RequestState.SUCCESS;
                }
                C3762DxDJysLV5r dxDJysLV5r = this.parent;
                if (dxDJysLV5r != null) {
                    dxDJysLV5r.R7N8DF4OVS(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0020, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.requestLock
            monitor-enter(r0)
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r1 = r2.error     // Catch:{ all -> 0x001d }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x001d }
            if (r3 != 0) goto L_0x0021
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.FAILED     // Catch:{ all -> 0x001d }
            r2.primaryState = r3     // Catch:{ all -> 0x001d }
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = r2.errorState     // Catch:{ all -> 0x001d }
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = com.bumptech.glide.request.RequestCoordinator$RequestState.RUNNING     // Catch:{ all -> 0x001d }
            if (r3 == r1) goto L_0x001f
            r2.errorState = r1     // Catch:{ all -> 0x001d }
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r3 = r2.error     // Catch:{ all -> 0x001d }
            r3.begin()     // Catch:{ all -> 0x001d }
            goto L_0x001f
        L_0x001d:
            r3 = move-exception
            goto L_0x002e
        L_0x001f:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x0021:
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.FAILED     // Catch:{ all -> 0x001d }
            r2.errorState = r3     // Catch:{ all -> 0x001d }
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r3 = r2.parent     // Catch:{ all -> 0x001d }
            if (r3 == 0) goto L_0x002c
            r3.SJowARcXwM(r2)     // Catch:{ all -> 0x001d }
        L_0x002c:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x002e:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0O0oO.C3766Wja3o2vx62.SJowARcXwM(oOOO0O0O.o0O0O0oO.eyd3OXAZgV):void");
    }

    public final C3762DxDJysLV5r Wja3o2vx62() {
        C3762DxDJysLV5r Wja3o2vx62;
        synchronized (this.requestLock) {
            try {
                C3762DxDJysLV5r dxDJysLV5r = this.parent;
                Wja3o2vx62 = dxDJysLV5r != null ? dxDJysLV5r.Wja3o2vx62() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return Wja3o2vx62;
    }

    public final void begin() {
        synchronized (this.requestLock) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.primaryState;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    this.primaryState = requestCoordinator$RequestState2;
                    this.primary.begin();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean cWbN6pumKk(C3768eyd3OXAZgV eyd3oxazgv) {
        if (!(eyd3oxazgv instanceof C3766Wja3o2vx62)) {
            return false;
        }
        C3766Wja3o2vx62 wja3o2vx62 = (C3766Wja3o2vx62) eyd3oxazgv;
        return this.primary.cWbN6pumKk(wja3o2vx62.primary) && this.error.cWbN6pumKk(wja3o2vx62.error);
    }

    public final void clear() {
        synchronized (this.requestLock) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
                this.primaryState = requestCoordinator$RequestState;
                this.primary.clear();
                if (this.errorState != requestCoordinator$RequestState) {
                    this.errorState = requestCoordinator$RequestState;
                    this.error.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0024, code lost:
        r6 = r5.errorState;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean eyd3OXAZgV(oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV r6) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.requestLock
            monitor-enter(r0)
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r1 = r5.parent     // Catch:{ all -> 0x0034 }
            r2 = 0
            if (r1 == 0) goto L_0x000e
            boolean r1 = r1.eyd3OXAZgV(r5)     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0032
        L_0x000e:
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = r5.primaryState     // Catch:{ all -> 0x0034 }
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.FAILED     // Catch:{ all -> 0x0034 }
            r4 = 1
            if (r1 == r3) goto L_0x001c
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r1 = r5.primary     // Catch:{ all -> 0x0034 }
            boolean r6 = r6.equals(r1)     // Catch:{ all -> 0x0034 }
            goto L_0x002f
        L_0x001c:
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r1 = r5.error     // Catch:{ all -> 0x0034 }
            boolean r6 = r6.equals(r1)     // Catch:{ all -> 0x0034 }
            if (r6 == 0) goto L_0x002e
            com.bumptech.glide.request.RequestCoordinator$RequestState r6 = r5.errorState     // Catch:{ all -> 0x0034 }
            com.bumptech.glide.request.RequestCoordinator$RequestState r1 = com.bumptech.glide.request.RequestCoordinator$RequestState.SUCCESS     // Catch:{ all -> 0x0034 }
            if (r6 == r1) goto L_0x002c
            if (r6 != r3) goto L_0x002e
        L_0x002c:
            r6 = r4
            goto L_0x002f
        L_0x002e:
            r6 = r2
        L_0x002f:
            if (r6 == 0) goto L_0x0032
            r2 = r4
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return r2
        L_0x0034:
            r6 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0O0oO.C3766Wja3o2vx62.eyd3OXAZgV(oOOO0O0O.o0O0O0oO.eyd3OXAZgV):boolean");
    }

    public final boolean isComplete() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.primaryState;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.SUCCESS;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    if (this.errorState != requestCoordinator$RequestState2) {
                        z = false;
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean isRunning() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.primaryState;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState != requestCoordinator$RequestState2) {
                    if (this.errorState != requestCoordinator$RequestState2) {
                        z = false;
                    }
                }
                z = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void pause() {
        synchronized (this.requestLock) {
            try {
                RequestCoordinator$RequestState requestCoordinator$RequestState = this.primaryState;
                RequestCoordinator$RequestState requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING;
                if (requestCoordinator$RequestState == requestCoordinator$RequestState2) {
                    this.primaryState = RequestCoordinator$RequestState.PAUSED;
                    this.primary.pause();
                }
                if (this.errorState == requestCoordinator$RequestState2) {
                    this.errorState = RequestCoordinator$RequestState.PAUSED;
                    this.error.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
