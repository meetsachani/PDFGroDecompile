package oOOO0O0O.oO0oooOo;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oooOo.OooO0oO  reason: case insensitive filesystem */
public final class C8819OooO0oO extends C8825OooOOO0 {
    private final C8814OooO0O0 baseGraphicString;

    static {
        new C8876Wja3o2vx62(C8819OooO0oO.class, 12);
    }

    public C8819OooO0oO(C8814OooO0O0 oooO0O0) {
        if (oooO0O0 != null) {
            this.baseGraphicString = oooO0O0;
            return;
        }
        throw new NullPointerException("'baseGraphicString' cannot be null");
    }

    public final C8825OooOOO0 OooO() {
        C8814OooO0O0 oooO0O0 = this.baseGraphicString;
        oooO0O0.getClass();
        return oooO0O0 == this.baseGraphicString ? this : new C8819OooO0oO(oooO0O0);
    }

    public final boolean OooO00o(C8825OooOOO0 oooOOO0) {
        if (!(oooOOO0 instanceof C8819OooO0oO)) {
            return false;
        }
        return this.baseGraphicString.OooO00o(((C8819OooO0oO) oooOOO0).baseGraphicString);
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        oooOO0o.OooO0Oo(7, z);
        oooOO0o.OooO00o(this.baseGraphicString.o0000OO0, 25, false);
    }

    public final boolean OooO0OO() {
        return false;
    }

    public final int OooO0o0(boolean z) {
        return this.baseGraphicString.OooO0o0(z);
    }

    public final C8825OooOOO0 OooOO0() {
        C8814OooO0O0 oooO0O0 = this.baseGraphicString;
        oooO0O0.getClass();
        return oooO0O0 == this.baseGraphicString ? this : new C8819OooO0oO(oooO0O0);
    }

    public final C8814OooO0O0 OooOO0O() {
        return this.baseGraphicString;
    }

    public final int hashCode() {
        return ~C3607eyd3OXAZgV.OooOoO(this.baseGraphicString.o0000OO0);
    }
}
