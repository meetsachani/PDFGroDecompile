package oOOO0O0O.oOO0oOoO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0oOO.C9109HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0oOoO.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C9144OyIbF7L6XB extends C9109HISPj7KHQ7 {
    private final C9143HISPj7KHQ7 pk;

    public C9144OyIbF7L6XB(C9148cWbN6pumKk cwbn6pumkk, byte[] bArr) {
        super(cwbn6pumkk, false);
        int Wja3o2vx62 = cwbn6pumkk.Wja3o2vx62();
        int i = Wja3o2vx62 * 2;
        if (bArr.length == i) {
            this.pk = new C9143HISPj7KHQ7(C3607eyd3OXAZgV.OooOOo(0, Wja3o2vx62, bArr), C3607eyd3OXAZgV.OooOOo(Wja3o2vx62, i, bArr));
            return;
        }
        throw new IllegalArgumentException("public key encoding does not match parameters");
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[4];
        C4651Wja3o2vx62.OooOoo0(C9148cWbN6pumKk.HISPj7KHQ7((C9148cWbN6pumKk) this.o0000OO).intValue(), 0, bArr);
        C9143HISPj7KHQ7 hISPj7KHQ7 = this.pk;
        return C3607eyd3OXAZgV.OooOOO(bArr, hISPj7KHQ7.HISPj7KHQ7, hISPj7KHQ7.Wja3o2vx62);
    }
}
