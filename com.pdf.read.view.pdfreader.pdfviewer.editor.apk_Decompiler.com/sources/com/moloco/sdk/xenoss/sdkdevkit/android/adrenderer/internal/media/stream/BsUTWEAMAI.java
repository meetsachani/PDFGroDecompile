package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

import androidx.core.app.NotificationCompat;
import java.io.File;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class BsUTWEAMAI extends cWbN6pumKk {
    public final File HISPj7KHQ7;
    public final R7N8DF4OVS Wja3o2vx62;

    public BsUTWEAMAI(File file, R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(file, "file");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, NotificationCompat.CATEGORY_PROGRESS);
        this.HISPj7KHQ7 = file;
        this.Wja3o2vx62 = r7n8df4ovs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BsUTWEAMAI)) {
            return false;
        }
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) obj;
        return C8255OooO0o0.OooO0o(this.HISPj7KHQ7, bsUTWEAMAI.HISPj7KHQ7) && C8255OooO0o0.OooO0o(this.Wja3o2vx62, bsUTWEAMAI.Wja3o2vx62);
    }

    public final int hashCode() {
        return this.Wja3o2vx62.hashCode() + (this.HISPj7KHQ7.hashCode() * 31);
    }

    public final String toString() {
        return "InProgress(file=" + this.HISPj7KHQ7 + ", progress=" + this.Wja3o2vx62 + ')';
    }
}
