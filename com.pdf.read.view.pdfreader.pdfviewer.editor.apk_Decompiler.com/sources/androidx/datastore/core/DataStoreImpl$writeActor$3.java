package androidx.datastore.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1614OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$writeActor$3", f = "DataStoreImpl.kt", l = {207}, m = "invokeSuspend")
final class DataStoreImpl$writeActor$3 extends SuspendLambda implements Function2<C1614OooO0oO, C9872eyd3OXAZgV<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeActor$3(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super DataStoreImpl$writeActor$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DataStoreImpl$writeActor$3 dataStoreImpl$writeActor$3 = new DataStoreImpl$writeActor$3(this.this$0, eyd3oxazgv);
        dataStoreImpl$writeActor$3.L$0 = obj;
        return dataStoreImpl$writeActor$3;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            R7N8DF4OVS r7n8df4ovs = this.this$0;
            this.label = 1;
            if (R7N8DF4OVS.SJowARcXwM(r7n8df4ovs, (C1614OooO0oO) this.L$0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C1614OooO0oO oooO0oO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DataStoreImpl$writeActor$3) create(oooO0oO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
