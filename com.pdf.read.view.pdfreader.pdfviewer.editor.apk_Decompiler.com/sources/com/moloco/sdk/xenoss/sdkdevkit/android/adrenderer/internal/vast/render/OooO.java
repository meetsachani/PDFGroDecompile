package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO extends OooOO0 {
    public final String HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    public OooO(String str, int i, int i2) {
        C8255OooO0o0.OooOOO0(str, "imageUrl");
        this.HISPj7KHQ7 = str;
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO)) {
            return false;
        }
        OooO oooO = (OooO) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO.HISPj7KHQ7) && this.Wja3o2vx62 == oooO.Wja3o2vx62 && this.eyd3OXAZgV == oooO.eyd3OXAZgV;
    }

    public final int hashCode() {
        return Integer.hashCode(this.eyd3OXAZgV) + C0810OooO0o.Wja3o2vx62(this.Wja3o2vx62, this.HISPj7KHQ7.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Image(imageUrl=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", w=");
        sb.append(this.Wja3o2vx62);
        sb.append(", h=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.eyd3OXAZgV, ')');
    }
}
