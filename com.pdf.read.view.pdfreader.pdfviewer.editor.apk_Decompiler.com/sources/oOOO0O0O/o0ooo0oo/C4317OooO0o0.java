package oOOO0O0O.o0OOo0oO;

import java.io.EOFException;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo0.OooO00o;

/* renamed from: oOOO0O0O.o0OOo0oO.OooO0o0  reason: case insensitive filesystem */
public final class C4317OooO0o0 implements C4336OooOoO0 {
    private final byte[] readBuffer = new byte[4096];

    public final void DxDJysLV5r(int i, C4643OooOoo0 oooOoo0) {
        oooOoo0.OooOoo0(i);
    }

    public final void HISPj7KHQ7(long j, int i, int i2, int i3, C4330OooOo oooOo) {
    }

    public final void Wja3o2vx62(Oooo000 oooo000) {
    }

    public final int eyd3OXAZgV(OooO00o oooO00o, int i, boolean z) {
        int read = oooO00o.read(this.readBuffer, 0, Math.min(this.readBuffer.length, i));
        if (read != -1) {
            return read;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }
}
