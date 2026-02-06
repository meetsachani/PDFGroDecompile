package oOOO0O0O.oO0oooOO;

import com.ironsource.a4;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.OooOoo0  reason: case insensitive filesystem */
public final class C8796OooOoo0 {
    public final boolean BsUTWEAMAI;
    public boolean DxDJysLV5r;
    public final byte[] HISPj7KHQ7;
    public C8796OooOoo0 R7N8DF4OVS;
    public int Wja3o2vx62;
    public C8796OooOoo0 cWbN6pumKk;
    public int eyd3OXAZgV;

    public C8796OooOoo0() {
        this.HISPj7KHQ7 = new byte[8192];
        this.BsUTWEAMAI = true;
        this.DxDJysLV5r = false;
    }

    public final void DxDJysLV5r(C8796OooOoo0 oooOoo0, int i) {
        C8255OooO0o0.OooOOO0(oooOoo0, "sink");
        if (oooOoo0.BsUTWEAMAI) {
            int i2 = oooOoo0.eyd3OXAZgV;
            int i3 = i2 + i;
            byte[] bArr = oooOoo0.HISPj7KHQ7;
            if (i3 > 8192) {
                if (!oooOoo0.DxDJysLV5r) {
                    int i4 = oooOoo0.Wja3o2vx62;
                    if (i3 - i4 <= 8192) {
                        C8179OooO0oO.OooooOO(bArr, 0, i4, bArr, i2);
                        oooOoo0.eyd3OXAZgV -= oooOoo0.Wja3o2vx62;
                        oooOoo0.Wja3o2vx62 = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            int i5 = oooOoo0.eyd3OXAZgV;
            int i6 = this.Wja3o2vx62;
            C8179OooO0oO.OooooOO(this.HISPj7KHQ7, i5, i6, bArr, i6 + i);
            oooOoo0.eyd3OXAZgV += i;
            this.Wja3o2vx62 += i;
            return;
        }
        throw new IllegalStateException("only owner can write".toString());
    }

    public final C8796OooOoo0 HISPj7KHQ7() {
        C8796OooOoo0 oooOoo0 = this.R7N8DF4OVS;
        if (oooOoo0 == this) {
            oooOoo0 = null;
        }
        C8796OooOoo0 oooOoo02 = this.cWbN6pumKk;
        C8255OooO0o0.OooOO0(oooOoo02);
        oooOoo02.R7N8DF4OVS = this.R7N8DF4OVS;
        C8796OooOoo0 oooOoo03 = this.R7N8DF4OVS;
        C8255OooO0o0.OooOO0(oooOoo03);
        oooOoo03.cWbN6pumKk = this.cWbN6pumKk;
        this.R7N8DF4OVS = null;
        this.cWbN6pumKk = null;
        return oooOoo0;
    }

    public final void Wja3o2vx62(C8796OooOoo0 oooOoo0) {
        C8255OooO0o0.OooOOO0(oooOoo0, a4.i);
        oooOoo0.cWbN6pumKk = this;
        oooOoo0.R7N8DF4OVS = this.R7N8DF4OVS;
        C8796OooOoo0 oooOoo02 = this.R7N8DF4OVS;
        C8255OooO0o0.OooOO0(oooOoo02);
        oooOoo02.cWbN6pumKk = oooOoo0;
        this.R7N8DF4OVS = oooOoo0;
    }

    public final C8796OooOoo0 eyd3OXAZgV() {
        this.DxDJysLV5r = true;
        return new C8796OooOoo0(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, true, false);
    }

    public C8796OooOoo0(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        C8255OooO0o0.OooOOO0(bArr, "data");
        this.HISPj7KHQ7 = bArr;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = z;
        this.BsUTWEAMAI = z2;
    }
}
