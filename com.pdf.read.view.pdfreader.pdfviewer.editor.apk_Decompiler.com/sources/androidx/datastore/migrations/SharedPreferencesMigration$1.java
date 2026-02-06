package androidx.datastore.migrations;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.migrations.SharedPreferencesMigration$1", f = "SharedPreferencesMigration.android.kt", l = {}, m = "invokeSuspend")
final class SharedPreferencesMigration$1 extends SuspendLambda implements Function2<Object, C9872eyd3OXAZgV<? super Boolean>, Object> {
    int label;

    public SharedPreferencesMigration$1(C9872eyd3OXAZgV<? super SharedPreferencesMigration$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SharedPreferencesMigration$1(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Boolean.TRUE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(Object obj, C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((SharedPreferencesMigration$1) create(obj, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
