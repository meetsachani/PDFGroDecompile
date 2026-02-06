package oOOO0O0O.oOO00OOo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oOO0OOo.OooO;
import oOOO0O0O.oOO0OOo.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO00OOo.OooO0O0  reason: case insensitive filesystem */
public final class C8919OooO0O0 extends C8817OooO0o {
    private SJowARcXwM c;
    private final C8821OooOO0 encoding;
    private OooO p;

    public C8919OooO0O0(SJowARcXwM sJowARcXwM, C8821OooOO0 oooOO0) {
        this(sJowARcXwM, oooOO0.o0000OO0);
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        return this.encoding;
    }

    public final synchronized OooO OooO00o() {
        try {
            if (this.p == null) {
                this.p = this.c.BsUTWEAMAI(this.encoding.o0000OO0).OooO0o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.p;
    }

    public C8919OooO0O0(SJowARcXwM sJowARcXwM, byte[] bArr) {
        this.c = sJowARcXwM;
        this.encoding = new C8821OooOO0(C3607eyd3OXAZgV.OooO0o(bArr));
    }

    public C8919OooO0O0(OooO oooO, boolean z) {
        this.p = oooO.OooO0o();
        this.encoding = new C8821OooOO0(oooO.SJowARcXwM(z));
    }
}
