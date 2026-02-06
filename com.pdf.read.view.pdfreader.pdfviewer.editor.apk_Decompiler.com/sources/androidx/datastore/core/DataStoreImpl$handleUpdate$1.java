package androidx.datastore.core;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o000o0OO.C1614OooO0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl", f = "DataStoreImpl.kt", l = {237, 243, 246}, m = "handleUpdate")
final class DataStoreImpl$handleUpdate$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$handleUpdate$1(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super DataStoreImpl$handleUpdate$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return R7N8DF4OVS.SJowARcXwM(this.this$0, (C1614OooO0oO) null, this);
    }
}
