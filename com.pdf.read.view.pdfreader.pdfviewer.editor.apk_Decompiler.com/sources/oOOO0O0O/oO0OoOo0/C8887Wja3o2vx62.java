package oOOO0O0O.oO0oooo0;

import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8878eyd3OXAZgV;
import oOOO0O0O.oOO00OOO.C8903OooO0o0;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oooo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8887Wja3o2vx62 extends C8817OooO0o {
    private final HISPj7KHQ7 hashAlg;
    private final C8878eyd3OXAZgV hashVal;
    private final C8903OooO0o0 location;

    public C8887Wja3o2vx62(C8903OooO0o0 oooO0o0, HISPj7KHQ7 hISPj7KHQ7, byte[] bArr) {
        this.location = oooO0o0;
        this.hashAlg = hISPj7KHQ7;
        this.hashVal = new C8878eyd3OXAZgV(bArr, 0);
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(this.location);
        sJowARcXwM.HISPj7KHQ7(this.hashAlg);
        sJowARcXwM.HISPj7KHQ7(this.hashVal);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO00o() {
        return this.hashAlg;
    }

    public final C8878eyd3OXAZgV OooO0O0() {
        return this.hashVal;
    }

    public final C8903OooO0o0 OooO0OO() {
        return this.location;
    }
}
