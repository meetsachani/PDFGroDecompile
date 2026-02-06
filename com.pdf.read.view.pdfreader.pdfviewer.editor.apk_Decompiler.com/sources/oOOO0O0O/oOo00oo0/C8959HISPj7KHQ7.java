package oOOO0O0O.oOO00oO0;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oOO00Ooo.C8938HISPj7KHQ7;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;

/* renamed from: oOOO0O0O.oOO00oO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8959HISPj7KHQ7 {
    public C7678HISPj7KHQ7 BsUTWEAMAI;
    public C8938HISPj7KHQ7 DxDJysLV5r;
    public byte[] HISPj7KHQ7;
    public int Wja3o2vx62;
    public boolean eyd3OXAZgV;

    /* JADX INFO: finally extract failed */
    public final int HISPj7KHQ7(byte[] bArr) {
        int i;
        int Wja3o2vx622 = this.DxDJysLV5r.Wja3o2vx62();
        boolean z = this.eyd3OXAZgV;
        C7678HISPj7KHQ7 hISPj7KHQ7 = this.BsUTWEAMAI;
        if (z) {
            if (this.Wja3o2vx62 != Wja3o2vx622) {
                i = 0;
            } else if (Wja3o2vx622 * 2 <= bArr.length) {
                i = this.DxDJysLV5r.HISPj7KHQ7(this.HISPj7KHQ7, 0, 0, bArr);
                this.Wja3o2vx62 = 0;
            } else {
                Wja3o2vx62();
                throw new OutputLengthException("output buffer too short");
            }
            byte[] bArr2 = this.HISPj7KHQ7;
            int i2 = this.Wja3o2vx62;
            hISPj7KHQ7.getClass();
            byte length = (byte) (bArr2.length - i2);
            while (i2 < bArr2.length) {
                bArr2[i2] = length;
                i2++;
            }
            int HISPj7KHQ72 = this.DxDJysLV5r.HISPj7KHQ7(this.HISPj7KHQ7, 0, i, bArr) + i;
            Wja3o2vx62();
            return HISPj7KHQ72;
        } else if (this.Wja3o2vx62 == Wja3o2vx622) {
            C8938HISPj7KHQ7 hISPj7KHQ72 = this.DxDJysLV5r;
            byte[] bArr3 = this.HISPj7KHQ7;
            int HISPj7KHQ73 = hISPj7KHQ72.HISPj7KHQ7(bArr3, 0, 0, bArr3);
            this.Wja3o2vx62 = 0;
            try {
                byte[] bArr4 = this.HISPj7KHQ7;
                hISPj7KHQ7.getClass();
                byte b2 = bArr4[bArr4.length - 1];
                byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int length2 = bArr4.length - b3;
                int i3 = ((b3 - 1) | length2) >> 31;
                for (int i4 = 0; i4 < bArr4.length; i4++) {
                    i3 |= (bArr4[i4] ^ b2) & (~((i4 - length2) >> 31));
                }
                if (i3 == 0) {
                    int i5 = HISPj7KHQ73 - b3;
                    System.arraycopy(this.HISPj7KHQ7, 0, bArr, 0, i5);
                    Wja3o2vx62();
                    return i5;
                }
                throw new InvalidCipherTextException("pad block corrupted");
            } catch (Throwable th) {
                Wja3o2vx62();
                throw th;
            }
        } else {
            Wja3o2vx62();
            throw new DataLengthException("last block incomplete in decryption");
        }
    }

    public final void Wja3o2vx62() {
        int i = 0;
        while (true) {
            byte[] bArr = this.HISPj7KHQ7;
            if (i < bArr.length) {
                bArr[i] = 0;
                i++;
            } else {
                this.Wja3o2vx62 = 0;
                this.DxDJysLV5r.reset();
                return;
            }
        }
    }
}
