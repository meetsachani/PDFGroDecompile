package oOOO0O0O.oOO0oOoO;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOO0oOO.C9109HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0oOoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C9146SJowARcXwM extends C9109HISPj7KHQ7 {
    public final C9147Wja3o2vx62 o0000OOO;
    public final C9143HISPj7KHQ7 o0000OOo;

    public C9146SJowARcXwM(C9148cWbN6pumKk cwbn6pumkk, byte[] bArr) {
        super(cwbn6pumkk, true);
        int Wja3o2vx62 = cwbn6pumkk.Wja3o2vx62();
        int i = Wja3o2vx62 * 4;
        if (bArr.length == i) {
            int i2 = Wja3o2vx62 * 2;
            this.o0000OOO = new C9147Wja3o2vx62(C3607eyd3OXAZgV.OooOOo(0, Wja3o2vx62, bArr), C3607eyd3OXAZgV.OooOOo(Wja3o2vx62, i2, bArr));
            int i3 = Wja3o2vx62 * 3;
            this.o0000OOo = new C9143HISPj7KHQ7(C3607eyd3OXAZgV.OooOOo(i2, i3, bArr), C3607eyd3OXAZgV.OooOOo(i3, i, bArr));
            return;
        }
        throw new IllegalArgumentException("private key encoding does not match parameters");
    }

    public final byte[] getEncoded() {
        byte[] bArr = new byte[4];
        C4651Wja3o2vx62.OooOoo0(C9148cWbN6pumKk.HISPj7KHQ7((C9148cWbN6pumKk) this.o0000OO).intValue(), 0, bArr);
        C9147Wja3o2vx62 wja3o2vx62 = this.o0000OOO;
        byte[] bArr2 = wja3o2vx62.HISPj7KHQ7;
        C9143HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOo;
        return C3607eyd3OXAZgV.OooOOO0(bArr, C3607eyd3OXAZgV.OooOOOO(bArr2, wja3o2vx62.Wja3o2vx62, hISPj7KHQ7.HISPj7KHQ7, hISPj7KHQ7.Wja3o2vx62));
    }
}
