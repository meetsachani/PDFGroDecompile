package oOOO0O0O.o00O0OoO;

import androidx.media3.common.Wja3o2vx62;
import java.io.EOFException;
import oOOO0O0O.o00O000.C1866OooO0Oo;
import oOOO0O0O.o00O00O.C1913OooOOOo;

/* renamed from: oOOO0O0O.o00O0OoO.OooOO0o  reason: case insensitive filesystem */
public final class C2181OooOO0o implements C2210OoooO00 {
    private final byte[] readBuffer = new byte[4096];

    public final int DxDJysLV5r(C1866OooO0Oo oooO0Oo, int i, boolean z) {
        int read = oooO0Oo.read(this.readBuffer, 0, Math.min(this.readBuffer.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    public final void HISPj7KHQ7(long j, int i, int i2, int i3, C2199Oooo oooo) {
    }

    public final void Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
    }

    public final void eyd3OXAZgV(C1913OooOOOo oooOOOo, int i, int i2) {
        oooOOOo.OooOooo(i);
    }
}
