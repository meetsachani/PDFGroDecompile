package androidx.room.support;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOo.C2520OooO0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.support.QueryInterceptorDatabase$execSQL$1", f = "QueryInterceptorDatabase.android.kt", l = {}, m = "invokeSuspend")
final class QueryInterceptorDatabase$execSQL$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ String $sql;
    int label;
    final /* synthetic */ C2520OooO0OO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public QueryInterceptorDatabase$execSQL$1(C2520OooO0OO oooO0OO, String str, C9872eyd3OXAZgV<? super QueryInterceptorDatabase$execSQL$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$sql = str;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new QueryInterceptorDatabase$execSQL$1(this.this$0, this.$sql, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Wja3o2vx62.Wja3o2vx62(obj);
        this.this$0.getClass();
        EmptyList emptyList = EmptyList.INSTANCE;
        throw null;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((QueryInterceptorDatabase$execSQL$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
