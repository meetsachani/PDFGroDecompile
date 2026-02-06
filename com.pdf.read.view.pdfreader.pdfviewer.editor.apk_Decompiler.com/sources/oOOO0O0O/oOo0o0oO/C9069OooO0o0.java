package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0o0Oo.OooO0o0  reason: case insensitive filesystem */
public final class C9069OooO0o0 extends C8817OooO0o {
    private final byte[] publicSeed;
    private final byte[] root;

    public C9069OooO0o0(byte[] bArr, byte[] bArr2) {
        this.publicSeed = C3607eyd3OXAZgV.OooO0o(bArr);
        this.root = C3607eyd3OXAZgV.OooO0o(bArr2);
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(0));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.publicSeed));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.root));
        return new C8862OoooOoO(sJowARcXwM);
    }
}
