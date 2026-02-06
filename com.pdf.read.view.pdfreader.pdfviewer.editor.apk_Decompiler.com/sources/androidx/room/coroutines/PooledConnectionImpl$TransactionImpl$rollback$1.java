package androidx.room.coroutines;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OoOOO.C2499OooO00o;
import oOOO0O0O.o00OoOOO.C2501OyIbF7L6XB;
import oOOO0O0O.o00OoOOO.C2503SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.PooledConnectionImpl$TransactionImpl", f = "ConnectionPoolImpl.kt", l = {554}, m = "rollback")
final class PooledConnectionImpl$TransactionImpl$rollback$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C2503SJowARcXwM this$0;

    public PooledConnectionImpl$TransactionImpl$rollback$1(C2503SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super PooledConnectionImpl$TransactionImpl$rollback$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    /* JADX INFO: finally extract failed */
    public final Object invokeSuspend(Object obj) {
        PooledConnectionImpl$TransactionImpl$rollback$1 pooledConnectionImpl$TransactionImpl$rollback$1;
        Throwable th = null;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C2503SJowARcXwM sJowARcXwM = this.this$0;
        sJowARcXwM.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            pooledConnectionImpl$TransactionImpl$rollback$1 = this;
        } else {
            pooledConnectionImpl$TransactionImpl$rollback$1 = new PooledConnectionImpl$TransactionImpl$rollback$1(sJowARcXwM, this);
        }
        Object obj2 = pooledConnectionImpl$TransactionImpl$rollback$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = pooledConnectionImpl$TransactionImpl$rollback$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            sJowARcXwM.getClass();
            th.getClass();
            throw th;
        } else if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        } else {
            C8593HISPj7KHQ7 hISPj7KHQ7 = (C8593HISPj7KHQ7) pooledConnectionImpl$TransactionImpl$rollback$1.L$2;
            C2499OooO00o oooO00o = (C2499OooO00o) pooledConnectionImpl$TransactionImpl$rollback$1.L$1;
            Object obj3 = pooledConnectionImpl$TransactionImpl$rollback$1.L$0;
            Wja3o2vx62.Wja3o2vx62(obj2);
            try {
                ((C2501OyIbF7L6XB) oooO00o.getClass().last()).HISPj7KHQ7();
                Unit unit = Unit.INSTANCE;
                hISPj7KHQ7.OyIbF7L6XB(th);
                throw new ConnectionPool$RollbackException(obj3);
            } catch (Throwable th2) {
                hISPj7KHQ7.OyIbF7L6XB(th);
                throw th2;
            }
        }
    }
}
