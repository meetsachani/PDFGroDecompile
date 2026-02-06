package oOOO0O0O.oO0oooOO;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oooOO.OooOoO0  reason: case insensitive filesystem */
public final class C8793OooOoO0 implements Oooo000 {
    @NotNull
    private final C8803OyIbF7L6XB buffer;
    private boolean closed;
    private int expectedPos;
    @Nullable
    private C8796OooOoo0 expectedSegment;
    private long pos;
    @NotNull
    private final C8770OooO0O0 upstream;

    public C8793OooOoO0(C8770OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "upstream");
        this.upstream = oooO0O0;
        C8803OyIbF7L6XB HISPj7KHQ7 = oooO0O0.HISPj7KHQ7();
        this.buffer = HISPj7KHQ7;
        C8796OooOoo0 oooOoo0 = HISPj7KHQ7.o0000OO0;
        this.expectedSegment = oooOoo0;
        this.expectedPos = oooOoo0 != null ? oooOoo0.Wja3o2vx62 : -1;
    }

    public final void close() {
        this.closed = true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        if (r3 == r4.Wja3o2vx62) goto L_0x0031;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long read(oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x007c
            boolean r3 = r8.closed
            r3 = r3 ^ 1
            if (r3 == 0) goto L_0x0070
            oOOO0O0O.oO0oooOO.OooOoo0 r3 = r8.expectedSegment
            if (r3 == 0) goto L_0x0031
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r4 = r8.buffer
            oOOO0O0O.oO0oooOO.OooOoo0 r4 = r4.o0000OO0
            if (r3 != r4) goto L_0x0025
            int r3 = r8.expectedPos
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            int r4 = r4.Wja3o2vx62
            if (r3 != r4) goto L_0x0025
            goto L_0x0031
        L_0x0025:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x0031:
            if (r2 != 0) goto L_0x0034
            return r0
        L_0x0034:
            oOOO0O0O.oO0oooOO.OooO0O0 r0 = r8.upstream
            long r1 = r8.pos
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.request(r1)
            if (r0 != 0) goto L_0x0044
            r9 = -1
            return r9
        L_0x0044:
            oOOO0O0O.oO0oooOO.OooOoo0 r0 = r8.expectedSegment
            if (r0 != 0) goto L_0x0054
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r8.buffer
            oOOO0O0O.oO0oooOO.OooOoo0 r0 = r0.o0000OO0
            if (r0 == 0) goto L_0x0054
            r8.expectedSegment = r0
            int r0 = r0.Wja3o2vx62
            r8.expectedPos = r0
        L_0x0054:
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r0 = r8.buffer
            long r0 = r0.o000oOoO()
            long r2 = r8.pos
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r2 = r8.buffer
            long r3 = r8.pos
            r5 = r9
            r6 = r10
            r2.OyIbF7L6XB(r3, r5, r6)
            long r0 = r8.pos
            long r0 = r0 + r10
            r8.pos = r0
            return r10
        L_0x0070:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L_0x007c:
            java.lang.String r9 = "byteCount < 0: "
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.BsUTWEAMAI(r10, r9)
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8793OooOoO0.read(oOOO0O0O.oO0oooOO.OyIbF7L6XB, long):long");
    }

    public final Oooo0 timeout() {
        return this.upstream.timeout();
    }
}
