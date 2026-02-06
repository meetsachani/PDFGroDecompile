package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class R7N8DF4OVS {
    public final long HISPj7KHQ7;
    public final long Wja3o2vx62;

    public R7N8DF4OVS(long j, long j2) {
        this.HISPj7KHQ7 = j;
        this.Wja3o2vx62 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        return this.HISPj7KHQ7 == r7n8df4ovs.HISPj7KHQ7 && this.Wja3o2vx62 == r7n8df4ovs.Wja3o2vx62;
    }

    public final int hashCode() {
        return Long.hashCode(this.Wja3o2vx62) + (Long.hashCode(this.HISPj7KHQ7) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Progress(bytesDownloaded=");
        sb.append(this.HISPj7KHQ7);
        sb.append(", totalBytes=");
        return C0810OooO0o.OooO(sb, this.Wja3o2vx62, ')');
    }
}
