package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import com.moloco.sdk.internal.OooO;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6913OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0O implements C6913OooO0o0 {
    public final /* synthetic */ C6888OooOO0o HISPj7KHQ7;

    public OooOO0O(C6888OooOO0o oooOO0o) {
        this.HISPj7KHQ7 = oooOO0o;
    }

    public final void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "internalShowError");
        C6888OooOO0o oooOO0o = this.HISPj7KHQ7;
        oooOO0o.HISPj7KHQ7(OooO.HISPj7KHQ7(oooOO0o.o0000OOo, MolocoAdError.ErrorType.AD_SHOW_ERROR, hISPj7KHQ7));
    }

    public final void a(boolean z) {
    }

    public final void a() {
        C6888OooOO0o oooOO0o = this.HISPj7KHQ7;
        Wja3o2vx62 wja3o2vx62 = oooOO0o.o000O000;
        if (wja3o2vx62 != null) {
            wja3o2vx62.onAdClicked(MolocoAdKt.createAdInfo$default(oooOO0o.o0000OOo, (Float) null, 2, (Object) null));
        }
    }
}
