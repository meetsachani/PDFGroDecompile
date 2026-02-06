package oOOO0O0O.oOo0000O;

import oOOO0O0O.oO00ooOo.C7562OooOO0O;

/* renamed from: oOOO0O0O.oOo0000O.o000oo0o  reason: case insensitive filesystem */
public final class C9706o000oo0o extends C7562OooOO0O {
    public long Wja3o2vx62;
    public final /* synthetic */ o0O0ooO eyd3OXAZgV;
    private final o00 substream;

    public C9706o000oo0o(o0O0ooO o0o0ooo, o00 o00) {
        this.eyd3OXAZgV = o0o0ooo;
        this.substream = o00;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x007f, code lost:
        if (r6 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0081, code lost:
        r6.run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void SJowARcXwM(long r6) {
        /*
            r5 = this;
            oOOO0O0O.oOo0000O.o0O0ooO r0 = r5.eyd3OXAZgV
            oOOO0O0O.oOo0000O.o000ooo r0 = r0.state
            oOOO0O0O.oOo0000O.o00 r0 = r0.R7N8DF4OVS
            if (r0 == 0) goto L_0x000b
            return
        L_0x000b:
            oOOO0O0O.oOo0000O.o0O0ooO r0 = r5.eyd3OXAZgV
            java.lang.Object r0 = r0.lock
            monitor-enter(r0)
            oOOO0O0O.oOo0000O.o0O0ooO r1 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o000ooo r1 = r1.state     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o00 r1 = r1.R7N8DF4OVS     // Catch:{ all -> 0x0034 }
            if (r1 != 0) goto L_0x0085
            oOOO0O0O.oOo0000O.o00 r1 = r5.substream     // Catch:{ all -> 0x0034 }
            boolean r1 = r1.Wja3o2vx62     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0023
            goto L_0x0085
        L_0x0023:
            long r1 = r5.Wja3o2vx62     // Catch:{ all -> 0x0034 }
            long r1 = r1 + r6
            r5.Wja3o2vx62 = r1     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o0O0ooO r6 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            long r6 = r6.perRpcBufferUsed     // Catch:{ all -> 0x0034 }
            int r6 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x0036
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return
        L_0x0034:
            r6 = move-exception
            goto L_0x0087
        L_0x0036:
            long r6 = r5.Wja3o2vx62     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o0O0ooO r1 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            long r1 = r1.perRpcBufferLimit     // Catch:{ all -> 0x0034 }
            int r6 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            r7 = 1
            if (r6 <= 0) goto L_0x0048
            oOOO0O0O.oOo0000O.o00 r6 = r5.substream     // Catch:{ all -> 0x0034 }
            r6.eyd3OXAZgV = r7     // Catch:{ all -> 0x0034 }
            goto L_0x0070
        L_0x0048:
            oOOO0O0O.oOo0000O.o0O0ooO r6 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o000oo r6 = r6.channelBufferUsed     // Catch:{ all -> 0x0034 }
            long r1 = r5.Wja3o2vx62     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o0O0ooO r3 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            long r3 = r3.perRpcBufferUsed     // Catch:{ all -> 0x0034 }
            long r1 = r1 - r3
            long r1 = r6.HISPj7KHQ7(r1)     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o0O0ooO r6 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            long r3 = r5.Wja3o2vx62     // Catch:{ all -> 0x0034 }
            r6.perRpcBufferUsed = r3     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oOo0000O.o0O0ooO r6 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            long r3 = r6.channelBufferLimit     // Catch:{ all -> 0x0034 }
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 <= 0) goto L_0x0070
            oOOO0O0O.oOo0000O.o00 r6 = r5.substream     // Catch:{ all -> 0x0034 }
            r6.eyd3OXAZgV = r7     // Catch:{ all -> 0x0034 }
        L_0x0070:
            oOOO0O0O.oOo0000O.o00 r6 = r5.substream     // Catch:{ all -> 0x0034 }
            boolean r7 = r6.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            if (r7 == 0) goto L_0x007d
            oOOO0O0O.oOo0000O.o0O0ooO r7 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0034 }
            oOOO0O0O.OooOOoo.OooO0O0 r6 = r7.Oooo0OO(r6)     // Catch:{ all -> 0x0034 }
            goto L_0x007e
        L_0x007d:
            r6 = 0
        L_0x007e:
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            if (r6 == 0) goto L_0x0084
            r6.run()
        L_0x0084:
            return
        L_0x0085:
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return
        L_0x0087:
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9706o000oo0o.SJowARcXwM(long):void");
    }
}
