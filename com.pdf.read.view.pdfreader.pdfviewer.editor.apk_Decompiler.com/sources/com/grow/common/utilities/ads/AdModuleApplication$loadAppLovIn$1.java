package com.grow.common.utilities.ads;

import com.applovin.sdk.AppLovinPrivacySettings;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.ads.AdModuleApplication$loadAppLovIn$1", f = "AdModuleApplication.kt", l = {}, m = "invokeSuspend")
public final class AdModuleApplication$loadAppLovIn$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;
    final /* synthetic */ AdModuleApplication this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdModuleApplication$loadAppLovIn$1(AdModuleApplication adModuleApplication, C9872eyd3OXAZgV<? super AdModuleApplication$loadAppLovIn$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = adModuleApplication;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AdModuleApplication$loadAppLovIn$1(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            AppLovinPrivacySettings.setHasUserConsent(true, this.this$0.getApplicationContext());
            AppLovinPrivacySettings.setDoNotSell(true, this.this$0.getApplicationContext());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AdModuleApplication$loadAppLovIn$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
