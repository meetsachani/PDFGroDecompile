package androidx.room.coroutines;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00OoOOO.C2499OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.PooledConnectionImpl", f = "ConnectionPoolImpl.kt", l = {554}, m = "usePrepared")
final class PooledConnectionImpl$usePrepared$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C2499OooO00o this$0;

    public PooledConnectionImpl$usePrepared$1(C2499OooO00o oooO00o, C9872eyd3OXAZgV<? super PooledConnectionImpl$usePrepared$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Wja3o2vx62((String) null, (Function1) null, this);
    }
}
