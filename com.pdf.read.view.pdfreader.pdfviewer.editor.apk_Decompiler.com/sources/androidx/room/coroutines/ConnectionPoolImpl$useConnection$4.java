package androidx.room.coroutines;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.o00OoOOO.C2499OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", f = "ConnectionPoolImpl.kt", l = {147}, m = "invokeSuspend")
final class ConnectionPoolImpl$useConnection$4 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function2<C2489Oooo0OO, C9872eyd3OXAZgV<Object>, Object> $block;
    final /* synthetic */ Ref$ObjectRef<C2499OooO00o> $connection;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConnectionPoolImpl$useConnection$4(Function2<? super C2489Oooo0OO, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, Ref$ObjectRef<C2499OooO00o> ref$ObjectRef, C9872eyd3OXAZgV<? super ConnectionPoolImpl$useConnection$4> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$block = function2;
        this.$connection = ref$ObjectRef;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ConnectionPoolImpl$useConnection$4(this.$block, this.$connection, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Function2<C2489Oooo0OO, C9872eyd3OXAZgV<Object>, Object> function2 = this.$block;
            T t = this.$connection.element;
            this.label = 1;
            obj = function2.invoke(t, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((ConnectionPoolImpl$useConnection$4) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
