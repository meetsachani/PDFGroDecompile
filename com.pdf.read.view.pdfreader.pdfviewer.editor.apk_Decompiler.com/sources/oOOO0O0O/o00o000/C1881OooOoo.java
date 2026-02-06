package oOOO0O0O.o00O000;

import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OooOoo  reason: case insensitive filesystem */
public final class C1881OooOoo {
    private static final String FIELD_CLIPPING_PROPERTIES = Integer.toString(3, 36);
    private static final String FIELD_LIVE_CONFIGURATION = Integer.toString(1, 36);
    private static final String FIELD_LOCAL_CONFIGURATION = Integer.toString(5, 36);
    private static final String FIELD_MEDIA_ID = Integer.toString(0, 36);
    private static final String FIELD_MEDIA_METADATA = Integer.toString(2, 36);
    private static final String FIELD_REQUEST_METADATA = Integer.toString(4, 36);
    public static final /* synthetic */ int cWbN6pumKk = 0;
    public final C1872OooOOo BsUTWEAMAI;
    public final C1884OooOooo DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final C1879OooOoO0 R7N8DF4OVS;
    public final C1877OooOo0o Wja3o2vx62;
    public final C1876OooOo0O eyd3OXAZgV;

    static {
        new OooOOOO().HISPj7KHQ7();
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1881OooOoo(String str, C1872OooOOo oooOOo, C1877OooOo0o oooOo0o, C1876OooOo0O oooOo0O, C1884OooOooo oooOooo, C1879OooOoO0 oooOoO0) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = oooOo0o;
        this.eyd3OXAZgV = oooOo0O;
        this.DxDJysLV5r = oooOooo;
        this.BsUTWEAMAI = oooOOo;
        this.R7N8DF4OVS = oooOoO0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1881OooOoo)) {
            return false;
        }
        C1881OooOoo oooOoo = (C1881OooOoo) obj;
        return C1919OooOo0o.HISPj7KHQ7(this.HISPj7KHQ7, oooOoo.HISPj7KHQ7) && this.BsUTWEAMAI.equals(oooOoo.BsUTWEAMAI) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, oooOoo.Wja3o2vx62) && C1919OooOo0o.HISPj7KHQ7(this.eyd3OXAZgV, oooOoo.eyd3OXAZgV) && C1919OooOo0o.HISPj7KHQ7(this.DxDJysLV5r, oooOoo.DxDJysLV5r) && C1919OooOo0o.HISPj7KHQ7(this.R7N8DF4OVS, oooOoo.R7N8DF4OVS);
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        C1877OooOo0o oooOo0o = this.Wja3o2vx62;
        int hashCode2 = oooOo0o != null ? oooOo0o.hashCode() : 0;
        int hashCode3 = this.eyd3OXAZgV.hashCode();
        int hashCode4 = this.BsUTWEAMAI.hashCode();
        return this.R7N8DF4OVS.hashCode() + ((this.DxDJysLV5r.hashCode() + ((hashCode4 + ((hashCode3 + ((hashCode + hashCode2) * 31)) * 31)) * 31)) * 31);
    }
}
