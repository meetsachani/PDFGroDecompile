package androidx.datastore.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1612OooO0Oo;
import oOOO0O0O.o000o0OO.OooOO0;
import oOOO0O0O.o000o0OO.OooOOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$readState$2", f = "DataStoreImpl.kt", l = {218, 226}, m = "invokeSuspend")
final class DataStoreImpl$readState$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super OooOOO0>, Object> {
    final /* synthetic */ boolean $requireLock;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readState$2(R7N8DF4OVS r7n8df4ovs, boolean z, C9872eyd3OXAZgV<? super DataStoreImpl$readState$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
        this.$requireLock = z;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DataStoreImpl$readState$2(this.this$0, this.$requireLock, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            if (this.this$0.inMemoryCache.HISPj7KHQ7() instanceof C1612OooO0Oo) {
                return this.this$0.inMemoryCache.HISPj7KHQ7();
            }
            R7N8DF4OVS r7n8df4ovs = this.this$0;
            this.label = 1;
            if (r7n8df4ovs.OooO0o(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                return new OooOO0(th, -1);
            }
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return (OooOOO0) obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        R7N8DF4OVS r7n8df4ovs2 = this.this$0;
        boolean z = this.$requireLock;
        this.label = 2;
        obj = R7N8DF4OVS.OooO00o(r7n8df4ovs2, z, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        return (OooOOO0) obj;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super OooOOO0> eyd3oxazgv) {
        return ((DataStoreImpl$readState$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
