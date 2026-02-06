package oOOO0O0O.oO0oooOO;

import java.util.zip.CRC32;
import java.util.zip.Deflater;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOO  reason: case insensitive filesystem */
public final class C8780OooOOO implements C8797OooOooO {
    private boolean closed;
    @NotNull
    private final CRC32 crc = new CRC32();
    @NotNull
    private final Deflater deflater;
    @NotNull
    private final C8772OooO0Oo deflaterSink;
    @NotNull
    private final C8792OooOoO sink;

    public C8780OooOOO(C8803OyIbF7L6XB oyIbF7L6XB) {
        C8792OooOoO oooOoO = new C8792OooOoO(oyIbF7L6XB);
        this.sink = oooOoO;
        Deflater deflater2 = new Deflater(-1, true);
        this.deflater = deflater2;
        this.deflaterSink = new C8772OooO0Oo(oooOoO, deflater2);
        C8803OyIbF7L6XB oyIbF7L6XB2 = oooOoO.o0000OO;
        oyIbF7L6XB2.o0000O(8075);
        oyIbF7L6XB2.o00000o0(8);
        oyIbF7L6XB2.o00000o0(0);
        oyIbF7L6XB2.o0000O0O(0);
        oyIbF7L6XB2.o00000o0(0);
        oyIbF7L6XB2.o00000o0(0);
    }

    public final void close() {
        if (!this.closed) {
            try {
                this.deflaterSink.eyd3OXAZgV();
                this.sink.Wja3o2vx62((int) this.crc.getValue());
                this.sink.Wja3o2vx62((int) this.deflater.getBytesRead());
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.deflater.end();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            try {
                this.sink.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                }
            }
            this.closed = true;
            if (th != null) {
                throw th;
            }
        }
    }

    public final void flush() {
        this.deflaterSink.flush();
    }

    public final Oooo0 timeout() {
        return this.sink.o0000OO0.timeout();
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: ").toString());
        } else if (i != 0) {
            C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            long j2 = j;
            while (j2 > 0) {
                int min = (int) Math.min(j2, (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62));
                this.crc.update(oooOoo0.HISPj7KHQ7, oooOoo0.Wja3o2vx62, min);
                j2 -= (long) min;
                oooOoo0 = oooOoo0.R7N8DF4OVS;
                C8255OooO0o0.OooOO0(oooOoo0);
            }
            this.deflaterSink.write(oyIbF7L6XB, j);
        }
    }
}
