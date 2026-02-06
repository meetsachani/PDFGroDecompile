package oOOO0O0O.o00o000;

import oOOO0O0O.o000Oo00.BsUTWEAMAI;
import oOOO0O0O.o000Oo00.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o00o000.OooO0Oo  reason: case insensitive filesystem */
public abstract class C2653OooO0Oo extends C2652OooO0OO {
    public final int DxDJysLV5r;
    public BsUTWEAMAI[] HISPj7KHQ7 = null;
    public String Wja3o2vx62;
    public int eyd3OXAZgV = 0;

    public C2653OooO0Oo() {
    }

    public BsUTWEAMAI[] getPathData() {
        return this.HISPj7KHQ7;
    }

    public String getPathName() {
        return this.Wja3o2vx62;
    }

    public void setPathData(BsUTWEAMAI[] bsUTWEAMAIArr) {
        BsUTWEAMAI[] bsUTWEAMAIArr2 = this.HISPj7KHQ7;
        boolean z = false;
        if (bsUTWEAMAIArr2 != null && bsUTWEAMAIArr != null && bsUTWEAMAIArr2.length == bsUTWEAMAIArr.length) {
            int i = 0;
            while (true) {
                if (i < bsUTWEAMAIArr2.length) {
                    if (bsUTWEAMAIArr2[i].mType != bsUTWEAMAIArr[i].mType || bsUTWEAMAIArr2[i].mParams.length != bsUTWEAMAIArr[i].mParams.length) {
                        break;
                    }
                    i++;
                } else {
                    z = true;
                    break;
                }
            }
        }
        if (!z) {
            this.HISPj7KHQ7 = R7N8DF4OVS.eyd3OXAZgV(bsUTWEAMAIArr);
            return;
        }
        BsUTWEAMAI[] bsUTWEAMAIArr3 = this.HISPj7KHQ7;
        for (int i2 = 0; i2 < bsUTWEAMAIArr.length; i2++) {
            bsUTWEAMAIArr3[i2].mType = bsUTWEAMAIArr[i2].mType;
            for (int i3 = 0; i3 < bsUTWEAMAIArr[i2].mParams.length; i3++) {
                bsUTWEAMAIArr3[i2].mParams[i3] = bsUTWEAMAIArr[i2].mParams[i3];
            }
        }
    }

    public C2653OooO0Oo(C2653OooO0Oo oooO0Oo) {
        this.Wja3o2vx62 = oooO0Oo.Wja3o2vx62;
        this.DxDJysLV5r = oooO0Oo.DxDJysLV5r;
        this.HISPj7KHQ7 = R7N8DF4OVS.eyd3OXAZgV(oooO0Oo.HISPj7KHQ7);
    }
}
