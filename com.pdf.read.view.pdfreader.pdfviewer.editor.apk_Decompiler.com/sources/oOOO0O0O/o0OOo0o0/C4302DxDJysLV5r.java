package oOOO0O0O.o0OOo0o0;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0o0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4302DxDJysLV5r {
    public int[] BsUTWEAMAI;
    public int[] DxDJysLV5r;
    public byte[] HISPj7KHQ7;
    public int R7N8DF4OVS;
    public int SJowARcXwM;
    public byte[] Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    @Nullable
    private final C4307eyd3OXAZgV patternHolder;

    public C4302DxDJysLV5r() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.frameworkCryptoInfo = cryptoInfo;
        this.patternHolder = C4650Oooo0o0.HISPj7KHQ7 >= 24 ? new C4307eyd3OXAZgV(cryptoInfo) : null;
    }

    public final MediaCodec.CryptoInfo HISPj7KHQ7() {
        return this.frameworkCryptoInfo;
    }

    public final void Wja3o2vx62(int i) {
        if (i != 0) {
            if (this.DxDJysLV5r == null) {
                int[] iArr = new int[1];
                this.DxDJysLV5r = iArr;
                this.frameworkCryptoInfo.numBytesOfClearData = iArr;
            }
            int[] iArr2 = this.DxDJysLV5r;
            iArr2[0] = iArr2[0] + i;
        }
    }

    public final void eyd3OXAZgV(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.R7N8DF4OVS = i;
        this.DxDJysLV5r = iArr;
        this.BsUTWEAMAI = iArr2;
        this.Wja3o2vx62 = bArr;
        this.HISPj7KHQ7 = bArr2;
        this.eyd3OXAZgV = i2;
        this.cWbN6pumKk = i3;
        this.SJowARcXwM = i4;
        MediaCodec.CryptoInfo cryptoInfo = this.frameworkCryptoInfo;
        cryptoInfo.numSubSamples = i;
        cryptoInfo.numBytesOfClearData = iArr;
        cryptoInfo.numBytesOfEncryptedData = iArr2;
        cryptoInfo.key = bArr;
        cryptoInfo.iv = bArr2;
        cryptoInfo.mode = i2;
        if (C4650Oooo0o0.HISPj7KHQ7 >= 24) {
            C4307eyd3OXAZgV eyd3oxazgv = this.patternHolder;
            eyd3oxazgv.getClass();
            C4307eyd3OXAZgV.HISPj7KHQ7(eyd3oxazgv, i3, i4);
        }
    }
}
