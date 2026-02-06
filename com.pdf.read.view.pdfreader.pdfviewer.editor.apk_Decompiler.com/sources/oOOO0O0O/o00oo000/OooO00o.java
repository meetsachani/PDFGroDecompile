package oOOO0O0O.o00oo000;

public final class OooO00o {
    public final boolean BsUTWEAMAI;
    public boolean DxDJysLV5r;
    public final byte[] HISPj7KHQ7;
    public OooO00o R7N8DF4OVS;
    public int Wja3o2vx62;
    public OooO00o cWbN6pumKk;
    public int eyd3OXAZgV;

    public OooO00o() {
        this.HISPj7KHQ7 = new byte[8192];
        this.BsUTWEAMAI = true;
        this.DxDJysLV5r = false;
    }

    public final OooO00o DxDJysLV5r() {
        OooO00o oooO00o = this.R7N8DF4OVS;
        OooO00o oooO00o2 = oooO00o != this ? oooO00o : null;
        OooO00o oooO00o3 = this.cWbN6pumKk;
        oooO00o3.R7N8DF4OVS = oooO00o;
        this.R7N8DF4OVS.cWbN6pumKk = oooO00o3;
        this.R7N8DF4OVS = null;
        this.cWbN6pumKk = null;
        return oooO00o2;
    }

    public final OooO00o HISPj7KHQ7() {
        this.DxDJysLV5r = true;
        return new OooO00o(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV);
    }

    public final void Wja3o2vx62(OooO00o oooO00o) {
        oooO00o.cWbN6pumKk = this;
        oooO00o.R7N8DF4OVS = this.R7N8DF4OVS;
        this.R7N8DF4OVS.cWbN6pumKk = oooO00o;
        this.R7N8DF4OVS = oooO00o;
    }

    public final void eyd3OXAZgV(OooO00o oooO00o, int i) {
        if (oooO00o.BsUTWEAMAI) {
            int i2 = oooO00o.eyd3OXAZgV;
            int i3 = i2 + i;
            byte[] bArr = oooO00o.HISPj7KHQ7;
            if (i3 > 8192) {
                if (!oooO00o.DxDJysLV5r) {
                    int i4 = oooO00o.Wja3o2vx62;
                    if (i3 - i4 <= 8192) {
                        System.arraycopy(bArr, i4, bArr, 0, i2 - i4);
                        oooO00o.eyd3OXAZgV -= oooO00o.Wja3o2vx62;
                        oooO00o.Wja3o2vx62 = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.HISPj7KHQ7, this.Wja3o2vx62, bArr, oooO00o.eyd3OXAZgV, i);
            oooO00o.eyd3OXAZgV += i;
            this.Wja3o2vx62 += i;
            return;
        }
        throw new IllegalArgumentException();
    }

    public OooO00o(byte[] bArr, int i, int i2) {
        this.HISPj7KHQ7 = bArr;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.DxDJysLV5r = true;
        this.BsUTWEAMAI = false;
    }
}
