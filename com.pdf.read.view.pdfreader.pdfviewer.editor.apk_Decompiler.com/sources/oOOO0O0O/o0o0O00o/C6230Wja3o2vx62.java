package oOOO0O0O.o0o0O00o;

/* renamed from: oOOO0O0O.o0o0O00o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6230Wja3o2vx62 {
    private final int[] coefficients;
    private final C6229HISPj7KHQ7 field;

    public C6230Wja3o2vx62(C6229HISPj7KHQ7 hISPj7KHQ7, int[] iArr) {
        if (iArr.length != 0) {
            this.field = hISPj7KHQ7;
            int length = iArr.length;
            int i = 1;
            if (length <= 1 || iArr[0] != 0) {
                this.coefficients = iArr;
                return;
            }
            while (i < length && iArr[i] == 0) {
                i++;
            }
            if (i == length) {
                this.coefficients = new int[]{0};
                return;
            }
            int i2 = length - i;
            int[] iArr2 = new int[i2];
            this.coefficients = iArr2;
            System.arraycopy(iArr, i, iArr2, 0, i2);
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean BsUTWEAMAI() {
        return this.coefficients[0] == 0;
    }

    public final int DxDJysLV5r() {
        return this.coefficients.length - 1;
    }

    public final C6230Wja3o2vx62 HISPj7KHQ7(C6230Wja3o2vx62 wja3o2vx62) {
        if (!this.field.equals(wja3o2vx62.field)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (BsUTWEAMAI()) {
            return wja3o2vx62;
        } else {
            if (wja3o2vx62.BsUTWEAMAI()) {
                return this;
            }
            int[] iArr = this.coefficients;
            int[] iArr2 = wja3o2vx62.coefficients;
            if (iArr.length <= iArr2.length) {
                int[] iArr3 = iArr;
                iArr = iArr2;
                iArr2 = iArr3;
            }
            int[] iArr4 = new int[iArr.length];
            int length = iArr.length - iArr2.length;
            System.arraycopy(iArr, 0, iArr4, 0, length);
            for (int i = length; i < iArr.length; i++) {
                iArr4[i] = iArr2[i - length] ^ iArr[i];
            }
            return new C6230Wja3o2vx62(this.field, iArr4);
        }
    }

    public final C6230Wja3o2vx62 R7N8DF4OVS(C6230Wja3o2vx62 wja3o2vx62) {
        if (!this.field.equals(wja3o2vx62.field)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (BsUTWEAMAI() || wja3o2vx62.BsUTWEAMAI()) {
            return this.field.DxDJysLV5r();
        } else {
            int[] iArr = this.coefficients;
            int length = iArr.length;
            int[] iArr2 = wja3o2vx62.coefficients;
            int length2 = iArr2.length;
            int[] iArr3 = new int[((length + length2) - 1)];
            for (int i = 0; i < length; i++) {
                int i2 = iArr[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = i + i3;
                    iArr3[i4] = iArr3[i4] ^ this.field.cWbN6pumKk(i2, iArr2[i3]);
                }
            }
            return new C6230Wja3o2vx62(this.field, iArr3);
        }
    }

    public final C6230Wja3o2vx62[] Wja3o2vx62(C6230Wja3o2vx62 wja3o2vx62) {
        if (!this.field.equals(wja3o2vx62.field)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!wja3o2vx62.BsUTWEAMAI()) {
            C6230Wja3o2vx62 DxDJysLV5r = this.field.DxDJysLV5r();
            int DxDJysLV5r2 = wja3o2vx62.DxDJysLV5r();
            int[] iArr = wja3o2vx62.coefficients;
            int BsUTWEAMAI = this.field.BsUTWEAMAI(iArr[(iArr.length - 1) - DxDJysLV5r2]);
            C6230Wja3o2vx62 wja3o2vx622 = this;
            while (wja3o2vx622.DxDJysLV5r() >= wja3o2vx62.DxDJysLV5r() && !wja3o2vx622.BsUTWEAMAI()) {
                int DxDJysLV5r3 = wja3o2vx622.DxDJysLV5r() - wja3o2vx62.DxDJysLV5r();
                C6229HISPj7KHQ7 hISPj7KHQ7 = this.field;
                int DxDJysLV5r4 = wja3o2vx622.DxDJysLV5r();
                int[] iArr2 = wja3o2vx622.coefficients;
                int cWbN6pumKk = hISPj7KHQ7.cWbN6pumKk(iArr2[(iArr2.length - 1) - DxDJysLV5r4], BsUTWEAMAI);
                C6230Wja3o2vx62 cWbN6pumKk2 = wja3o2vx62.cWbN6pumKk(DxDJysLV5r3, cWbN6pumKk);
                DxDJysLV5r = DxDJysLV5r.HISPj7KHQ7(this.field.HISPj7KHQ7(DxDJysLV5r3, cWbN6pumKk));
                wja3o2vx622 = wja3o2vx622.HISPj7KHQ7(cWbN6pumKk2);
            }
            return new C6230Wja3o2vx62[]{DxDJysLV5r, wja3o2vx622};
        } else {
            throw new IllegalArgumentException("Divide by 0");
        }
    }

    public final C6230Wja3o2vx62 cWbN6pumKk(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        } else if (i2 == 0) {
            return this.field.DxDJysLV5r();
        } else {
            int length = this.coefficients.length;
            int[] iArr = new int[(i + length)];
            for (int i3 = 0; i3 < length; i3++) {
                iArr[i3] = this.field.cWbN6pumKk(this.coefficients[i3], i2);
            }
            return new C6230Wja3o2vx62(this.field, iArr);
        }
    }

    public final int[] eyd3OXAZgV() {
        return this.coefficients;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(DxDJysLV5r() * 8);
        for (int DxDJysLV5r = DxDJysLV5r(); DxDJysLV5r >= 0; DxDJysLV5r--) {
            int[] iArr = this.coefficients;
            int i = iArr[(iArr.length - 1) - DxDJysLV5r];
            if (i != 0) {
                if (i < 0) {
                    sb.append(" - ");
                    i = -i;
                } else if (sb.length() > 0) {
                    sb.append(" + ");
                }
                if (DxDJysLV5r == 0 || i != 1) {
                    int R7N8DF4OVS = this.field.R7N8DF4OVS(i);
                    if (R7N8DF4OVS == 0) {
                        sb.append('1');
                    } else if (R7N8DF4OVS == 1) {
                        sb.append('a');
                    } else {
                        sb.append("a^");
                        sb.append(R7N8DF4OVS);
                    }
                }
                if (DxDJysLV5r != 0) {
                    if (DxDJysLV5r == 1) {
                        sb.append('x');
                    } else {
                        sb.append("x^");
                        sb.append(DxDJysLV5r);
                    }
                }
            }
        }
        return sb.toString();
    }
}
