package oOOO0O0O.o00oo000;

import b.HISPj7KHQ7;
import java.io.IOException;
import java.io.OutputStream;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8792OooOoO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00oo000.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3243Wja3o2vx62 extends OutputStream {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3243Wja3o2vx62(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    private final void DxDJysLV5r() {
    }

    private final void OyIbF7L6XB() {
    }

    private final void Wja3o2vx62() {
    }

    private final void eyd3OXAZgV() {
    }

    public final void close() {
        switch (this.o0000OO0) {
            case 0:
                return;
            case 1:
                ((SJowARcXwM) this.o0000OO).close();
                return;
            case 2:
                return;
            default:
                ((C8792OooOoO) this.o0000OO).close();
                return;
        }
    }

    public final void flush() {
        switch (this.o0000OO0) {
            case 0:
                return;
            case 1:
                SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
                if (!sJowARcXwM.o0000OOO) {
                    sJowARcXwM.flush();
                    return;
                }
                return;
            case 2:
                return;
            default:
                C8792OooOoO oooOoO = (C8792OooOoO) this.o0000OO;
                if (!oooOoO.o0000OOO) {
                    oooOoO.flush();
                    return;
                }
                return;
        }
    }

    public final String toString() {
        switch (this.o0000OO0) {
            case 0:
                return ((HISPj7KHQ7) this.o0000OO) + ".outputStream()";
            case 1:
                return ((SJowARcXwM) this.o0000OO) + ".outputStream()";
            case 2:
                return ((C8803OyIbF7L6XB) this.o0000OO) + ".outputStream()";
            default:
                return ((C8792OooOoO) this.o0000OO) + ".outputStream()";
        }
    }

    public final void write(int i) {
        switch (this.o0000OO0) {
            case 0:
                ((HISPj7KHQ7) this.o0000OO).DxDJysLV5r((byte) i);
                return;
            case 1:
                SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
                if (!sJowARcXwM.o0000OOO) {
                    sJowARcXwM.o0000OO0.DxDJysLV5r((byte) i);
                    sJowARcXwM.eyd3OXAZgV();
                    return;
                }
                throw new IOException("closed");
            case 2:
                ((C8803OyIbF7L6XB) this.o0000OO).o00000o0(i);
                return;
            default:
                C8792OooOoO oooOoO = (C8792OooOoO) this.o0000OO;
                if (!oooOoO.o0000OOO) {
                    oooOoO.o0000OO.o00000o0((byte) i);
                    oooOoO.OooOOo();
                    return;
                }
                throw new IOException("closed");
        }
    }

    public final void write(byte[] bArr, int i, int i2) {
        switch (this.o0000OO0) {
            case 0:
                ((HISPj7KHQ7) this.o0000OO).OyIbF7L6XB(bArr, i, i2);
                return;
            case 1:
                SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OO;
                if (!sJowARcXwM.o0000OOO) {
                    sJowARcXwM.o0000OO0.OyIbF7L6XB(bArr, i, i2);
                    sJowARcXwM.eyd3OXAZgV();
                    return;
                }
                throw new IOException("closed");
            case 2:
                C8255OooO0o0.OooOOO0(bArr, "data");
                ((C8803OyIbF7L6XB) this.o0000OO).o000000(bArr, i, i2);
                return;
            default:
                C8255OooO0o0.OooOOO0(bArr, "data");
                C8792OooOoO oooOoO = (C8792OooOoO) this.o0000OO;
                if (!oooOoO.o0000OOO) {
                    oooOoO.o0000OO.o000000(bArr, i, i2);
                    oooOoO.OooOOo();
                    return;
                }
                throw new IOException("closed");
        }
    }
}
