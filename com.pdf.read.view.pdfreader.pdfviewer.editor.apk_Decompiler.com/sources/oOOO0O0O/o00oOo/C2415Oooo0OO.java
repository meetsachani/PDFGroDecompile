package oOOO0O0O.o00OoO;

import android.view.View;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00OoO.Oooo0OO  reason: case insensitive filesystem */
public final class C2415Oooo0OO {
    public boolean BsUTWEAMAI;
    public boolean DxDJysLV5r;
    public C2424OoooOO0 HISPj7KHQ7;
    public int Wja3o2vx62;
    public int eyd3OXAZgV;

    public C2415Oooo0OO() {
        DxDJysLV5r();
    }

    public final void DxDJysLV5r() {
        this.Wja3o2vx62 = -1;
        this.eyd3OXAZgV = Integer.MIN_VALUE;
        this.DxDJysLV5r = false;
        this.BsUTWEAMAI = false;
    }

    public final void HISPj7KHQ7() {
        this.eyd3OXAZgV = this.DxDJysLV5r ? this.HISPj7KHQ7.cWbN6pumKk() : this.HISPj7KHQ7.OooO0O0();
    }

    public final void Wja3o2vx62(int i, View view) {
        if (this.DxDJysLV5r) {
            this.eyd3OXAZgV = this.HISPj7KHQ7.OooO0Oo() + this.HISPj7KHQ7.Wja3o2vx62(view);
        } else {
            this.eyd3OXAZgV = this.HISPj7KHQ7.BsUTWEAMAI(view);
        }
        this.Wja3o2vx62 = i;
    }

    public final void eyd3OXAZgV(int i, View view) {
        int OooO0Oo = this.HISPj7KHQ7.OooO0Oo();
        if (OooO0Oo >= 0) {
            Wja3o2vx62(i, view);
            return;
        }
        this.Wja3o2vx62 = i;
        if (this.DxDJysLV5r) {
            int cWbN6pumKk = (this.HISPj7KHQ7.cWbN6pumKk() - OooO0Oo) - this.HISPj7KHQ7.Wja3o2vx62(view);
            this.eyd3OXAZgV = this.HISPj7KHQ7.cWbN6pumKk() - cWbN6pumKk;
            if (cWbN6pumKk > 0) {
                int eyd3OXAZgV2 = this.eyd3OXAZgV - this.HISPj7KHQ7.eyd3OXAZgV(view);
                int OooO0O0 = this.HISPj7KHQ7.OooO0O0();
                int min = eyd3OXAZgV2 - (Math.min(this.HISPj7KHQ7.BsUTWEAMAI(view) - OooO0O0, 0) + OooO0O0);
                if (min < 0) {
                    this.eyd3OXAZgV = Math.min(cWbN6pumKk, -min) + this.eyd3OXAZgV;
                    return;
                }
                return;
            }
            return;
        }
        int BsUTWEAMAI2 = this.HISPj7KHQ7.BsUTWEAMAI(view);
        int OooO0O02 = BsUTWEAMAI2 - this.HISPj7KHQ7.OooO0O0();
        this.eyd3OXAZgV = BsUTWEAMAI2;
        if (OooO0O02 > 0) {
            int cWbN6pumKk2 = (this.HISPj7KHQ7.cWbN6pumKk() - Math.min(0, (this.HISPj7KHQ7.cWbN6pumKk() - OooO0Oo) - this.HISPj7KHQ7.Wja3o2vx62(view))) - (this.HISPj7KHQ7.eyd3OXAZgV(view) + BsUTWEAMAI2);
            if (cWbN6pumKk2 < 0) {
                this.eyd3OXAZgV -= Math.min(OooO0O02, -cWbN6pumKk2);
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.Wja3o2vx62);
        sb.append(", mCoordinate=");
        sb.append(this.eyd3OXAZgV);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.DxDJysLV5r);
        sb.append(", mValid=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.BsUTWEAMAI, '}');
    }
}
