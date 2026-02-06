package com.moloco.sdk.xenoss.sdkdevkit.android.core.services;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class R7N8DF4OVS {
    public final float HISPj7KHQ7;
    public final float Wja3o2vx62;

    public R7N8DF4OVS(float f, float f2) {
        this.HISPj7KHQ7 = f;
        this.Wja3o2vx62 = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return Float.compare(this.HISPj7KHQ7, r7n8df4ovs.HISPj7KHQ7) == 0 && Float.compare(this.Wja3o2vx62, r7n8df4ovs.Wja3o2vx62) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.Wja3o2vx62) + (Float.hashCode(this.HISPj7KHQ7) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Position(topLeftXDp=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", topLeftYDp=");
        return C2371HISPj7KHQ7.OooO0OO(sb, this.Wja3o2vx62, ')');
    }
}
