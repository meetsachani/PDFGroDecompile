package oOOO0O0O.o00O0OoO;

import androidx.media3.common.Metadata;
import java.io.EOFException;
import oOOO0O0O.o00O.HISPj7KHQ7;
import oOOO0O0O.o00O.eyd3OXAZgV;
import oOOO0O0O.o00O00O.C1913OooOOOo;

/* renamed from: oOOO0O0O.o00O0OoO.OooOoo  reason: case insensitive filesystem */
public final class C2195OooOoo {
    private final C1913OooOOOo scratch = new C1913OooOOOo(10);

    public final Metadata HISPj7KHQ7(C2187OooOOo0 oooOOo0, HISPj7KHQ7 hISPj7KHQ7) {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                oooOOo0.peekFully(this.scratch.DxDJysLV5r(), 0, 10);
                this.scratch.OooOooO(0);
                if (this.scratch.OooOo0() != 4801587) {
                    break;
                }
                this.scratch.OooOooo(3);
                int OooOOo0 = this.scratch.OooOOo0();
                int i2 = OooOOo0 + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.scratch.DxDJysLV5r(), 0, bArr, 0, 10);
                    oooOOo0.peekFully(bArr, 10, OooOOo0);
                    metadata = new eyd3OXAZgV(hISPj7KHQ7).Ooooo0o(i2, bArr);
                } else {
                    oooOOo0.advancePeekPosition(OooOOo0);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        oooOOo0.resetPeekPosition();
        oooOOo0.advancePeekPosition(i);
        return metadata;
    }
}
