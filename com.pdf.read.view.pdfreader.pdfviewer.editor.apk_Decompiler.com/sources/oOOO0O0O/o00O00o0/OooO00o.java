package oOOO0O0O.o00O00o0;

import android.text.TextUtils;
import androidx.media3.common.Wja3o2vx62;
import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooO00o {
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final Wja3o2vx62 Wja3o2vx62;
    public final Wja3o2vx62 eyd3OXAZgV;

    public OooO00o(String str, Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622, int i, int i2) {
        C8253OooO0Oo.OooO0oo(i == 0 || i2 == 0);
        if (!TextUtils.isEmpty(str)) {
            this.HISPj7KHQ7 = str;
            wja3o2vx62.getClass();
            this.Wja3o2vx62 = wja3o2vx62;
            wja3o2vx622.getClass();
            this.eyd3OXAZgV = wja3o2vx622;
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
