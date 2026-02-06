package oOOO0O0O.oO0oooOO;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooO0o  reason: case insensitive filesystem */
public final class C8773OooO0o implements Oooo000 {
    private boolean closed;
    @NotNull
    private final C8775OooO0oO fileHandle;
    private long position;

    public C8773OooO0o(C8775OooO0oO oooO0oO, long j) {
        C8255OooO0o0.OooOOO0(oooO0oO, "fileHandle");
        this.fileHandle = oooO0oO;
        this.position = j;
    }

    public final void close() {
        if (!this.closed) {
            this.closed = true;
            ReentrantLock OyIbF7L6XB = this.fileHandle.OyIbF7L6XB();
            OyIbF7L6XB.lock();
            try {
                C8775OooO0oO oooO0oO = this.fileHandle;
                oooO0oO.openStreamCount = oooO0oO.openStreamCount - 1;
                if (this.fileHandle.openStreamCount == 0) {
                    if (this.fileHandle.closed) {
                        Unit unit = Unit.INSTANCE;
                        OyIbF7L6XB.unlock();
                        this.fileHandle.OooO0O0();
                    }
                }
            } finally {
                OyIbF7L6XB.unlock();
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0071, code lost:
        r14 = r14 - r12;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long read(oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r21, long r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            java.lang.String r4 = "sink"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r1, r4)
            boolean r4 = r0.closed
            r5 = 1
            r4 = r4 ^ r5
            if (r4 == 0) goto L_0x008c
            oOOO0O0O.oO0oooOO.OooO0oO r4 = r0.fileHandle
            long r12 = r0.position
            r4.getClass()
            r6 = 0
            int r6 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x007c
            long r2 = r2 + r12
            r14 = r12
        L_0x0020:
            int r6 = (r14 > r2 ? 1 : (r14 == r2 ? 0 : -1))
            r16 = -1
            if (r6 >= 0) goto L_0x0071
            oOOO0O0O.oO0oooOO.OooOoo0 r11 = r1.o0OOO0o(r5)
            int r10 = r11.eyd3OXAZgV
            long r6 = r2 - r14
            int r8 = 8192 - r10
            long r8 = (long) r8
            long r6 = java.lang.Math.min(r6, r8)
            int r9 = (int) r6
            byte[] r7 = r11.HISPj7KHQ7
            r6 = r4
            r18 = r7
            r7 = r14
            r19 = r9
            r9 = r18
            r5 = r11
            r11 = r19
            int r6 = r6.OooOOO(r7, r9, r10, r11)
            r7 = -1
            if (r6 != r7) goto L_0x0060
            int r2 = r5.Wja3o2vx62
            int r3 = r5.eyd3OXAZgV
            if (r2 != r3) goto L_0x0059
            oOOO0O0O.oO0oooOO.OooOoo0 r2 = r5.HISPj7KHQ7()
            r1.o0000OO0 = r2
            oOOO0O0O.oO0oooOO.C8795OooOoo.HISPj7KHQ7(r5)
        L_0x0059:
            int r1 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r1 != 0) goto L_0x0071
            r14 = r16
            goto L_0x0072
        L_0x0060:
            int r7 = r5.eyd3OXAZgV
            int r7 = r7 + r6
            r5.eyd3OXAZgV = r7
            long r5 = (long) r6
            long r14 = r14 + r5
            long r7 = r21.o000oOoO()
            long r7 = r7 + r5
            r1.OoooO00(r7)
            r5 = 1
            goto L_0x0020
        L_0x0071:
            long r14 = r14 - r12
        L_0x0072:
            int r1 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r1 == 0) goto L_0x007b
            long r1 = r0.position
            long r1 = r1 + r14
            r0.position = r1
        L_0x007b:
            return r14
        L_0x007c:
            java.lang.String r1 = "byteCount < 0: "
            java.lang.String r1 = oOOO0O0O.o000ooo0.OooOOO0.BsUTWEAMAI(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L_0x008c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "closed"
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oooOO.C8773OooO0o.read(oOOO0O0O.oO0oooOO.OyIbF7L6XB, long):long");
    }

    public final Oooo0 timeout() {
        return Oooo0.NONE;
    }
}
