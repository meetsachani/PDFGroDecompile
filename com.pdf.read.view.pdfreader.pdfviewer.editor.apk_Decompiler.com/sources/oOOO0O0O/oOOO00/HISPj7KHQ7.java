package oOOO0O0O.oOOO00;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public final class HISPj7KHQ7 {
    private short[][][] coeff_alpha;
    private short[][][] coeff_beta;
    private short[] coeff_eta;
    private short[][] coeff_gamma;
    private int oi;
    private int vi;
    private int viNext;

    public HISPj7KHQ7(byte b2, byte b3, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        byte b4 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.vi = b4;
        byte b5 = b3 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.viNext = b5;
        this.oi = b5 - b4;
        this.coeff_alpha = sArr;
        this.coeff_beta = sArr2;
        this.coeff_gamma = sArr3;
        this.coeff_eta = sArr4;
    }

    public final short[][] DxDJysLV5r() {
        return this.coeff_gamma;
    }

    public final short[][][] HISPj7KHQ7() {
        return this.coeff_alpha;
    }

    public final short[][][] Wja3o2vx62() {
        return this.coeff_beta;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (obj == null || !(obj instanceof HISPj7KHQ7)) {
            return false;
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        if (this.vi != hISPj7KHQ7.vi || this.viNext != hISPj7KHQ7.viNext || this.oi != hISPj7KHQ7.oi) {
            return false;
        }
        short[][][] sArr = this.coeff_alpha;
        short[][][] sArr2 = hISPj7KHQ7.coeff_alpha;
        if (sArr.length != sArr2.length) {
            z = false;
        } else {
            z = true;
            for (int length = sArr.length - 1; length >= 0; length--) {
                z &= Wja3o2vx62.OooOo0(sArr[length], sArr2[length]);
            }
        }
        if (!z) {
            return false;
        }
        short[][][] sArr3 = this.coeff_beta;
        short[][][] sArr4 = hISPj7KHQ7.coeff_beta;
        if (sArr3.length != sArr4.length) {
            z2 = false;
        } else {
            z2 = true;
            for (int length2 = sArr3.length - 1; length2 >= 0; length2--) {
                z2 &= Wja3o2vx62.OooOo0(sArr3[length2], sArr4[length2]);
            }
        }
        return z2 && Wja3o2vx62.OooOo0(this.coeff_gamma, hISPj7KHQ7.coeff_gamma) && Wja3o2vx62.OooOo00(this.coeff_eta, hISPj7KHQ7.coeff_eta);
    }

    public final short[] eyd3OXAZgV() {
        return this.coeff_eta;
    }

    public final int hashCode() {
        int i = ((((this.vi * 37) + this.viNext) * 37) + this.oi) * 37;
        short[][][] sArr = this.coeff_alpha;
        int i2 = 0;
        for (int i3 = 0; i3 != sArr.length; i3++) {
            i2 = (i2 * 257) + C3607eyd3OXAZgV.OooOooo(sArr[i3]);
        }
        int i4 = (i2 + i) * 37;
        short[][][] sArr2 = this.coeff_beta;
        int i5 = 0;
        for (int i6 = 0; i6 != sArr2.length; i6++) {
            i5 = (i5 * 257) + C3607eyd3OXAZgV.OooOooo(sArr2[i6]);
        }
        return C3607eyd3OXAZgV.OooOooO(this.coeff_eta) + ((C3607eyd3OXAZgV.OooOooo(this.coeff_gamma) + ((i5 + i4) * 37)) * 37);
    }
}
