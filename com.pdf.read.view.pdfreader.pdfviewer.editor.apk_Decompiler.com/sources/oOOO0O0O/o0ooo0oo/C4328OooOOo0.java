package oOOO0O0O.o0OOo0oO;

import com.google.android.exoplayer2.metadata.Metadata;
import java.io.EOFException;
import oOOO0O0O.o0OOooo0.C4498HISPj7KHQ7;
import oOOO0O0O.o0OOooo0.C4500eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOOo0  reason: case insensitive filesystem */
public final class C4328OooOOo0 {
    private final C4643OooOoo0 scratch = new C4643OooOoo0(10);

    public final Metadata HISPj7KHQ7(C4318OooO0oO oooO0oO, C4498HISPj7KHQ7 hISPj7KHQ7) {
        Metadata metadata = null;
        int i = 0;
        while (true) {
            try {
                oooO0oO.peekFully(this.scratch.DxDJysLV5r(), 0, 10);
                this.scratch.OooOoOO(0);
                if (this.scratch.OooOOoo() != 4801587) {
                    break;
                }
                this.scratch.OooOoo0(3);
                int OooOOOO = this.scratch.OooOOOO();
                int i2 = OooOOOO + 10;
                if (metadata == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.scratch.DxDJysLV5r(), 0, bArr, 0, 10);
                    oooO0oO.peekFully(bArr, 10, OooOOOO);
                    metadata = new C4500eyd3OXAZgV(hISPj7KHQ7).Oooo00o(i2, bArr);
                } else {
                    oooO0oO.advancePeekPosition(OooOOOO);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        oooO0oO.resetPeekPosition();
        oooO0oO.advancePeekPosition(i);
        return metadata;
    }
}
