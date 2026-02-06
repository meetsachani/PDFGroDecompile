package oOOO0O0O.ooooOOo0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oOO0Oo0O.C9047HISPj7KHQ7;
import oOOO0O0O.oOO0Oo0O.C9048Wja3o2vx62;
import oOOO0O0O.oOO0Oo0o.C9052Wja3o2vx62;

/* renamed from: oOOO0O0O.ooooOOo0.OooOo0o  reason: case insensitive filesystem */
public final class C10054OooOo0o extends C10032HISPj7KHQ7 {
    private final byte[] data;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C10054OooOo0o(byte[] bArr) {
        super(true);
        if (bArr.length == 32) {
            byte[] bArr2 = new byte[32];
            this.data = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, 32);
            return;
        }
        throw new IllegalArgumentException("'buf' must have length 32");
    }

    public final OooOo HISPj7KHQ7() {
        byte[] bArr = new byte[32];
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        C9052Wja3o2vx62.SJowARcXwM(C9047HISPj7KHQ7.INSTANCE, this.data, iArr, iArr2);
        C9048Wja3o2vx62.Wja3o2vx62(iArr2, iArr, iArr, iArr2);
        C9048Wja3o2vx62.OooO00o(iArr2, iArr2);
        C9048Wja3o2vx62.OooO0Oo(iArr, iArr2, iArr);
        C9048Wja3o2vx62.OooO0o0(iArr);
        C9048Wja3o2vx62.SJowARcXwM(iArr, 0, bArr, 0);
        C9048Wja3o2vx62.SJowARcXwM(iArr, 5, bArr, 16);
        return new OooOo(bArr, 0);
    }

    public final byte[] getEncoded() {
        return C3607eyd3OXAZgV.OooO0o(this.data);
    }
}
