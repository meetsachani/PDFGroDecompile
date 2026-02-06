package oOOO0O0O.o00oo000;

import b.HISPj7KHQ7;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class SJowARcXwM implements DxDJysLV5r {
    public final OooO0OO o0000OO;
    public final HISPj7KHQ7 o0000OO0 = new Object();
    public boolean o0000OOO;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, b.HISPj7KHQ7] */
    public SJowARcXwM(BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO = bsUTWEAMAI;
    }

    public final void OooOoO0(HISPj7KHQ7 hISPj7KHQ7, long j) {
        if (!this.o0000OOO) {
            this.o0000OO0.OooOoO0(hISPj7KHQ7, j);
            eyd3OXAZgV();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final long Wja3o2vx62(C3241OooO0Oo oooO0Oo) {
        if (oooO0Oo != null) {
            long j = 0;
            while (true) {
                long o00000OO = oooO0Oo.o00000OO(this.o0000OO0, 8192);
                if (o00000OO == -1) {
                    return j;
                }
                j += o00000OO;
                eyd3OXAZgV();
            }
        } else {
            throw new IllegalArgumentException("source == null");
        }
    }

    public final OutputStream c() {
        return new C3243Wja3o2vx62(this, 1);
    }

    public final void close() {
        OooO0OO oooO0OO = this.o0000OO;
        if (!this.o0000OOO) {
            try {
                HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
                long j = hISPj7KHQ7.o0000OO;
                if (j > 0) {
                    oooO0OO.OooOoO0(hISPj7KHQ7, j);
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                oooO0OO.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.o0000OOO = true;
            if (th != null) {
                Charset charset = OooO0o.HISPj7KHQ7;
                throw th;
            }
        }
    }

    public final void eyd3OXAZgV() {
        if (!this.o0000OOO) {
            HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
            long j = hISPj7KHQ7.o0000OO;
            if (j == 0) {
                j = 0;
            } else {
                OooO00o oooO00o = hISPj7KHQ7.o0000OO0.cWbN6pumKk;
                int i = oooO00o.eyd3OXAZgV;
                if (i < 8192 && oooO00o.BsUTWEAMAI) {
                    j -= (long) (i - oooO00o.Wja3o2vx62);
                }
            }
            if (j > 0) {
                this.o0000OO.OooOoO0(hISPj7KHQ7, j);
                return;
            }
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final void flush() {
        if (!this.o0000OOO) {
            HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
            long j = hISPj7KHQ7.o0000OO;
            int i = (j > 0 ? 1 : (j == 0 ? 0 : -1));
            OooO0OO oooO0OO = this.o0000OO;
            if (i > 0) {
                oooO0OO.OooOoO0(hISPj7KHQ7, j);
            }
            oooO0OO.flush();
            return;
        }
        throw new IllegalStateException("closed");
    }

    public final boolean isOpen() {
        return !this.o0000OOO;
    }

    public final String toString() {
        return "buffer(" + this.o0000OO + ")";
    }

    public final int write(ByteBuffer byteBuffer) {
        if (!this.o0000OOO) {
            int write = this.o0000OO0.write(byteBuffer);
            eyd3OXAZgV();
            return write;
        }
        throw new IllegalStateException("closed");
    }
}
