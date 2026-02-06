package oOOO0O0O.o00O00Oo;

import android.media.MediaCodec;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O00Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C1926DxDJysLV5r {
    public int[] BsUTWEAMAI;
    public int[] DxDJysLV5r;
    public byte[] HISPj7KHQ7;
    public int R7N8DF4OVS;
    public int SJowARcXwM;
    public byte[] Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;
    private final MediaCodec.CryptoInfo frameworkCryptoInfo;
    private final C1934eyd3OXAZgV patternHolder;

    public C1926DxDJysLV5r() {
        MediaCodec.CryptoInfo cryptoInfo = new MediaCodec.CryptoInfo();
        this.frameworkCryptoInfo = cryptoInfo;
        this.patternHolder = C1919OooOo0o.HISPj7KHQ7 >= 24 ? new C1934eyd3OXAZgV(cryptoInfo) : null;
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
        if (C1919OooOo0o.HISPj7KHQ7 >= 24) {
            C1934eyd3OXAZgV eyd3oxazgv = this.patternHolder;
            eyd3oxazgv.getClass();
            C1934eyd3OXAZgV.HISPj7KHQ7(eyd3oxazgv, i3, i4);
        }
    }
}
