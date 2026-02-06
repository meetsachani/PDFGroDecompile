package com.vungle.ads;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class VungleBannerView$finishAd$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ VungleBannerView this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleBannerView$finishAd$1(VungleBannerView vungleBannerView) {
        super(0);
        this.this$0 = vungleBannerView;
    }

    public final void invoke() {
        this.this$0.finishAdInternal(true);
    }
}
