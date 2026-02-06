package oOOO0O0O.oOO0OOo;

import java.math.BigInteger;
import oOOO0O0O.o00O00O.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0OOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8988Wja3o2vx62 extends HISPj7KHQ7 {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ byte[] o0000OOO;
    public final /* synthetic */ SJowARcXwM o0000OOo;

    public C8988Wja3o2vx62(SJowARcXwM sJowARcXwM, int i, int i2, byte[] bArr) {
        this.o0000OOo = sJowARcXwM;
        this.o0000OO0 = i;
        this.o0000OO = i2;
        this.o0000OOO = bArr;
    }

    public final int OooOOo0() {
        return this.o0000OO0;
    }

    public final OooO OooOo0(int i) {
        int i2 = this.o0000OO;
        byte[] bArr = new byte[i2];
        byte[] bArr2 = new byte[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < this.o0000OO0; i4++) {
            int i5 = ((i4 ^ i) - 1) >> 31;
            for (int i6 = 0; i6 < i2; i6++) {
                byte b2 = bArr[i6];
                byte[] bArr3 = this.o0000OOO;
                bArr[i6] = (byte) (b2 ^ (bArr3[i3 + i6] & i5));
                bArr2[i6] = (byte) (bArr2[i6] ^ (bArr3[(i3 + i2) + i6] & i5));
            }
            i3 += i2 * 2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        SJowARcXwM sJowARcXwM = this.o0000OOo;
        return sJowARcXwM.DxDJysLV5r(sJowARcXwM.SJowARcXwM(bigInteger), sJowARcXwM.SJowARcXwM(new BigInteger(1, bArr2)));
    }
}
