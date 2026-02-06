package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0OO extends OooO0o {
    public final eyd3OXAZgV HISPj7KHQ7;
    public final boolean Wja3o2vx62;

    public OooO0OO(HISPj7KHQ7 hISPj7KHQ7, boolean z) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
        this.Wja3o2vx62 = z;
    }

    public final boolean HISPj7KHQ7() {
        return this.Wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0OO)) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0OO.HISPj7KHQ7) && this.Wja3o2vx62 == oooO0OO.Wja3o2vx62;
    }

    public final int hashCode() {
        int hashCode = this.HISPj7KHQ7.hashCode() * 31;
        boolean z = this.Wja3o2vx62;
        if (z) {
            z = true;
        }
        return hashCode + (z ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DEC(viewModel=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", isLastAdPart=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.Wja3o2vx62, ')');
    }
}
