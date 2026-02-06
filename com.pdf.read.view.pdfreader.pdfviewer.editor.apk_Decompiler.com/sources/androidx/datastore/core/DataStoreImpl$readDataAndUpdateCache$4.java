package androidx.datastore.core;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.OooO0o;
import oOOO0O0O.o000o0OO.OooOO0;
import oOOO0O0O.o000o0OO.OooOOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$4", f = "DataStoreImpl.kt", l = {306, 309}, m = "invokeSuspend")
final class DataStoreImpl$readDataAndUpdateCache$4 extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super Pair<? extends OooOOO0, ? extends Boolean>>, Object> {
    final /* synthetic */ int $cachedVersion;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataAndUpdateCache$4(R7N8DF4OVS r7n8df4ovs, int i, C9872eyd3OXAZgV<? super DataStoreImpl$readDataAndUpdateCache$4> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
        this.$cachedVersion = i;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DataStoreImpl$readDataAndUpdateCache$4 dataStoreImpl$readDataAndUpdateCache$4 = new DataStoreImpl$readDataAndUpdateCache$4(this.this$0, this.$cachedVersion, eyd3oxazgv);
        dataStoreImpl$readDataAndUpdateCache$4.Z$0 = ((Boolean) obj).booleanValue();
        return dataStoreImpl$readDataAndUpdateCache$4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV<? super Pair<? extends OooOOO0, Boolean>>) (C9872eyd3OXAZgV) obj2);
    }

    public final Object invokeSuspend(Object obj) {
        OooOOO0 oooOOO0;
        boolean z;
        int i;
        Throwable th;
        boolean z2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            z = this.Z$0;
            R7N8DF4OVS r7n8df4ovs = this.this$0;
            this.Z$0 = z;
            this.label = 1;
            obj = R7N8DF4OVS.OooO0O0(r7n8df4ovs, z, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i2 == 1) {
            z = this.Z$0;
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th2) {
                if (z) {
                    OooO0o OooO0Oo = this.this$0.OooO0Oo();
                    this.L$0 = th2;
                    this.Z$0 = z;
                    this.label = 2;
                    Object eyd3OXAZgV = OooO0Oo.eyd3OXAZgV(this);
                    if (eyd3OXAZgV == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    z2 = z;
                    th = th2;
                    obj = eyd3OXAZgV;
                } else {
                    boolean z3 = z;
                    th = th2;
                    i = this.$cachedVersion;
                    z2 = z3;
                }
            }
        } else if (i2 == 2) {
            z2 = this.Z$0;
            th = (Throwable) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
            i = ((Number) obj).intValue();
            OooOO0 oooOO0 = new OooOO0(th, i);
            z = z2;
            oooOOO0 = oooOO0;
            return new Pair(oooOOO0, Boolean.valueOf(z));
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        oooOOO0 = (OooOOO0) obj;
        return new Pair(oooOOO0, Boolean.valueOf(z));
    }

    public final Object invoke(boolean z, C9872eyd3OXAZgV<? super Pair<? extends OooOOO0, Boolean>> eyd3oxazgv) {
        return ((DataStoreImpl$readDataAndUpdateCache$4) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
