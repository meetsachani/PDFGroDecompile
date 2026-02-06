package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOO0o  reason: case insensitive filesystem */
public final class C6705OooOO0o extends C6711OooOOo0 {
    private static final long serialVersionUID = 5940378778276468452L;
    public final float BsUTWEAMAI;
    public final float DxDJysLV5r;
    public final float R7N8DF4OVS;
    public final float cWbN6pumKk;

    public C6705OooOO0o(float f, float f2, float f3, float f4) {
        super(2, (1.0f - f) - f4, (1.0f - f2) - f4, (1.0f - f3) - f4);
        this.DxDJysLV5r = C6711OooOOo0.cWbN6pumKk(f);
        this.BsUTWEAMAI = C6711OooOOo0.cWbN6pumKk(f2);
        this.R7N8DF4OVS = C6711OooOOo0.cWbN6pumKk(f3);
        this.cWbN6pumKk = C6711OooOOo0.cWbN6pumKk(f4);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6705OooOO0o)) {
            return false;
        }
        C6705OooOO0o oooOO0o = (C6705OooOO0o) obj;
        return this.DxDJysLV5r == oooOO0o.DxDJysLV5r && this.BsUTWEAMAI == oooOO0o.BsUTWEAMAI && this.R7N8DF4OVS == oooOO0o.R7N8DF4OVS && this.cWbN6pumKk == oooOO0o.cWbN6pumKk;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(this.DxDJysLV5r) ^ Float.floatToIntBits(this.BsUTWEAMAI)) ^ Float.floatToIntBits(this.R7N8DF4OVS)) ^ Float.floatToIntBits(this.cWbN6pumKk);
    }
}
