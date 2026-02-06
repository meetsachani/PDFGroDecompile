package androidx.room.coroutines;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o00OoOOO.C2496BsUTWEAMAI;
import oOOO0O0O.o00OoOOO.C2505cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.ConnectionPoolImpl$acquireWithTimeout$2", f = "ConnectionPoolImpl.kt", l = {171}, m = "invokeSuspend")
public final class ConnectionPoolImpl$acquireWithTimeout$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<C2496BsUTWEAMAI> $connection;
    final /* synthetic */ C2505cWbN6pumKk $this_acquireWithTimeout;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConnectionPoolImpl$acquireWithTimeout$2(Ref$ObjectRef<C2496BsUTWEAMAI> ref$ObjectRef, C2505cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super ConnectionPoolImpl$acquireWithTimeout$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$connection = ref$ObjectRef;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new ConnectionPoolImpl$acquireWithTimeout$2(this.$connection, this.$this_acquireWithTimeout, eyd3oxazgv);
    }

    public final Object invokeSuspend(T t) {
        Ref$ObjectRef<C2496BsUTWEAMAI> ref$ObjectRef;
        T t2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(t);
            Ref$ObjectRef<C2496BsUTWEAMAI> ref$ObjectRef2 = this.$connection;
            C2505cWbN6pumKk cwbn6pumkk = this.$this_acquireWithTimeout;
            this.L$0 = ref$ObjectRef2;
            this.label = 1;
            T HISPj7KHQ7 = cwbn6pumkk.HISPj7KHQ7(this);
            if (HISPj7KHQ7 == t2) {
                return t2;
            }
            ref$ObjectRef = ref$ObjectRef2;
            t = HISPj7KHQ7;
        } else if (i == 1) {
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            Wja3o2vx62.Wja3o2vx62(t);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef.element = t;
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ConnectionPoolImpl$acquireWithTimeout$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
