package androidx.datastore.core;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
final class DataStoreImpl$readDataOrHandleCorruption$3 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<Object> $newData;
    final /* synthetic */ Ref$IntRef $version;
    Object L$0;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$3(Ref$ObjectRef<Object> ref$ObjectRef, R7N8DF4OVS r7n8df4ovs, Ref$IntRef ref$IntRef, C9872eyd3OXAZgV<? super DataStoreImpl$readDataOrHandleCorruption$3> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$newData = ref$ObjectRef;
        this.this$0 = r7n8df4ovs;
        this.$version = ref$IntRef;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DataStoreImpl$readDataOrHandleCorruption$3(this.$newData, this.this$0, this.$version, eyd3oxazgv);
    }

    public final Object invokeSuspend(T t) {
        Ref$IntRef ref$IntRef;
        Ref$IntRef ref$IntRef2;
        Ref$ObjectRef<Object> ref$ObjectRef;
        T t2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(t);
            ref$ObjectRef = this.$newData;
            R7N8DF4OVS r7n8df4ovs = this.this$0;
            this.L$0 = ref$ObjectRef;
            this.label = 1;
            t = r7n8df4ovs.OooO0oO(this);
            if (t == t2) {
                return t2;
            }
        } else if (i == 1) {
            ref$ObjectRef = (Ref$ObjectRef) this.L$0;
            Wja3o2vx62.Wja3o2vx62(t);
        } else if (i == 2) {
            ref$IntRef2 = (Ref$IntRef) this.L$0;
            try {
                Wja3o2vx62.Wja3o2vx62(t);
                ref$IntRef2.element = ((Number) t).intValue();
            } catch (CorruptionException unused) {
                Ref$IntRef ref$IntRef3 = this.$version;
                R7N8DF4OVS r7n8df4ovs2 = this.this$0;
                T t3 = this.$newData.element;
                this.L$0 = ref$IntRef3;
                this.label = 3;
                T OooO0oo = r7n8df4ovs2.OooO0oo(t3, true, this);
                if (OooO0oo == t2) {
                    return t2;
                }
                ref$IntRef = ref$IntRef3;
                t = OooO0oo;
            }
            return Unit.INSTANCE;
        } else if (i == 3) {
            ref$IntRef = (Ref$IntRef) this.L$0;
            Wja3o2vx62.Wja3o2vx62(t);
            ref$IntRef.element = ((Number) t).intValue();
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ref$ObjectRef.element = t;
        ref$IntRef2 = this.$version;
        OooO0o OooO0Oo = this.this$0.OooO0Oo();
        this.L$0 = ref$IntRef2;
        this.label = 2;
        t = OooO0Oo.eyd3OXAZgV(this);
        if (t == t2) {
            return t2;
        }
        ref$IntRef2.element = ((Number) t).intValue();
        return Unit.INSTANCE;
    }

    public final Object invoke(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DataStoreImpl$readDataOrHandleCorruption$3) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
