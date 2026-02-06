package androidx.datastore.core;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.o000o0OO.OooOO0;
import oOOO0O0O.o000o0OO.OooOOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, 300}, m = "invokeSuspend")
final class DataStoreImpl$readDataAndUpdateCache$3 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Pair<? extends OooOOO0, ? extends Boolean>>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$3(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super DataStoreImpl$readDataAndUpdateCache$3> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DataStoreImpl$readDataAndUpdateCache$3(this.this$0, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        OooOOO0 oooOOO0;
        Throwable th;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            R7N8DF4OVS r7n8df4ovs = this.this$0;
            this.label = 1;
            obj = R7N8DF4OVS.OooO0O0(r7n8df4ovs, true, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th2) {
                OooO0o OooO0Oo = this.this$0.OooO0Oo();
                this.L$0 = th2;
                this.label = 2;
                Object eyd3OXAZgV = OooO0Oo.eyd3OXAZgV(this);
                if (eyd3OXAZgV == coroutineSingletons) {
                    return coroutineSingletons;
                }
                th = th2;
                obj = eyd3OXAZgV;
            }
        } else if (i == 2) {
            th = (Throwable) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            oooOOO0 = new OooOO0(th, ((Number) obj).intValue());
            return new Pair(oooOOO0, Boolean.TRUE);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        oooOOO0 = (OooOOO0) obj;
        return new Pair(oooOOO0, Boolean.TRUE);
    }

    public final Object invoke(C9872eyd3OXAZgV<? super Pair<? extends OooOOO0, Boolean>> eyd3oxazgv) {
        return ((DataStoreImpl$readDataAndUpdateCache$3) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
