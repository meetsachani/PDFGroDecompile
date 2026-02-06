package oOOO0O0O.o0ooO0o0;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOO00Ooo.C8938HISPj7KHQ7;
import oOOO0O0O.oOO00o.C8950HISPj7KHQ7;
import oOOO0O0O.oOO00o0O.C8956Wja3o2vx62;
import oOOO0O0O.ooooOOo0.C10051OooOOoo;

/* renamed from: oOOO0O0O.o0ooO0o0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6786Wja3o2vx62 {
    private C8938HISPj7KHQ7 cbc = new C8950HISPj7KHQ7(new C8956Wja3o2vx62());

    public C6786Wja3o2vx62(boolean z, byte[] bArr) {
        this.cbc.eyd3OXAZgV(z, new C10051OooOOoo(bArr));
    }

    public final byte[] HISPj7KHQ7(int i, byte[] bArr) {
        if (i % this.cbc.Wja3o2vx62() == 0) {
            byte[] bArr2 = new byte[i];
            int i2 = 0;
            int i3 = 0;
            while (i > 0) {
                this.cbc.HISPj7KHQ7(bArr, i2, i3, bArr2);
                i -= this.cbc.Wja3o2vx62();
                i3 += this.cbc.Wja3o2vx62();
                i2 += this.cbc.Wja3o2vx62();
            }
            return bArr2;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Not multiple of block: "));
    }
}
