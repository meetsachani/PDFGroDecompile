package oOOO0O0O.o00oO0o;

import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class o000oOoO {
    private Object pendingFrameContinuation;

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0018, code lost:
        r0 = new oOOO0O0O.oO0oOoO0.C8347OooO0O0(1, oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r4));
        r0.OooOO0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0025, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002c, code lost:
        if (r2.pendingFrameContinuation != oOOO0O0O.o00oO0o.C3052OooooOo.Wja3o2vx62()) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x002e, code lost:
        r2.pendingFrameContinuation = oOOO0O0O.o00oO0o.C3052OooooOo.HISPj7KHQ7();
        r4 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0036, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0038, code lost:
        r2.pendingFrameContinuation = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003a, code lost:
        r4 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003b, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
        if (r4 == null) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003e, code lost:
        r4.resumeWith(kotlin.Result.m4391constructorimpl(kotlin.Unit.INSTANCE));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0047, code lost:
        r3 = r0.OooO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x004d, code lost:
        if (r3 != kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004f, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0052, code lost:
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0054, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(java.lang.Object r3, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r4) {
        /*
            r2 = this;
            monitor-enter(r3)
            java.lang.Object r0 = r2.pendingFrameContinuation     // Catch:{ all -> 0x0013 }
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3052OooooOo.ProduceAnotherFrame     // Catch:{ all -> 0x0013 }
            if (r0 != r1) goto L_0x0015
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3052OooooOo.FramePending     // Catch:{ all -> 0x0013 }
            r2.pendingFrameContinuation = r4     // Catch:{ all -> 0x0013 }
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)
            return r4
        L_0x0013:
            r4 = move-exception
            goto L_0x0055
        L_0x0015:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0013 }
            monitor-exit(r3)
            oOOO0O0O.oO0oOoO0.OooO0O0 r0 = new oOOO0O0O.oO0oOoO0.OooO0O0
            oOOO0O0O.oOo00OoO.eyd3OXAZgV r4 = oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0o0(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.OooOO0()
            monitor-enter(r3)
            java.lang.Object r4 = r2.pendingFrameContinuation     // Catch:{ all -> 0x0036 }
            java.lang.Object r1 = oOOO0O0O.o00oO0o.C3052OooooOo.ProduceAnotherFrame     // Catch:{ all -> 0x0036 }
            if (r4 != r1) goto L_0x0038
            java.lang.Object r4 = oOOO0O0O.o00oO0o.C3052OooooOo.FramePending     // Catch:{ all -> 0x0036 }
            r2.pendingFrameContinuation = r4     // Catch:{ all -> 0x0036 }
            r4 = r0
            goto L_0x003b
        L_0x0036:
            r4 = move-exception
            goto L_0x0053
        L_0x0038:
            r2.pendingFrameContinuation = r0     // Catch:{ all -> 0x0036 }
            r4 = 0
        L_0x003b:
            monitor-exit(r3)
            if (r4 == 0) goto L_0x0047
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            java.lang.Object r3 = kotlin.Result.m4391constructorimpl(r3)
            r4.resumeWith(r3)
        L_0x0047:
            java.lang.Object r3 = r0.OooO()
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r3 != r4) goto L_0x0050
            return r3
        L_0x0050:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x0053:
            monitor-exit(r3)
            throw r4
        L_0x0055:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00oO0o.o000oOoO.HISPj7KHQ7(java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C9872eyd3OXAZgV Wja3o2vx62() {
        Object obj = this.pendingFrameContinuation;
        if (obj instanceof C9872eyd3OXAZgV) {
            this.pendingFrameContinuation = C3052OooooOo.FramePending;
            return (C9872eyd3OXAZgV) obj;
        }
        if (!(C8255OooO0o0.OooO0o(obj, C3052OooooOo.ProduceAnotherFrame) ? true : C8255OooO0o0.OooO0o(obj, C3052OooooOo.FramePending))) {
            if (obj == null) {
                this.pendingFrameContinuation = C3052OooooOo.ProduceAnotherFrame;
            } else {
                throw new IllegalStateException(("invalid pendingFrameContinuation " + obj).toString());
            }
        }
        return null;
    }

    public final void eyd3OXAZgV() {
        if (this.pendingFrameContinuation == C3052OooooOo.FramePending) {
            this.pendingFrameContinuation = null;
        } else {
            SJowARcXwM.Oooo00o("frame not pending");
            throw null;
        }
    }
}
