package oOOO0O0O.oO0oooOO;

import com.ironsource.e4;
import java.io.IOException;
import java.io.InputStream;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOo0  reason: case insensitive filesystem */
public final class C8785OooOOo0 implements Oooo000 {
    @NotNull
    private final InputStream input;
    @NotNull
    private final Oooo0 timeout;

    public C8785OooOOo0(InputStream inputStream, Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(inputStream, "input");
        C8255OooO0o0.OooOOO0(oooo0, e4.f);
        this.input = inputStream;
        this.timeout = oooo0;
    }

    public final void close() {
        this.input.close();
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i == 0) {
            return 0;
        }
        if (i >= 0) {
            try {
                this.timeout.throwIfReached();
                C8796OooOoo0 o0OOO0o = oyIbF7L6XB.o0OOO0o(1);
                int read = this.input.read(o0OOO0o.HISPj7KHQ7, o0OOO0o.eyd3OXAZgV, (int) Math.min(j, (long) (8192 - o0OOO0o.eyd3OXAZgV)));
                if (read != -1) {
                    o0OOO0o.eyd3OXAZgV += read;
                    long j2 = (long) read;
                    oyIbF7L6XB.OoooO00(oyIbF7L6XB.o000oOoO() + j2);
                    return j2;
                } else if (o0OOO0o.Wja3o2vx62 != o0OOO0o.eyd3OXAZgV) {
                    return -1;
                } else {
                    oyIbF7L6XB.o0000OO0 = o0OOO0o.HISPj7KHQ7();
                    C8795OooOoo.HISPj7KHQ7(o0OOO0o);
                    return -1;
                }
            } catch (AssertionError e) {
                if (SJowARcXwM.OooOo0(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        } else {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: ").toString());
        }
    }

    public final Oooo0 timeout() {
        return this.timeout;
    }

    public final String toString() {
        return "source(" + this.input + ')';
    }
}
