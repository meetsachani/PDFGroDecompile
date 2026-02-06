package oOOO0O0O.oOOO00Oo;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.slf4j.Marker;

public final class BsUTWEAMAI {
    private int[] coefficients;
    private int degree;
    private Wja3o2vx62 field;

    public BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, int i) {
        this.field = wja3o2vx62;
        this.degree = i;
        int[] iArr = new int[(i + 1)];
        this.coefficients = iArr;
        iArr[i] = 1;
    }

    public static int eyd3OXAZgV(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    public final int BsUTWEAMAI(int i) {
        int[] iArr = this.coefficients;
        int i2 = this.degree;
        int i3 = iArr[i2];
        for (int i4 = i2 - 1; i4 >= 0; i4--) {
            i3 = this.field.R7N8DF4OVS(i3, i) ^ this.coefficients[i4];
        }
        return i3;
    }

    public final void DxDJysLV5r() {
        int length = this.coefficients.length;
        do {
            this.degree = length - 1;
            length = this.degree;
            if (length < 0 || this.coefficients[length] != 0) {
            }
            this.degree = length - 1;
            length = this.degree;
            return;
        } while (this.coefficients[length] != 0);
    }

    public final int[] HISPj7KHQ7(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            Wja3o2vx62 wja3o2vx62 = this.field;
            int i = iArr3[length];
            int i2 = iArr[length];
            wja3o2vx62.getClass();
            iArr3[length] = i ^ i2;
        }
        return iArr3;
    }

    public final void OooO00o(int i) {
        if (this.field.BsUTWEAMAI(i)) {
            this.coefficients = OooO0OO(i, this.coefficients);
            DxDJysLV5r();
            return;
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public final BsUTWEAMAI OooO0O0(int i) {
        if (this.field.BsUTWEAMAI(i)) {
            return new BsUTWEAMAI(this.field, OooO0OO(i, this.coefficients));
        }
        throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
    }

    public final int[] OooO0OO(int i, int[] iArr) {
        int eyd3OXAZgV = eyd3OXAZgV(iArr);
        if (eyd3OXAZgV == -1 || i == 0) {
            return new int[1];
        }
        if (i == 1) {
            int[] iArr2 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            return iArr2;
        }
        int[] iArr3 = new int[(eyd3OXAZgV + 1)];
        while (eyd3OXAZgV >= 0) {
            iArr3[eyd3OXAZgV] = this.field.R7N8DF4OVS(iArr[eyd3OXAZgV], i);
            eyd3OXAZgV--;
        }
        return iArr3;
    }

    public final BsUTWEAMAI OyIbF7L6XB(BsUTWEAMAI bsUTWEAMAI) {
        int[] iArr;
        int[] iArr2 = this.coefficients;
        int[] iArr3 = bsUTWEAMAI.coefficients;
        int eyd3OXAZgV = eyd3OXAZgV(iArr3);
        if (eyd3OXAZgV != -1) {
            int length = iArr2.length;
            int[] iArr4 = new int[length];
            int eyd3OXAZgV2 = eyd3OXAZgV(iArr3);
            int DxDJysLV5r = this.field.DxDJysLV5r(eyd3OXAZgV2 == -1 ? 0 : iArr3[eyd3OXAZgV2]);
            System.arraycopy(iArr2, 0, iArr4, 0, length);
            while (eyd3OXAZgV <= eyd3OXAZgV(iArr4)) {
                Wja3o2vx62 wja3o2vx62 = this.field;
                int eyd3OXAZgV3 = eyd3OXAZgV(iArr4);
                int R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS(eyd3OXAZgV3 == -1 ? 0 : iArr4[eyd3OXAZgV3], DxDJysLV5r);
                int eyd3OXAZgV4 = eyd3OXAZgV(iArr4) - eyd3OXAZgV;
                int eyd3OXAZgV5 = eyd3OXAZgV(iArr3);
                if (eyd3OXAZgV5 == -1) {
                    iArr = new int[1];
                } else {
                    int[] iArr5 = new int[(eyd3OXAZgV5 + eyd3OXAZgV4 + 1)];
                    System.arraycopy(iArr3, 0, iArr5, eyd3OXAZgV4, eyd3OXAZgV5 + 1);
                    iArr = iArr5;
                }
                iArr4 = HISPj7KHQ7(OooO0OO(R7N8DF4OVS, iArr), iArr4);
            }
            return new BsUTWEAMAI(this.field, iArr4);
        }
        throw new ArithmeticException("Division by zero");
    }

    public final int R7N8DF4OVS(int i) {
        if (i < 0 || i > this.degree) {
            return 0;
        }
        return this.coefficients[i];
    }

    public final byte[] SJowARcXwM() {
        int i = 8;
        int i2 = 1;
        while (this.field.Wja3o2vx62() > i) {
            i2++;
            i += 8;
        }
        byte[] bArr = new byte[(this.coefficients.length * i2)];
        int i3 = 0;
        for (int i4 = 0; i4 < this.coefficients.length; i4++) {
            int i5 = 0;
            while (i5 < i) {
                bArr[i3] = (byte) (this.coefficients[i4] >>> i5);
                i5 += 8;
                i3++;
            }
        }
        return bArr;
    }

    public final void Wja3o2vx62(BsUTWEAMAI bsUTWEAMAI) {
        this.coefficients = HISPj7KHQ7(this.coefficients, bsUTWEAMAI.coefficients);
        DxDJysLV5r();
    }

    public final int cWbN6pumKk() {
        int[] iArr = this.coefficients;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof BsUTWEAMAI)) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
            if (this.field.equals(bsUTWEAMAI.field) && this.degree == bsUTWEAMAI.degree) {
                int[] iArr = this.coefficients;
                int[] iArr2 = bsUTWEAMAI.coefficients;
                int eyd3OXAZgV = eyd3OXAZgV(iArr);
                if (eyd3OXAZgV == eyd3OXAZgV(iArr2)) {
                    int i = 0;
                    while (i <= eyd3OXAZgV) {
                        if (iArr[i] == iArr2[i]) {
                            i++;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.field.hashCode();
        int i = 0;
        while (true) {
            int[] iArr = this.coefficients;
            if (i >= iArr.length) {
                return hashCode;
            }
            hashCode = (hashCode * 31) + iArr[i];
            i++;
        }
    }

    public final String toString() {
        String str = " Polynomial over " + this.field.toString() + ": \n";
        for (int i = 0; i < this.coefficients.length; i++) {
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(this.field.HISPj7KHQ7(this.coefficients[i]));
            OooOO0O.append("Y^");
            OooOO0O.append(i);
            OooOO0O.append(Marker.ANY_NON_NULL_MARKER);
            str = OooOO0O.toString();
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(str, ";");
    }

    public BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, byte[] bArr) {
        this.field = wja3o2vx62;
        int i = 8;
        int i2 = 1;
        while (wja3o2vx62.Wja3o2vx62() > i) {
            i2++;
            i += 8;
        }
        if (bArr.length % i2 == 0) {
            this.coefficients = new int[(bArr.length / i2)];
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int[] iArr = this.coefficients;
                if (i3 < iArr.length) {
                    int i5 = 0;
                    while (i5 < i) {
                        int[] iArr2 = this.coefficients;
                        iArr2[i3] = ((bArr[i4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << i5) ^ iArr2[i3];
                        i5 += 8;
                        i4++;
                    }
                    if (this.field.BsUTWEAMAI(this.coefficients[i3])) {
                        i3++;
                    } else {
                        throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                    }
                } else if (iArr.length == 1 || iArr[iArr.length - 1] != 0) {
                    DxDJysLV5r();
                    return;
                } else {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
            }
        } else {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
    }

    public BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, int[] iArr) {
        int[] iArr2;
        this.field = wja3o2vx62;
        int eyd3OXAZgV = eyd3OXAZgV(iArr);
        if (eyd3OXAZgV == -1) {
            iArr2 = new int[1];
        } else {
            int i = eyd3OXAZgV + 1;
            if (iArr.length == i) {
                iArr2 = new int[iArr.length];
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            } else {
                int[] iArr3 = new int[i];
                System.arraycopy(iArr, 0, iArr3, 0, i);
                iArr2 = iArr3;
            }
        }
        this.coefficients = iArr2;
        DxDJysLV5r();
    }

    public BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        this.field = bsUTWEAMAI.field;
        this.degree = bsUTWEAMAI.degree;
        int[] iArr = bsUTWEAMAI.coefficients;
        int[] iArr2 = new int[iArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        this.coefficients = iArr2;
    }
}
