package androidx.room.support;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOo.C2520OooO0OO;
import oOOO0O0O.o00OoOo.C2521OooO0Oo;
import oOOO0O0O.o00Ooo0o.C2625OyIbF7L6XB;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.support.QueryInterceptorDatabase$query$3", f = "QueryInterceptorDatabase.android.kt", l = {}, m = "invokeSuspend")
final class QueryInterceptorDatabase$query$3 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C2625OyIbF7L6XB $query;
    final /* synthetic */ C2521OooO0Oo $queryInterceptorProgram;
    int label;
    final /* synthetic */ C2520OooO0OO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public QueryInterceptorDatabase$query$3(C2520OooO0OO oooO0OO, C2625OyIbF7L6XB oyIbF7L6XB, C2521OooO0Oo oooO0Oo, C9872eyd3OXAZgV<? super QueryInterceptorDatabase$query$3> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$query = oyIbF7L6XB;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new QueryInterceptorDatabase$query$3(this.this$0, this.$query, this.$queryInterceptorProgram, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Wja3o2vx62.Wja3o2vx62(obj);
        this.this$0.getClass();
        this.$query.OyIbF7L6XB();
        this.$queryInterceptorProgram.getClass();
        throw null;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((QueryInterceptorDatabase$query$3) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
