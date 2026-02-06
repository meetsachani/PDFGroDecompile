package com.vungle.ads;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7818OooO0oo;
import oOOO0O0O.oO0OOOo0.OooO;

public final class BaseFullscreenAd$play$2$onAdLeftApplication$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ OooO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseFullscreenAd$play$2$onAdLeftApplication$1(OooO oooO) {
        super(0);
        this.this$0 = oooO;
    }

    public final void invoke() {
        C7818OooO0oo adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdLeftApplication(this.this$0);
        }
    }
}
