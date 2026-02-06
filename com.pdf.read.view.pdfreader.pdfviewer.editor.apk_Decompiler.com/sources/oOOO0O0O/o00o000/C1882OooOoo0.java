package oOOO0O0O.o00O000;

import android.net.Uri;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OooOoo0  reason: case insensitive filesystem */
public abstract class C1882OooOoo0 {
    private static final String FIELD_ID = Integer.toString(6, 36);
    private static final String FIELD_LABEL = Integer.toString(5, 36);
    private static final String FIELD_LANGUAGE = Integer.toString(2, 36);
    private static final String FIELD_MIME_TYPE = Integer.toString(1, 36);
    private static final String FIELD_ROLE_FLAGS = Integer.toString(4, 36);
    private static final String FIELD_SELECTION_FLAGS = Integer.toString(3, 36);
    private static final String FIELD_URI = Integer.toString(0, 36);
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final Uri HISPj7KHQ7;
    public final String R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final String cWbN6pumKk;
    public final String eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1882OooOoo0(C1880OooOoOO oooOoOO) {
        this.HISPj7KHQ7 = oooOoOO.uri;
        this.Wja3o2vx62 = oooOoOO.mimeType;
        this.eyd3OXAZgV = oooOoOO.language;
        this.DxDJysLV5r = oooOoOO.selectionFlags;
        this.BsUTWEAMAI = oooOoOO.roleFlags;
        this.R7N8DF4OVS = oooOoOO.label;
        this.cWbN6pumKk = oooOoOO.id;
    }

    public final C1880OooOoOO HISPj7KHQ7() {
        return new C1880OooOoOO(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1882OooOoo0)) {
            return false;
        }
        C1882OooOoo0 oooOoo0 = (C1882OooOoo0) obj;
        return this.HISPj7KHQ7.equals(oooOoo0.HISPj7KHQ7) && C1919OooOo0o.HISPj7KHQ7(this.Wja3o2vx62, oooOoo0.Wja3o2vx62) && C1919OooOo0o.HISPj7KHQ7(this.eyd3OXAZgV, oooOoo0.eyd3OXAZgV) && this.DxDJysLV5r == oooOoo0.DxDJysLV5r && this.BsUTWEAMAI == oooOoo0.BsUTWEAMAI && C1919OooOo0o.HISPj7KHQ7(this.R7N8DF4OVS, oooOoo0.R7N8DF4OVS) && C1919OooOo0o.HISPj7KHQ7(this.cWbN6pumKk, oooOoo0.cWbN6pumKk);
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        int i = 0;
        String str = this.Wja3o2vx62;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eyd3OXAZgV;
        int hashCode3 = (((((hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.DxDJysLV5r) * 31) + this.BsUTWEAMAI) * 31;
        String str3 = this.R7N8DF4OVS;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.cWbN6pumKk;
        if (str4 != null) {
            i = str4.hashCode();
        }
        return hashCode4 + i;
    }
}
