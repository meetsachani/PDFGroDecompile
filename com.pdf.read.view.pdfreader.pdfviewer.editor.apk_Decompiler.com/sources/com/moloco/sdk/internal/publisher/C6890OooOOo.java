package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.OooO;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6912OooO0Oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.moloco.sdk.internal.publisher.OooOOo  reason: case insensitive filesystem */
public final class C6890OooOOo implements C6912OooO0Oo {
    public final /* synthetic */ C6892OooOOoo HISPj7KHQ7;
    public final /* synthetic */ C6894OooOo0O Wja3o2vx62;

    public C6890OooOOo(C6892OooOOoo oooOOoo, C6894OooOo0O oooOo0O) {
        this.HISPj7KHQ7 = oooOOoo;
        this.Wja3o2vx62 = oooOo0O;
    }

    public final void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "internalShowError");
        C6892OooOOoo oooOOoo = this.HISPj7KHQ7;
        oooOOoo.HISPj7KHQ7(OooO.HISPj7KHQ7(oooOOoo.o0000OOo, MolocoAdError.ErrorType.AD_SHOW_ERROR, hISPj7KHQ7));
    }

    public final void a() {
        C6894OooOo0O oooOo0O = this.Wja3o2vx62;
        if (oooOo0O != null) {
            oooOo0O.onAdClicked(MolocoAdKt.createAdInfo$default(this.HISPj7KHQ7.o0000OOo, (Float) null, 2, (Object) null));
        }
    }
}
