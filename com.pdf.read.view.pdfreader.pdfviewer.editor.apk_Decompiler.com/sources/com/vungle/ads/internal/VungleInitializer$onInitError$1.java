package com.vungle.ads.internal;

import com.vungle.ads.VungleError;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OOOo0.OooOOOO;

public final class VungleInitializer$onInitError$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ VungleError $exception;
    final /* synthetic */ VungleInitializer this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleInitializer$onInitError$1(VungleInitializer vungleInitializer, VungleError vungleError) {
        super(0);
        this.this$0 = vungleInitializer;
        this.$exception = vungleError;
    }

    public final void invoke() {
        OooO.Companion.e("VungleInitializer", "onError");
        CopyOnWriteArrayList<OooOOOO> access$getInitializationCallbackArray$p = this.this$0.initializationCallbackArray;
        VungleError vungleError = this.$exception;
        for (OooOOOO onError : access$getInitializationCallbackArray$p) {
            onError.onError(vungleError);
        }
        this.this$0.initializationCallbackArray.clear();
    }
}
