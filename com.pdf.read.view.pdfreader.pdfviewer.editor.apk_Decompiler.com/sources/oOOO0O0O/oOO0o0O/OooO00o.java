package oOOO0O0O.oOO0O0o;

import org.bouncycastle.jcajce.provider.drbg.Wja3o2vx62;

public final class OooO00o implements OyIbF7L6XB {
    public final int HISPj7KHQ7;
    public final /* synthetic */ int Wja3o2vx62;
    public final /* synthetic */ OooO0O0 eyd3OXAZgV;

    public OooO00o(OooO0O0 oooO0O0, int i) {
        this.eyd3OXAZgV = oooO0O0;
        this.Wja3o2vx62 = i;
        this.HISPj7KHQ7 = (i + 7) / 8;
    }

    public final byte[] HISPj7KHQ7(long j) {
        int i;
        OooO0O0 oooO0O0;
        int i2 = this.HISPj7KHQ7;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (true) {
            i = i2 / 8;
            oooO0O0 = this.eyd3OXAZgV;
            if (i3 >= i) {
                break;
            }
            int i4 = Wja3o2vx62.HISPj7KHQ7;
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            byte[] generateSeed = oooO0O0.random.generateSeed(8);
            System.arraycopy(generateSeed, 0, bArr, i3 * 8, generateSeed.length);
            i3++;
        }
        int i5 = i2 - (i * 8);
        if (i5 != 0) {
            int i6 = Wja3o2vx62.HISPj7KHQ7;
            try {
                Thread.sleep(j);
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
            byte[] generateSeed2 = oooO0O0.random.generateSeed(i5);
            System.arraycopy(generateSeed2, 0, bArr, i2 - generateSeed2.length, generateSeed2.length);
        }
        return bArr;
    }

    public final byte[] Wja3o2vx62() {
        return HISPj7KHQ7(0);
    }

    public final int eyd3OXAZgV() {
        return this.Wja3o2vx62;
    }
}
