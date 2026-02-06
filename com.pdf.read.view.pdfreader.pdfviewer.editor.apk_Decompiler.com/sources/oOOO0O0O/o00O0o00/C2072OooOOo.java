package oOOO0O0O.o00O0O00;

import android.text.TextUtils;
import oOOO0O0O.o000ooo0.OooOOO0;

/* renamed from: oOOO0O0O.o00O0O00.OooOOo  reason: case insensitive filesystem */
public final class C2072OooOOo {
    public final String HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public C2072OooOOo(String str, boolean z, boolean z2) {
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = z;
        this.eyd3OXAZgV = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != C2072OooOOo.class) {
            return false;
        }
        C2072OooOOo oooOOo = (C2072OooOOo) obj;
        return TextUtils.equals(this.HISPj7KHQ7, oooOOo.HISPj7KHQ7) && this.Wja3o2vx62 == oooOOo.Wja3o2vx62 && this.eyd3OXAZgV == oooOOo.eyd3OXAZgV;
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
