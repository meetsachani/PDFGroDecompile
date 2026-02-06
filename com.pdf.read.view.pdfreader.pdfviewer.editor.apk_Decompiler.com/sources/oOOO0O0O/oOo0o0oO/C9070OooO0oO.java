package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0o0Oo.OooO0oO  reason: case insensitive filesystem */
public final class C9070OooO0oO extends C8817OooO0o {
    private final byte[] publicSeed;
    private final byte[] root;

    public C9070OooO0oO(C8827OooOOOo oooOOOo) {
        if (C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(0)).OooOOO(0)) {
            this.publicSeed = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(1)).o0000OO0);
            this.root = C3607eyd3OXAZgV.OooO0o(C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(2)).o0000OO0);
            return;
        }
        throw new IllegalArgumentException("unknown version of sequence");
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo(0));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.publicSeed));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.root));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final byte[] OooO00o() {
        return C3607eyd3OXAZgV.OooO0o(this.publicSeed);
    }

    public final byte[] OooO0O0() {
        return C3607eyd3OXAZgV.OooO0o(this.root);
    }

    public C9070OooO0oO(byte[] bArr, byte[] bArr2) {
        this.publicSeed = C3607eyd3OXAZgV.OooO0o(bArr);
        this.root = C3607eyd3OXAZgV.OooO0o(bArr2);
    }
}
