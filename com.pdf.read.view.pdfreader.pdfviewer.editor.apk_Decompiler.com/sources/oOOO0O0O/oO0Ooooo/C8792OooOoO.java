package oOOO0O0O.oO0oooOO;

import java.nio.ByteBuffer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okio.ByteString;

/* renamed from: oOOO0O0O.oO0oooOO.OooOoO  reason: case insensitive filesystem */
public final class C8792OooOoO implements C8769OooO00o {
    public final C8803OyIbF7L6XB o0000OO = new Object();
    public final C8797OooOooO o0000OO0;
    public boolean o0000OOO;

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public C8792OooOoO(C8797OooOooO oooOooO) {
        C8255OooO0o0.OooOOO0(oooOooO, "sink");
        this.o0000OO0 = oooOooO;
    }

    public final C8803OyIbF7L6XB HISPj7KHQ7() {
        return this.o0000OO;
    }

    public final C8769OooO00o OooO0o0() {
        if (!this.o0000OOO) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            long o000oOoO = oyIbF7L6XB.o000oOoO();
            if (o000oOoO > 0) {
                this.o0000OO0.write(oyIbF7L6XB, o000oOoO);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o OooOOo() {
        if (!this.o0000OOO) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            long DxDJysLV5r = oyIbF7L6XB.DxDJysLV5r();
            if (DxDJysLV5r > 0) {
                this.o0000OO0.write(oyIbF7L6XB, DxDJysLV5r);
            }
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o OooOoO(String str) {
        C8255OooO0o0.OooOOO0(str, "string");
        if (!this.o0000OOO) {
            this.o0000OO.o0000OOo(str);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o OoooO(long j) {
        if (!this.o0000OOO) {
            this.o0000OO.o0000oO(j);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final long Ooooo0o(Oooo000 oooo000) {
        long j = 0;
        while (true) {
            long read = ((C8785OooOOo0) oooo000).read(this.o0000OO, 8192);
            if (read == -1) {
                return j;
            }
            j += read;
            OooOOo();
        }
    }

    public final void Wja3o2vx62(int i) {
        if (!this.o0000OOO) {
            this.o0000OO.o0000O0O(C8806Wja3o2vx62.SJowARcXwM(i));
            OooOOo();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final void close() {
        C8797OooOooO oooOooO = this.o0000OO0;
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
        if (!this.o0000OOO) {
            try {
                if (oyIbF7L6XB.o000oOoO() > 0) {
                    oooOooO.write(oyIbF7L6XB, oyIbF7L6XB.o000oOoO());
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            try {
                oooOooO.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                }
            }
            this.o0000OOO = true;
            if (th != null) {
                throw th;
            }
        }
    }

    public final void flush() {
        if (!this.o0000OOO) {
            C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO;
            int i = (oyIbF7L6XB.o000oOoO() > 0 ? 1 : (oyIbF7L6XB.o000oOoO() == 0 ? 0 : -1));
            C8797OooOooO oooOooO = this.o0000OO0;
            if (i > 0) {
                oooOooO.write(oyIbF7L6XB, oyIbF7L6XB.o000oOoO());
            }
            oooOooO.flush();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final boolean isOpen() {
        return !this.o0000OOO;
    }

    public final C8769OooO00o o000000O(ByteString byteString) {
        C8255OooO0o0.OooOOO0(byteString, "byteString");
        if (!this.o0000OOO) {
            this.o0000OO.o0Oo0oo(byteString);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o o00000Oo(int i, int i2, byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "source");
        if (!this.o0000OOO) {
            this.o0000OO.o000000(bArr, i, i2);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o o0ooOO0(long j) {
        if (!this.o0000OOO) {
            this.o0000OO.o0000O0(j);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final Oooo0 timeout() {
        return this.o0000OO0.timeout();
    }

    public final String toString() {
        return "buffer(" + this.o0000OO0 + ')';
    }

    public final int write(ByteBuffer byteBuffer) {
        C8255OooO0o0.OooOOO0(byteBuffer, "source");
        if (!this.o0000OOO) {
            int write = this.o0000OO.write(byteBuffer);
            OooOOo();
            return write;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o writeByte(int i) {
        if (!this.o0000OOO) {
            this.o0000OO.o00000o0(i);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o writeInt(int i) {
        if (!this.o0000OOO) {
            this.o0000OO.o0000O0O(i);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o writeShort(int i) {
        if (!this.o0000OOO) {
            this.o0000OO.o0000O(i);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        if (!this.o0000OOO) {
            this.o0000OO.write(oyIbF7L6XB, j);
            OooOOo();
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    public final C8769OooO00o write(byte[] bArr) {
        C8255OooO0o0.OooOOO0(bArr, "source");
        if (!this.o0000OOO) {
            this.o0000OO.o0O0O00(bArr);
            OooOOo();
            return this;
        }
        throw new IllegalStateException("closed".toString());
    }
}
