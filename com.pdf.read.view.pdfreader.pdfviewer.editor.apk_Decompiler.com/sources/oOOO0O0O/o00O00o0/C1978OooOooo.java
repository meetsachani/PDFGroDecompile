package oOOO0O0O.o00O00o0;

import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00o0.OooOooo  reason: case insensitive filesystem */
public final class C1978OooOooo {
    public int DxDJysLV5r;
    public C2000OooooO0 HISPj7KHQ7;
    public int Wja3o2vx62;
    public boolean eyd3OXAZgV;
    /* access modifiers changed from: private */
    public boolean hasPendingChange;

    public C1978OooOooo(C2000OooooO0 oooooO0) {
        this.HISPj7KHQ7 = oooooO0;
    }

    public final void DxDJysLV5r(int i) {
        boolean z = true;
        if (!this.eyd3OXAZgV || this.DxDJysLV5r == 5) {
            this.hasPendingChange = true;
            this.eyd3OXAZgV = true;
            this.DxDJysLV5r = i;
            return;
        }
        if (i != 5) {
            z = false;
        }
        C8253OooO0Oo.OooO0oo(z);
    }

    public final void Wja3o2vx62(int i) {
        this.hasPendingChange |= i > 0;
        this.Wja3o2vx62 += i;
    }

    public final void eyd3OXAZgV(C2000OooooO0 oooooO0) {
        this.hasPendingChange |= this.HISPj7KHQ7 != oooooO0;
        this.HISPj7KHQ7 = oooooO0;
    }
}
