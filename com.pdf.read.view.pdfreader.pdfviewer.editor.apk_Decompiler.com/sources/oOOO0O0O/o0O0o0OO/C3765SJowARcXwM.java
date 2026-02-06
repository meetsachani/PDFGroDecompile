package oOOO0O0O.o0O0O0oO;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator$RequestState;

/* renamed from: oOOO0O0O.o0O0O0oO.SJowARcXwM  reason: case insensitive filesystem */
public final class C3765SJowARcXwM implements C3762DxDJysLV5r, C3768eyd3OXAZgV {
    private volatile C3768eyd3OXAZgV full;
    private RequestCoordinator$RequestState fullState;
    private boolean isRunningDuringBegin;
    @Nullable
    private final C3762DxDJysLV5r parent;
    private final Object requestLock;
    private volatile C3768eyd3OXAZgV thumb;
    private RequestCoordinator$RequestState thumbState;

    public C3765SJowARcXwM(Object obj, C3762DxDJysLV5r dxDJysLV5r) {
        RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
        this.fullState = requestCoordinator$RequestState;
        this.thumbState = requestCoordinator$RequestState;
        this.requestLock = obj;
        this.parent = dxDJysLV5r;
    }

    public final boolean BsUTWEAMAI() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.fullState == RequestCoordinator$RequestState.CLEARED;
        }
        return z;
    }

    public final boolean DxDJysLV5r(C3768eyd3OXAZgV eyd3oxazgv) {
        boolean z;
        synchronized (this.requestLock) {
            try {
                C3762DxDJysLV5r dxDJysLV5r = this.parent;
                if (dxDJysLV5r == null || dxDJysLV5r.DxDJysLV5r(this)) {
                    if (!eyd3oxazgv.equals(this.full)) {
                        if (this.fullState != RequestCoordinator$RequestState.SUCCESS) {
                        }
                    }
                    z = true;
                }
                z = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean HISPj7KHQ7() {
        boolean z;
        synchronized (this.requestLock) {
            try {
                if (!this.thumb.HISPj7KHQ7()) {
                    if (!this.full.HISPj7KHQ7()) {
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
        this.full = eyd3oxazgv;
        this.thumb = eyd3oxazgv2;
    }

    public final boolean OyIbF7L6XB(C3768eyd3OXAZgV eyd3oxazgv) {
        boolean z;
        synchronized (this.requestLock) {
            try {
                C3762DxDJysLV5r dxDJysLV5r = this.parent;
                z = (dxDJysLV5r == null || dxDJysLV5r.OyIbF7L6XB(this)) && eyd3oxazgv.equals(this.full) && this.fullState != RequestCoordinator$RequestState.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void R7N8DF4OVS(oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.requestLock
            monitor-enter(r0)
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r1 = r2.thumb     // Catch:{ all -> 0x0011 }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x0013
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.SUCCESS     // Catch:{ all -> 0x0011 }
            r2.thumbState = r3     // Catch:{ all -> 0x0011 }
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            return
        L_0x0011:
            r3 = move-exception
            goto L_0x002d
        L_0x0013:
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.SUCCESS     // Catch:{ all -> 0x0011 }
            r2.fullState = r3     // Catch:{ all -> 0x0011 }
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r3 = r2.parent     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x001e
            r3.R7N8DF4OVS(r2)     // Catch:{ all -> 0x0011 }
        L_0x001e:
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = r2.thumbState     // Catch:{ all -> 0x0011 }
            boolean r3 = r3.isComplete()     // Catch:{ all -> 0x0011 }
            if (r3 != 0) goto L_0x002b
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r3 = r2.thumb     // Catch:{ all -> 0x0011 }
            r3.clear()     // Catch:{ all -> 0x0011 }
        L_0x002b:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            return
        L_0x002d:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0O0oO.C3765SJowARcXwM.R7N8DF4OVS(oOOO0O0O.o0O0O0oO.eyd3OXAZgV):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.requestLock
            monitor-enter(r0)
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r1 = r2.full     // Catch:{ all -> 0x0011 }
            boolean r3 = r3.equals(r1)     // Catch:{ all -> 0x0011 }
            if (r3 != 0) goto L_0x0013
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.FAILED     // Catch:{ all -> 0x0011 }
            r2.thumbState = r3     // Catch:{ all -> 0x0011 }
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            return
        L_0x0011:
            r3 = move-exception
            goto L_0x0020
        L_0x0013:
            com.bumptech.glide.request.RequestCoordinator$RequestState r3 = com.bumptech.glide.request.RequestCoordinator$RequestState.FAILED     // Catch:{ all -> 0x0011 }
            r2.fullState = r3     // Catch:{ all -> 0x0011 }
            oOOO0O0O.o0O0O0oO.DxDJysLV5r r3 = r2.parent     // Catch:{ all -> 0x0011 }
            if (r3 == 0) goto L_0x001e
            r3.SJowARcXwM(r2)     // Catch:{ all -> 0x0011 }
        L_0x001e:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            return
        L_0x0020:
            monitor-exit(r0)     // Catch:{ all -> 0x0011 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0O0oO.C3765SJowARcXwM.SJowARcXwM(oOOO0O0O.o0O0O0oO.eyd3OXAZgV):void");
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
        RequestCoordinator$RequestState requestCoordinator$RequestState;
        RequestCoordinator$RequestState requestCoordinator$RequestState2;
        synchronized (this.requestLock) {
            try {
                this.isRunningDuringBegin = true;
                if (!(this.fullState == RequestCoordinator$RequestState.SUCCESS || this.thumbState == (requestCoordinator$RequestState2 = RequestCoordinator$RequestState.RUNNING))) {
                    this.thumbState = requestCoordinator$RequestState2;
                    this.thumb.begin();
                }
                if (this.isRunningDuringBegin && this.fullState != (requestCoordinator$RequestState = RequestCoordinator$RequestState.RUNNING)) {
                    this.fullState = requestCoordinator$RequestState;
                    this.full.begin();
                }
                this.isRunningDuringBegin = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002d A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cWbN6pumKk(oOOO0O0O.o0O0O0oO.C3768eyd3OXAZgV r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof oOOO0O0O.o0O0O0oO.C3765SJowARcXwM
            r1 = 0
            if (r0 == 0) goto L_0x002e
            oOOO0O0O.o0O0O0oO.SJowARcXwM r4 = (oOOO0O0O.o0O0O0oO.C3765SJowARcXwM) r4
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r3.full
            if (r0 != 0) goto L_0x0010
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r4.full
            if (r0 != 0) goto L_0x002e
            goto L_0x001a
        L_0x0010:
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r3.full
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r2 = r4.full
            boolean r0 = r0.cWbN6pumKk(r2)
            if (r0 == 0) goto L_0x002e
        L_0x001a:
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r3.thumb
            if (r0 != 0) goto L_0x0023
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r4 = r4.thumb
            if (r4 != 0) goto L_0x002e
            goto L_0x002d
        L_0x0023:
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r0 = r3.thumb
            oOOO0O0O.o0O0O0oO.eyd3OXAZgV r4 = r4.thumb
            boolean r4 = r0.cWbN6pumKk(r4)
            if (r4 == 0) goto L_0x002e
        L_0x002d:
            r1 = 1
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0O0oO.C3765SJowARcXwM.cWbN6pumKk(oOOO0O0O.o0O0O0oO.eyd3OXAZgV):boolean");
    }

    public final void clear() {
        synchronized (this.requestLock) {
            this.isRunningDuringBegin = false;
            RequestCoordinator$RequestState requestCoordinator$RequestState = RequestCoordinator$RequestState.CLEARED;
            this.fullState = requestCoordinator$RequestState;
            this.thumbState = requestCoordinator$RequestState;
            this.thumb.clear();
            this.full.clear();
        }
    }

    public final boolean eyd3OXAZgV(C3768eyd3OXAZgV eyd3oxazgv) {
        boolean z;
        synchronized (this.requestLock) {
            try {
                C3762DxDJysLV5r dxDJysLV5r = this.parent;
                z = (dxDJysLV5r == null || dxDJysLV5r.eyd3OXAZgV(this)) && eyd3oxazgv.equals(this.full) && !HISPj7KHQ7();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final boolean isComplete() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.fullState == RequestCoordinator$RequestState.SUCCESS;
        }
        return z;
    }

    public final boolean isRunning() {
        boolean z;
        synchronized (this.requestLock) {
            z = this.fullState == RequestCoordinator$RequestState.RUNNING;
        }
        return z;
    }

    public final void pause() {
        synchronized (this.requestLock) {
            try {
                if (!this.thumbState.isComplete()) {
                    this.thumbState = RequestCoordinator$RequestState.PAUSED;
                    this.thumb.pause();
                }
                if (!this.fullState.isComplete()) {
                    this.fullState = RequestCoordinator$RequestState.PAUSED;
                    this.full.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
