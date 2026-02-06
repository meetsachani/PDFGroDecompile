package oOOO0O0O.o0OOo0o0;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.Oooo000;

public final class OooO00o {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final Oooo000 Wja3o2vx62;
    public final Oooo000 eyd3OXAZgV;

    public OooO00o(String str, Oooo000 oooo000, Oooo000 oooo0002, int i, int i2) {
        C3607eyd3OXAZgV.OooO00o(i == 0 || i2 == 0);
        if (!TextUtils.isEmpty(str)) {
            this.HISPj7KHQ7 = str;
            oooo000.getClass();
            this.Wja3o2vx62 = oooo000;
            oooo0002.getClass();
            this.eyd3OXAZgV = oooo0002;
            this.DxDJysLV5r = i;
            this.BsUTWEAMAI = i2;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooO00o.class != obj.getClass()) {
            return false;
        }
        OooO00o oooO00o = (OooO00o) obj;
        return this.DxDJysLV5r == oooO00o.DxDJysLV5r && this.BsUTWEAMAI == oooO00o.BsUTWEAMAI && this.HISPj7KHQ7.equals(oooO00o.HISPj7KHQ7) && this.Wja3o2vx62.equals(oooO00o.Wja3o2vx62) && this.eyd3OXAZgV.equals(oooO00o.eyd3OXAZgV);
    }

    public final int hashCode() {
        int HISPj7KHQ72 = OooOOO0.HISPj7KHQ7((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.DxDJysLV5r) * 31) + this.BsUTWEAMAI) * 31, 31, this.HISPj7KHQ7);
        return this.eyd3OXAZgV.hashCode() + ((this.Wja3o2vx62.hashCode() + HISPj7KHQ72) * 31);
    }
}
