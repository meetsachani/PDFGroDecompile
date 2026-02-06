package oOOO0O0O.oOO000Oo;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oooOo.C8850Oooo0o;

public final class Wja3o2vx62 extends C8850Oooo0o {
    public Wja3o2vx62(C8850Oooo0o oooo0o) {
        super(oooo0o.OooOO0o(), oooo0o.Wja3o2vx62());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NetscapeCertType: 0x");
        byte[] bArr = this.o0000OO0;
        int min = Math.min(5, bArr.length - 1);
        int i = 0;
        for (int i2 = 1; i2 < min; i2++) {
            i |= (255 & bArr[i2]) << ((i2 - 1) * 8);
        }
        if (1 <= min && min < 5) {
            i |= (((byte) (bArr[min] & (255 << (bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << ((min - 1) * 8);
        }
        return C0810OooO0o.OyIbF7L6XB(i, sb);
    }
}
