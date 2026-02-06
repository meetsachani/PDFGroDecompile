package com.vungle.ads.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOO0O.BsUTWEAMAI;
import oOOO0O0O.oO0OOOo0.C7818OooO0oo;

public final class BannerAdImpl$adPlayCallback$1$onAdLeftApplication$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BannerAdImpl$adPlayCallback$1$onAdLeftApplication$1(BsUTWEAMAI bsUTWEAMAI) {
        super(0);
        this.this$0 = bsUTWEAMAI;
    }

    public final void invoke() {
        C7818OooO0oo adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdLeftApplication(this.this$0);
        }
    }
}
