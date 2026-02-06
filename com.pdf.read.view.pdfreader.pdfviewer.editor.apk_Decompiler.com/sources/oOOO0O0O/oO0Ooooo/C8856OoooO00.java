package oOOO0O0O.oO0oooOo;

import oOOO0O0O.oOOO00oO.OooO00o;

/* renamed from: oOOO0O0O.oO0oooOo.OoooO00  reason: case insensitive filesystem */
public final class C8856OoooO00 extends C8813OooO00o {
    public final C8825OooOOO0 OooO() {
        return this;
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO00o(OooOo0O(), 24, z);
    }

    public final int OooO0o0(boolean z) {
        return C8823OooOO0o.DxDJysLV5r(OooOo0O().length, z);
    }

    public final C8825OooOOO0 OooOO0() {
        return this;
    }

    public final byte[] OooOo0O() {
        byte[] bArr = this.o0000OO0;
        if (bArr[bArr.length - 1] == 90) {
            if (!OooOOo0()) {
                byte[] bArr2 = new byte[(bArr.length + 4)];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length - 1);
                System.arraycopy(OooO00o.eyd3OXAZgV("0000Z"), 0, bArr2, bArr.length - 1, 5);
                return bArr2;
            } else if (!OooOOo()) {
                byte[] bArr3 = new byte[(bArr.length + 2)];
                System.arraycopy(bArr, 0, bArr3, 0, bArr.length - 1);
                System.arraycopy(OooO00o.eyd3OXAZgV("00Z"), 0, bArr3, bArr.length - 1, 3);
                return bArr3;
            } else if (OooOOOo()) {
                int length = bArr.length - 2;
                while (length > 0 && bArr[length] == 48) {
                    length--;
                }
                if (bArr[length] == 46) {
                    byte[] bArr4 = new byte[(length + 1)];
                    System.arraycopy(bArr, 0, bArr4, 0, length);
                    bArr4[length] = 90;
                    return bArr4;
                }
                byte[] bArr5 = new byte[(length + 2)];
                int i = length + 1;
                System.arraycopy(bArr, 0, bArr5, 0, i);
                bArr5[i] = 90;
                return bArr5;
            }
        }
        return bArr;
    }
}
