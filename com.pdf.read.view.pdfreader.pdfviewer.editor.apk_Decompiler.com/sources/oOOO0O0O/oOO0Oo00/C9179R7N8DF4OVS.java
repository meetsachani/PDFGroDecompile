package oOOO0O0O.oOO0oo00;

import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO00Ooo.C8939OooO00o;
import oOOO0O0O.oOO00Ooo.C8943OooO0o0;
import oOOO0O0O.oOO00o0.OooO0O0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.oOO0oo00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C9179R7N8DF4OVS {
    private final C8939OooO00o digest;
    private final int digestSize;

    public C9179R7N8DF4OVS(int i, C8812OooO oooO) {
        if (oooO != null) {
            this.digest = C9183eyd3OXAZgV.HISPj7KHQ7(oooO);
            this.digestSize = i;
            return;
        }
        throw new NullPointerException("digest == null");
    }

    public final byte[] DxDJysLV5r(byte[] bArr, int i, byte[] bArr2) {
        byte[] Oooo0o0 = C9591OooOO0o.Oooo0o0(this.digestSize, (long) i);
        this.digest.cWbN6pumKk(0, Oooo0o0.length, Oooo0o0);
        this.digest.cWbN6pumKk(0, bArr.length, bArr);
        this.digest.cWbN6pumKk(0, bArr2.length, bArr2);
        int i2 = this.digestSize;
        byte[] bArr3 = new byte[i2];
        C8939OooO00o oooO00o = this.digest;
        if (oooO00o instanceof C8943OooO0o0) {
            ((OooO0O0) ((C8943OooO0o0) oooO00o)).OooO0OO(0, i2, bArr3);
        } else {
            oooO00o.R7N8DF4OVS(0, bArr3);
        }
        return bArr3;
    }

    public final byte[] HISPj7KHQ7(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.digestSize;
        if (length != i) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == i) {
            return DxDJysLV5r(bArr, 0, bArr2);
        } else {
            throw new IllegalArgumentException("wrong in length");
        }
    }

    public final byte[] Wja3o2vx62(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.digestSize;
        if (length != i) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == i * 2) {
            return DxDJysLV5r(bArr, 1, bArr2);
        } else {
            throw new IllegalArgumentException("wrong in length");
        }
    }

    public final byte[] eyd3OXAZgV(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.digestSize) {
            throw new IllegalArgumentException("wrong key length");
        } else if (bArr2.length == 32) {
            return DxDJysLV5r(bArr, 3, bArr2);
        } else {
            throw new IllegalArgumentException("wrong address length");
        }
    }
}
