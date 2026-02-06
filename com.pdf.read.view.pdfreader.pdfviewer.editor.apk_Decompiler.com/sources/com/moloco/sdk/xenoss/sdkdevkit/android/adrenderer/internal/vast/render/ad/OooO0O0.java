package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO0O0 extends OooO0o {
    public final OooO00o HISPj7KHQ7;
    public final boolean Wja3o2vx62;

    public OooO0O0(R7N8DF4OVS r7n8df4ovs, boolean z) {
        this.HISPj7KHQ7 = r7n8df4ovs;
        this.Wja3o2vx62 = z;
    }

    public final boolean HISPj7KHQ7() {
        return this.Wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0O0.HISPj7KHQ7) && this.Wja3o2vx62 == oooO0O0.Wja3o2vx62;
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
        StringBuilder sb = new StringBuilder("Companion(viewModel=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", isLastAdPart=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.Wja3o2vx62, ')');
    }
}
