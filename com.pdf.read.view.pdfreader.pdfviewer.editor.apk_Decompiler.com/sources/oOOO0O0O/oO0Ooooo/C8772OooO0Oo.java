package oOOO0O0O.oO0oooOO;

import java.util.zip.Deflater;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooO0Oo  reason: case insensitive filesystem */
public final class C8772OooO0Oo implements C8797OooOooO {
    private boolean closed;
    @NotNull
    private final Deflater deflater;
    @NotNull
    private final C8769OooO00o sink;

    public C8772OooO0Oo(C8792OooOoO oooOoO, Deflater deflater2) {
        this.sink = oooOoO;
        this.deflater = deflater2;
    }

    public final void Wja3o2vx62(boolean z) {
        C8796OooOoo0 o0OOO0o;
        int i;
        C8803OyIbF7L6XB HISPj7KHQ7 = this.sink.HISPj7KHQ7();
        while (true) {
            o0OOO0o = HISPj7KHQ7.o0OOO0o(1);
            byte[] bArr = o0OOO0o.HISPj7KHQ7;
            if (z) {
                Deflater deflater2 = this.deflater;
                int i2 = o0OOO0o.eyd3OXAZgV;
                i = deflater2.deflate(bArr, i2, 8192 - i2, 2);
            } else {
                Deflater deflater3 = this.deflater;
                int i3 = o0OOO0o.eyd3OXAZgV;
                i = deflater3.deflate(bArr, i3, 8192 - i3);
            }
            if (i > 0) {
                o0OOO0o.eyd3OXAZgV += i;
                HISPj7KHQ7.OoooO00(HISPj7KHQ7.o000oOoO() + ((long) i));
                this.sink.OooOOo();
            } else if (this.deflater.needsInput()) {
                break;
            }
        }
        if (o0OOO0o.Wja3o2vx62 == o0OOO0o.eyd3OXAZgV) {
            HISPj7KHQ7.o0000OO0 = o0OOO0o.HISPj7KHQ7();
            C8795OooOoo.HISPj7KHQ7(o0OOO0o);
        }
    }

    public final void close() {
        if (!this.closed) {
            try {
                eyd3OXAZgV();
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

    public final void eyd3OXAZgV() {
        this.deflater.finish();
        Wja3o2vx62(false);
    }

    public final void flush() {
        Wja3o2vx62(true);
        this.sink.flush();
    }

    public final Oooo0 timeout() {
        return this.sink.timeout();
    }

    public final String toString() {
        return "DeflaterSink(" + this.sink + ')';
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        C8806Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB.o000oOoO(), 0, j);
        while (j > 0) {
            C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
            C8255OooO0o0.OooOO0(oooOoo0);
            int min = (int) Math.min(j, (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62));
            this.deflater.setInput(oooOoo0.HISPj7KHQ7, oooOoo0.Wja3o2vx62, min);
            Wja3o2vx62(false);
            long j2 = (long) min;
            oyIbF7L6XB.OoooO00(oyIbF7L6XB.o000oOoO() - j2);
            int i = oooOoo0.Wja3o2vx62 + min;
            oooOoo0.Wja3o2vx62 = i;
            if (i == oooOoo0.eyd3OXAZgV) {
                oyIbF7L6XB.o0000OO0 = oooOoo0.HISPj7KHQ7();
                C8795OooOoo.HISPj7KHQ7(oooOoo0);
            }
            j -= j2;
        }
    }
}
