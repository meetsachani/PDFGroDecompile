package androidx.datastore.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", l = {}, m = "invokeSuspend")
final class SingleProcessCoordinator$updateNotifications$1 extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public SingleProcessCoordinator$updateNotifications$1(C9872eyd3OXAZgV<? super SingleProcessCoordinator$updateNotifications$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SingleProcessCoordinator$updateNotifications$1(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SingleProcessCoordinator$updateNotifications$1) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
