package androidx.room.coroutines;

import androidx.room.Transactor$SQLiteTransactionType;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOOO.C2499OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {376, 380, 393, 393, 393}, m = "transaction")
final class PooledConnectionImpl$transaction$1<R> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C2499OooO00o this$0;

    public PooledConnectionImpl$transaction$1(C2499OooO00o oooO00o, C9872eyd3OXAZgV<? super PooledConnectionImpl$transaction$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.OyIbF7L6XB((Transactor$SQLiteTransactionType) null, (Function2) null, this);
    }
}
