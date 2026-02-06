package oOOO0O0O.oOOO00Oo;

public final class R7N8DF4OVS {
    public final BsUTWEAMAI[] HISPj7KHQ7;
    public final BsUTWEAMAI[] Wja3o2vx62;
    private Wja3o2vx62 field;
    private BsUTWEAMAI p;

    public R7N8DF4OVS(Wja3o2vx62 wja3o2vx62, BsUTWEAMAI bsUTWEAMAI) {
        int i;
        int R7N8DF4OVS;
        this.field = wja3o2vx62;
        this.p = bsUTWEAMAI;
        int cWbN6pumKk = bsUTWEAMAI.cWbN6pumKk();
        this.HISPj7KHQ7 = new BsUTWEAMAI[cWbN6pumKk];
        int i2 = 0;
        while (true) {
            i = cWbN6pumKk >> 1;
            if (i2 >= i) {
                break;
            }
            int i3 = i2 << 1;
            int[] iArr = new int[(i3 + 1)];
            iArr[i3] = 1;
            this.HISPj7KHQ7[i2] = new BsUTWEAMAI(this.field, iArr);
            i2++;
        }
        while (i < cWbN6pumKk) {
            int i4 = i << 1;
            int[] iArr2 = new int[(i4 + 1)];
            iArr2[i4] = 1;
            this.HISPj7KHQ7[i] = new BsUTWEAMAI(this.field, iArr2).OyIbF7L6XB(this.p);
            i++;
        }
        int cWbN6pumKk2 = this.p.cWbN6pumKk();
        BsUTWEAMAI[] bsUTWEAMAIArr = new BsUTWEAMAI[cWbN6pumKk2];
        int i5 = cWbN6pumKk2 - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            bsUTWEAMAIArr[i6] = new BsUTWEAMAI(this.HISPj7KHQ7[i6]);
        }
        this.Wja3o2vx62 = new BsUTWEAMAI[cWbN6pumKk2];
        while (i5 >= 0) {
            this.Wja3o2vx62[i5] = new BsUTWEAMAI(this.field, i5);
            i5--;
        }
        for (int i7 = 0; i7 < cWbN6pumKk2; i7++) {
            if (bsUTWEAMAIArr[i7].R7N8DF4OVS(i7) == 0) {
                int i8 = i7 + 1;
                boolean z = false;
                while (i8 < cWbN6pumKk2) {
                    if (bsUTWEAMAIArr[i8].R7N8DF4OVS(i7) != 0) {
                        BsUTWEAMAI bsUTWEAMAI2 = bsUTWEAMAIArr[i7];
                        bsUTWEAMAIArr[i7] = bsUTWEAMAIArr[i8];
                        bsUTWEAMAIArr[i8] = bsUTWEAMAI2;
                        BsUTWEAMAI[] bsUTWEAMAIArr2 = this.Wja3o2vx62;
                        BsUTWEAMAI bsUTWEAMAI3 = bsUTWEAMAIArr2[i7];
                        bsUTWEAMAIArr2[i7] = bsUTWEAMAIArr2[i8];
                        bsUTWEAMAIArr2[i8] = bsUTWEAMAI3;
                        i8 = cWbN6pumKk2;
                        z = true;
                    }
                    i8++;
                }
                if (!z) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int DxDJysLV5r = this.field.DxDJysLV5r(bsUTWEAMAIArr[i7].R7N8DF4OVS(i7));
            bsUTWEAMAIArr[i7].OooO00o(DxDJysLV5r);
            this.Wja3o2vx62[i7].OooO00o(DxDJysLV5r);
            for (int i9 = 0; i9 < cWbN6pumKk2; i9++) {
                if (!(i9 == i7 || (R7N8DF4OVS = bsUTWEAMAIArr[i9].R7N8DF4OVS(i7)) == 0)) {
                    BsUTWEAMAI OooO0O0 = bsUTWEAMAIArr[i7].OooO0O0(R7N8DF4OVS);
                    BsUTWEAMAI OooO0O02 = this.Wja3o2vx62[i7].OooO0O0(R7N8DF4OVS);
                    bsUTWEAMAIArr[i9].Wja3o2vx62(OooO0O0);
                    this.Wja3o2vx62[i9].Wja3o2vx62(OooO0O02);
                }
            }
        }
    }
}
