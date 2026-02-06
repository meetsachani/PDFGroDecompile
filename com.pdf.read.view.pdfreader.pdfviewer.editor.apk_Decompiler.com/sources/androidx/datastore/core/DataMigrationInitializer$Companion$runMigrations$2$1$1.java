package androidx.datastore.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000o0OO.C1606BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataMigrationInitializer$Companion$runMigrations$2$1$1", f = "DataMigrationInitializer.kt", l = {45}, m = "invokeSuspend")
public final class DataMigrationInitializer$Companion$runMigrations$2$1$1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C1606BsUTWEAMAI $migration;
    int label;

    public DataMigrationInitializer$Companion$runMigrations$2$1$1(C1606BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super DataMigrationInitializer$Companion$runMigrations$2$1$1> eyd3oxazgv) {
        super(1, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DataMigrationInitializer$Companion$runMigrations$2$1$1((C1606BsUTWEAMAI) null, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.label = 1;
            throw null;
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DataMigrationInitializer$Companion$runMigrations$2$1$1) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
