package com.moloco.sdk.internal;

import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.OooO0oo  reason: case insensitive filesystem */
public final class C6860OooO0oo {
    public final MolocoAdError HISPj7KHQ7;
    public final HISPj7KHQ7 Wja3o2vx62;

    public C6860OooO0oo(MolocoAdError molocoAdError, HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "subErrorType");
        this.HISPj7KHQ7 = molocoAdError;
        this.Wja3o2vx62 = hISPj7KHQ7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6860OooO0oo)) {
            return false;
        }
        C6860OooO0oo oooO0oo = (C6860OooO0oo) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, oooO0oo.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, oooO0oo.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        return "MolocoInternalAdError(molocoAdError=" + this.HISPj7KHQ7 + ", subErrorType=" + this.Wja3o2vx62 + ')';
    }
}
