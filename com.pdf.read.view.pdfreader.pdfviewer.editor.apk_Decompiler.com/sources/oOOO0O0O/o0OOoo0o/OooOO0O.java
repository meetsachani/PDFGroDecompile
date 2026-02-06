package oOOO0O0O.o0OOoo0O;

import android.text.TextUtils;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class OooOO0O {
    public final String HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public OooOO0O(String str, boolean z, boolean z2) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = z;
        this.eyd3OXAZgV = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != OooOO0O.class) {
            return false;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        return TextUtils.equals(this.HISPj7KHQ7, oooOO0O.HISPj7KHQ7) && this.Wja3o2vx62 == oooOO0O.Wja3o2vx62 && this.eyd3OXAZgV == oooOO0O.eyd3OXAZgV;
    }

    public final int hashCode() {
        int i = 1237;
        int HISPj7KHQ72 = (OooOOO0.HISPj7KHQ7(31, 31, this.HISPj7KHQ7) + (this.Wja3o2vx62 ? 1231 : 1237)) * 31;
        if (this.eyd3OXAZgV) {
            i = 1231;
        }
        return HISPj7KHQ72 + i;
    }
}
