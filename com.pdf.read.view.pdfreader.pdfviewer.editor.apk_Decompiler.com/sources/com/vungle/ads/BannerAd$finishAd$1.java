package com.vungle.ads;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

public final class BannerAd$finishAd$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BannerAd this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BannerAd$finishAd$1(BannerAd bannerAd) {
        super(0);
        this.this$0 = bannerAd;
    }

    public final void invoke() {
        BannerView access$getBannerView$p = this.this$0.bannerView;
        if (access$getBannerView$p != null) {
            access$getBannerView$p.finishAdInternal(true);
        }
    }
}
