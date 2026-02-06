package oOOO0O0O.o0OOo0O;

import android.net.Uri;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0O.OoooOOo  reason: case insensitive filesystem */
public final class C4182OoooOOo {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final Uri HISPj7KHQ7;
    public final String R7N8DF4OVS;
    public final String Wja3o2vx62;
    public final String cWbN6pumKk;
    public final String eyd3OXAZgV;

    public C4182OoooOOo(C4183OoooOo0 ooooOo0) {
        this.HISPj7KHQ7 = ooooOo0.uri;
        this.Wja3o2vx62 = ooooOo0.mimeType;
        this.eyd3OXAZgV = ooooOo0.language;
        this.DxDJysLV5r = ooooOo0.selectionFlags;
        this.BsUTWEAMAI = ooooOo0.roleFlags;
        this.R7N8DF4OVS = ooooOo0.label;
        this.cWbN6pumKk = ooooOo0.id;
    }

    public final C4183OoooOo0 HISPj7KHQ7() {
        return new C4183OoooOo0(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4182OoooOOo)) {
            return false;
        }
        C4182OoooOOo ooooOOo = (C4182OoooOOo) obj;
        return this.HISPj7KHQ7.equals(ooooOOo.HISPj7KHQ7) && C4650Oooo0o0.HISPj7KHQ7(this.Wja3o2vx62, ooooOOo.Wja3o2vx62) && C4650Oooo0o0.HISPj7KHQ7(this.eyd3OXAZgV, ooooOOo.eyd3OXAZgV) && this.DxDJysLV5r == ooooOOo.DxDJysLV5r && this.BsUTWEAMAI == ooooOOo.BsUTWEAMAI && C4650Oooo0o0.HISPj7KHQ7(this.R7N8DF4OVS, ooooOOo.R7N8DF4OVS) && C4650Oooo0o0.HISPj7KHQ7(this.cWbN6pumKk, ooooOOo.cWbN6pumKk);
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
