package com.grow.common.utilities.debug.collector;

import android.util.Log;
import com.grow.common.utilities.debug.model.InternetConnectivity;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "com.grow.common.utilities.debug.collector.InternetConnectivityTracker$updateConnectivity$1", f = "InternetConnectivityTracker.kt", l = {85}, m = "invokeSuspend")
public final class InternetConnectivityTracker$updateConnectivity$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public InternetConnectivityTracker$updateConnectivity$1(C9872eyd3OXAZgV<? super InternetConnectivityTracker$updateConnectivity$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new InternetConnectivityTracker$updateConnectivity$1(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            InternetConnectivityTracker internetConnectivityTracker = InternetConnectivityTracker.INSTANCE;
            this.label = 1;
            obj = internetConnectivityTracker.measureLatency(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Exception e) {
                String message = e.getMessage();
                Log.e("InternetConnectivityTracker", "Error measuring latency: " + message);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        long longValue = ((Number) obj).longValue();
        InternetConnectivity internetConnectivity = (InternetConnectivity) InternetConnectivityTracker.currentConnectivity.get();
        if (internetConnectivity != null) {
            InternetConnectivityTracker.currentConnectivity.set(InternetConnectivity.copy$default(internetConnectivity, false, (String) null, (String) null, longValue, 0, 0, 55, (Object) null));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((InternetConnectivityTracker$updateConnectivity$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
