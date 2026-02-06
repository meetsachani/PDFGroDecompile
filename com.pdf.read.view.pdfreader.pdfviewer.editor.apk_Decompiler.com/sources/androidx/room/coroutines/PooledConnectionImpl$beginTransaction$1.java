package androidx.room.coroutines;

import androidx.room.Transactor$SQLiteTransactionType;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OoOOO.C2499OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {543}, m = "beginTransaction")
final class PooledConnectionImpl$beginTransaction$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C2499OooO00o this$0;

    public PooledConnectionImpl$beginTransaction$1(C2499OooO00o oooO00o, C9872eyd3OXAZgV<? super PooledConnectionImpl$beginTransaction$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.R7N8DF4OVS((Transactor$SQLiteTransactionType) null, this);
    }
}
