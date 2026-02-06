package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO0Oo  reason: case insensitive filesystem */
public final class C6958OooO0Oo extends OooO0o {
    public final OyIbF7L6XB HISPj7KHQ7;
    public final boolean Wja3o2vx62;

    public C6958OooO0Oo(BsUTWEAMAI bsUTWEAMAI, boolean z) {
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.Wja3o2vx62 = z;
    }

    public final boolean HISPj7KHQ7() {
        return this.Wja3o2vx62;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6958OooO0Oo)) {
            return false;
        }
        C6958OooO0Oo oooO0Oo = (C6958OooO0Oo) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0Oo.HISPj7KHQ7) && this.Wja3o2vx62 == oooO0Oo.Wja3o2vx62;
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
        StringBuilder sb = new StringBuilder("Linear(viewModel=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", isLastAdPart=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.Wja3o2vx62, ')');
    }
}
