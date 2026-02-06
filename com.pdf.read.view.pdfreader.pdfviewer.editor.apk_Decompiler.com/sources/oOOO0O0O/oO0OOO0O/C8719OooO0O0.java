package oOOO0O0O.oO0ooO0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0ooO0O.OooO0O0  reason: case insensitive filesystem */
public final class C8719OooO0O0 extends C8718OooO00o {
    private final boolean forceQuoting;

    public C8719OooO0O0(C8728OooOO0o oooOO0o, boolean z) {
        super(oooOO0o);
        this.forceQuoting = z;
    }

    public final void OooO0O0(String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        if (this.forceQuoting) {
            super.OooO0O0(str);
        } else {
            OyIbF7L6XB(str);
        }
    }
}
