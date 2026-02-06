package oOOO0O0O.oO0oooOO;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooO0o0  reason: case insensitive filesystem */
public final class C8774OooO0o0 implements C8797OooOooO {
    private boolean closed;
    @NotNull
    private final C8775OooO0oO fileHandle;
    private long position;

    public C8774OooO0o0(C8775OooO0oO oooO0oO, long j) {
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

    public final void flush() {
        if (!this.closed) {
            this.fileHandle.OooO0oo();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final Oooo0 timeout() {
        return Oooo0.NONE;
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8803OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "source");
        if (!this.closed) {
            C8775OooO0oO oooO0oO = this.fileHandle;
            long j2 = this.position;
            oooO0oO.getClass();
            C8806Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB.o000oOoO(), 0, j);
            long j3 = j2 + j;
            while (j2 < j3) {
                C8796OooOoo0 oooOoo0 = oyIbF7L6XB2.o0000OO0;
                C8255OooO0o0.OooOO0(oooOoo0);
                int min = (int) Math.min(j3 - j2, (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62));
                oooO0oO.OooOOoo(j2, oooOoo0.HISPj7KHQ7, oooOoo0.Wja3o2vx62, min);
                oooOoo0.Wja3o2vx62 += min;
                long j4 = (long) min;
                j2 += j4;
                oyIbF7L6XB2.OoooO00(oyIbF7L6XB.o000oOoO() - j4);
                if (oooOoo0.Wja3o2vx62 == oooOoo0.eyd3OXAZgV) {
                    oyIbF7L6XB2.o0000OO0 = oooOoo0.HISPj7KHQ7();
                    C8795OooOoo.HISPj7KHQ7(oooOoo0);
                }
            }
            this.position += j;
            return;
        }
        throw new IllegalStateException("closed".toString());
    }
}
