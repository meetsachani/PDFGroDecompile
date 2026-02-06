package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import oOOO0O0O.OoooOoo.C0810OooO0o;

/* renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o0  reason: case insensitive filesystem */
public final class C6954OooO0o0 extends C6955OooO0oO {
    public final long HISPj7KHQ7;
    public final long Wja3o2vx62;

    public C6954OooO0o0(long j, long j2) {
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6954OooO0o0)) {
            return false;
        }
        C6954OooO0o0 oooO0o0 = (C6954OooO0o0) obj;
        return this.HISPj7KHQ7 == oooO0o0.HISPj7KHQ7 && this.Wja3o2vx62 == oooO0o0.Wja3o2vx62;
    }

    public final int hashCode() {
        return Long.hashCode(this.Wja3o2vx62) + (Long.hashCode(this.HISPj7KHQ7) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Position(currentPositionMillis=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", totalDurationMillis=");
        return C0810OooO0o.OooO(sb, this.Wja3o2vx62, ')');
    }
}
