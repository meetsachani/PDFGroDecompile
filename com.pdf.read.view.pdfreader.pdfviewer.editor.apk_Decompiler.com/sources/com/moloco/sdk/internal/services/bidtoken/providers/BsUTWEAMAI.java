package com.moloco.sdk.internal.services.bidtoken.providers;

import android.content.Context;
import com.moloco.sdk.internal.MolocoLogger;

public final class BsUTWEAMAI implements OooO00o {
    public final Context HISPj7KHQ7;
    public DxDJysLV5r Wja3o2vx62 = new DxDJysLV5r(HISPj7KHQ7());

    public BsUTWEAMAI(Context context) {
        this.HISPj7KHQ7 = context;
    }

    public final Long HISPj7KHQ7() {
        try {
            return Long.valueOf(this.HISPj7KHQ7.getFilesDir().getTotalSpace());
        } catch (Exception e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "ADISignalProvider", "ADI Error", e, false, 8, (Object) null);
            return null;
        }
    }

    public final void a() {
        this.Wja3o2vx62 = new DxDJysLV5r(HISPj7KHQ7());
    }

    public final boolean b() {
        Long HISPj7KHQ72 = HISPj7KHQ7();
        boolean z = !new DxDJysLV5r(HISPj7KHQ72).equals(this.Wja3o2vx62);
        MolocoLogger.debugBuildLog$default(MolocoLogger.INSTANCE, "ADISignalProvider", "[CBT] ADI needsRefresh: " + z + ", with adi: " + HISPj7KHQ72, false, 4, (Object) null);
        return z;
    }

    public final String c() {
        return "ADISignalProvider";
    }
}
