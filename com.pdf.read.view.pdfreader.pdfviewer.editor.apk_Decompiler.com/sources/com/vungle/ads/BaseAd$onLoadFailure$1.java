package com.vungle.ads;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7818OooO0oo;

public final class BaseAd$onLoadFailure$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ VungleError $vungleError;
    final /* synthetic */ BaseAd this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseAd$onLoadFailure$1(BaseAd baseAd, VungleError vungleError) {
        super(0);
        this.this$0 = baseAd;
        this.$vungleError = vungleError;
    }

    public final void invoke() {
        C7818OooO0oo adListener = this.this$0.getAdListener();
        if (adListener != null) {
            adListener.onAdFailedToLoad(this.this$0, this.$vungleError);
        }
    }
}
