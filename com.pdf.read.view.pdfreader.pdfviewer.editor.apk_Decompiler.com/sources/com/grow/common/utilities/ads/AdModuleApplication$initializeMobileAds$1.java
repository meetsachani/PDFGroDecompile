package com.grow.common.utilities.ads;

import android.content.Context;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import java.util.Map;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.ads.AdModuleApplication$initializeMobileAds$1", f = "AdModuleApplication.kt", l = {}, m = "invokeSuspend")
public final class AdModuleApplication$initializeMobileAds$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $callBack;
    final /* synthetic */ Context $context;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdModuleApplication$initializeMobileAds$1(Context context, Function1<? super Boolean, Unit> function1, C9872eyd3OXAZgV<? super AdModuleApplication$initializeMobileAds$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = context;
        this.$callBack = function1;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(Function1 function1, InitializationStatus initializationStatus) {
        if (function1 != null) {
            Map<String, AdapterStatus> adapterStatusMap = initializationStatus.getAdapterStatusMap();
            C8255OooO0o0.OooOO0o(adapterStatusMap, "getAdapterStatusMap(...)");
            function1.invoke(Boolean.valueOf(!adapterStatusMap.isEmpty()));
        }
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AdModuleApplication$initializeMobileAds$1(this.$context, this.$callBack, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            MobileAds.initialize(this.$context, new HISPj7KHQ7(this.$callBack));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AdModuleApplication$initializeMobileAds$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
