package com.vungle.ads.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.OooOOOO;

public final class VungleInitializer$onInitSuccess$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ VungleInitializer this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleInitializer$onInitSuccess$1(VungleInitializer vungleInitializer) {
        super(0);
        this.this$0 = vungleInitializer;
    }

    public final void invoke() {
        for (OooOOOO onSuccess : this.this$0.initializationCallbackArray) {
            onSuccess.onSuccess();
        }
        this.this$0.initializationCallbackArray.clear();
    }
}
