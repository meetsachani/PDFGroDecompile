package oOOO0O0O.oO0oooOO;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOOo  reason: case insensitive filesystem */
public final class C8783OooOOOo implements Oooo000 {
    private int bufferBytesHeldByInflater;
    private boolean closed;
    @NotNull
    private final Inflater inflater;
    @NotNull
    private final C8770OooO0O0 source;

    public C8783OooOOOo(C8794OooOoOO oooOoOO, Inflater inflater2) {
        this.source = oooOoOO;
        this.inflater = inflater2;
    }

    public final long Wja3o2vx62(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: ").toString());
        } else if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        } else if (i == 0) {
            return 0;
        } else {
            try {
                C8796OooOoo0 o0OOO0o = oyIbF7L6XB.o0OOO0o(1);
                int min = (int) Math.min(j, (long) (8192 - o0OOO0o.eyd3OXAZgV));
                if (this.inflater.needsInput()) {
                    if (!this.source.Oooooo0()) {
                        C8796OooOoo0 oooOoo0 = this.source.HISPj7KHQ7().o0000OO0;
                        C8255OooO0o0.OooOO0(oooOoo0);
                        int i2 = oooOoo0.eyd3OXAZgV;
                        int i3 = oooOoo0.Wja3o2vx62;
                        int i4 = i2 - i3;
                        this.bufferBytesHeldByInflater = i4;
                        this.inflater.setInput(oooOoo0.HISPj7KHQ7, i3, i4);
                    }
                }
                int inflate = this.inflater.inflate(o0OOO0o.HISPj7KHQ7, o0OOO0o.eyd3OXAZgV, min);
                int i5 = this.bufferBytesHeldByInflater;
                if (i5 != 0) {
                    int remaining = i5 - this.inflater.getRemaining();
                    this.bufferBytesHeldByInflater -= remaining;
                    this.source.skip((long) remaining);
                }
                if (inflate > 0) {
                    o0OOO0o.eyd3OXAZgV += inflate;
                    long j2 = (long) inflate;
                    oyIbF7L6XB.OoooO00(oyIbF7L6XB.o000oOoO() + j2);
                    return j2;
                }
                if (o0OOO0o.Wja3o2vx62 == o0OOO0o.eyd3OXAZgV) {
                    oyIbF7L6XB.o0000OO0 = o0OOO0o.HISPj7KHQ7();
                    C8795OooOoo.HISPj7KHQ7(o0OOO0o);
                }
                return 0;
            } catch (DataFormatException e) {
                throw new IOException(e);
            }
        }
    }

    public final void close() {
        if (!this.closed) {
            this.inflater.end();
            this.closed = true;
            this.source.close();
        }
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        do {
            long Wja3o2vx62 = Wja3o2vx62(oyIbF7L6XB, j);
            if (Wja3o2vx62 > 0) {
                return Wja3o2vx62;
            }
            if (this.inflater.finished() || this.inflater.needsDictionary()) {
                return -1;
            }
        } while (!this.source.Oooooo0());
        throw new EOFException("source exhausted prematurely");
    }

    public final Oooo0 timeout() {
        return this.source.timeout();
    }
}
