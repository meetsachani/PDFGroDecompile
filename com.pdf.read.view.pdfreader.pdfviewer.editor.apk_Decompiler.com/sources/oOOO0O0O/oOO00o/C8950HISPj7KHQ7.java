package oOOO0O0O.oOO00o;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOO00Ooo.C8938HISPj7KHQ7;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;
import oOOO0O0O.oOO00o0O.C8956Wja3o2vx62;
import oOOO0O0O.ooooOOo0.OooOo00;
import org.bouncycastle.crypto.DataLengthException;

/* renamed from: oOOO0O0O.oOO00o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8950HISPj7KHQ7 extends C8252OooO0OO {
    private byte[] IV = new byte[16];
    private int blockSize = 16;
    private byte[] cbcNextV = new byte[16];
    private byte[] cbcV = new byte[16];
    private C8938HISPj7KHQ7 cipher;
    private boolean encrypting;

    public C8950HISPj7KHQ7(C8956Wja3o2vx62 wja3o2vx62) {
        this.cipher = wja3o2vx62;
    }

    public final int HISPj7KHQ7(byte[] bArr, int i, int i2, byte[] bArr2) {
        if (!this.encrypting) {
            int i3 = this.blockSize;
            if (i + i3 <= bArr.length) {
                System.arraycopy(bArr, i, this.cbcNextV, 0, i3);
                int HISPj7KHQ7 = this.cipher.HISPj7KHQ7(bArr, i, i2, bArr2);
                for (int i4 = 0; i4 < this.blockSize; i4++) {
                    int i5 = i2 + i4;
                    bArr2[i5] = (byte) (bArr2[i5] ^ this.cbcV[i4]);
                }
                byte[] bArr3 = this.cbcV;
                this.cbcV = this.cbcNextV;
                this.cbcNextV = bArr3;
                return HISPj7KHQ7;
            }
            throw new DataLengthException("input buffer too short");
        } else if (this.blockSize + i <= bArr.length) {
            for (int i6 = 0; i6 < this.blockSize; i6++) {
                byte[] bArr4 = this.cbcV;
                bArr4[i6] = (byte) (bArr4[i6] ^ bArr[i + i6]);
            }
            int HISPj7KHQ72 = this.cipher.HISPj7KHQ7(this.cbcV, 0, i2, bArr2);
            byte[] bArr5 = this.cbcV;
            System.arraycopy(bArr2, i2, bArr5, 0, bArr5.length);
            return HISPj7KHQ72;
        } else {
            throw new DataLengthException("input buffer too short");
        }
    }

    public final int Wja3o2vx62() {
        return this.cipher.Wja3o2vx62();
    }

    public final void eyd3OXAZgV(boolean z, C8949eyd3OXAZgV eyd3oxazgv) {
        C8938HISPj7KHQ7 hISPj7KHQ7;
        boolean z2 = this.encrypting;
        this.encrypting = z;
        if (eyd3oxazgv instanceof OooOo00) {
            OooOo00 oooOo00 = (OooOo00) eyd3oxazgv;
            byte[] HISPj7KHQ7 = oooOo00.HISPj7KHQ7();
            if (HISPj7KHQ7.length == this.blockSize) {
                System.arraycopy(HISPj7KHQ7, 0, this.IV, 0, HISPj7KHQ7.length);
                reset();
                if (oooOo00.Wja3o2vx62() != null) {
                    hISPj7KHQ7 = this.cipher;
                    eyd3oxazgv = oooOo00.Wja3o2vx62();
                } else if (z2 != z) {
                    throw new IllegalArgumentException("cannot change encrypting state without providing key.");
                } else {
                    return;
                }
            } else {
                throw new IllegalArgumentException("initialisation vector must be the same length as block size");
            }
        } else {
            reset();
            if (eyd3oxazgv != null) {
                hISPj7KHQ7 = this.cipher;
            } else if (z2 != z) {
                throw new IllegalArgumentException("cannot change encrypting state without providing key.");
            } else {
                return;
            }
        }
        hISPj7KHQ7.eyd3OXAZgV(z, eyd3oxazgv);
    }

    public final void reset() {
        byte[] bArr = this.IV;
        System.arraycopy(bArr, 0, this.cbcV, 0, bArr.length);
        Arrays.fill(this.cbcNextV, (byte) 0);
        this.cipher.reset();
    }
}
