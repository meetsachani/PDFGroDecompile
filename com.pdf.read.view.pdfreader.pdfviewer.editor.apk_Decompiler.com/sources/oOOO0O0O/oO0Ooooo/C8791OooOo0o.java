package oOOO0O0O.oO0oooOO;

import java.io.OutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOo0o  reason: case insensitive filesystem */
public final class C8791OooOo0o implements C8797OooOooO {
    @NotNull
    private final OutputStream out;
    @NotNull
    private final Oooo0 timeout;

    public C8791OooOo0o(OutputStream outputStream, Oooo0 oooo0) {
        this.out = outputStream;
        this.timeout = oooo0;
    }

    public final void close() {
        this.out.close();
    }

    public final void flush() {
        this.out.flush();
    }

    public final Oooo0 timeout() {
        return this.timeout;
    }

    public final String toString() {
        return "sink(" + this.out + ')';
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        C8806Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB.o000oOoO(), 0, j);
        while (j > 0) {
            this.timeout.throwIfReached();
            C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int min = (int) Math.min(j, (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62));
            this.out.write(oooOoo0.HISPj7KHQ7, oooOoo0.Wja3o2vx62, min);
            oooOoo0.Wja3o2vx62 += min;
            long j2 = (long) min;
            j -= j2;
            oyIbF7L6XB.OoooO00(oyIbF7L6XB.o000oOoO() - j2);
            if (oooOoo0.Wja3o2vx62 == oooOoo0.eyd3OXAZgV) {
                oyIbF7L6XB.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            }
        }
    }
}
