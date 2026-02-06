package oOOO0O0O.o000oOoo;

import java.util.Arrays;

/* renamed from: oOOO0O0O.o000oOoo.OooO0Oo  reason: case insensitive filesystem */
public final class C1677OooO0Oo implements C1679OooO0o0, C1701OooOoo0 {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C1677OooO0Oo(int i) {
        this.HISPj7KHQ7 = i;
    }

    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return Arrays.copyOfRange(bArr, i, i2 + i);
            default:
                byte[] bArr2 = new byte[i2];
                System.arraycopy(bArr, i, bArr2, 0, i2);
                return bArr2;
        }
    }
}
