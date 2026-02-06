package oOOO0O0O.o0OOo0O;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOo0O.OooOoOO  reason: case insensitive filesystem */
public final class C4162OooOoOO {
    public boolean BsUTWEAMAI;
    public int DxDJysLV5r;
    public o00Oo0 HISPj7KHQ7;
    public int R7N8DF4OVS;
    public int Wja3o2vx62;
    public boolean eyd3OXAZgV;
    /* access modifiers changed from: private */
    public boolean hasPendingChange;

    public C4162OooOoOO(o00Oo0 o00oo0) {
        this.HISPj7KHQ7 = o00oo0;
    }

    public final void BsUTWEAMAI(int i) {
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
        C3607eyd3OXAZgV.OooO00o(z);
    }

    public final void DxDJysLV5r(o00Oo0 o00oo0) {
        this.hasPendingChange |= this.HISPj7KHQ7 != o00oo0;
        this.HISPj7KHQ7 = o00oo0;
    }

    public final void Wja3o2vx62(int i) {
        this.hasPendingChange |= i > 0;
        this.Wja3o2vx62 += i;
    }

    public final void eyd3OXAZgV(int i) {
        this.hasPendingChange = true;
        this.BsUTWEAMAI = true;
        this.R7N8DF4OVS = i;
    }
}
