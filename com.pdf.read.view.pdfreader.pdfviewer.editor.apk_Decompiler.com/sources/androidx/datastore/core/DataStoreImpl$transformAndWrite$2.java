package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$transformAndWrite$2", f = "DataStoreImpl.kt", l = {330, 331, 337}, m = "invokeSuspend")
final class DataStoreImpl$transformAndWrite$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ C9869SJowARcXwM $callerContext;
    final /* synthetic */ Function2<Object, C9872eyd3OXAZgV<Object>, Object> $transform;
    Object L$0;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$transformAndWrite$2(R7N8DF4OVS r7n8df4ovs, C9869SJowARcXwM sJowARcXwM, Function2<Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super DataStoreImpl$transformAndWrite$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
        this.$callerContext = sJowARcXwM;
        this.$transform = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DataStoreImpl$transformAndWrite$2(this.this$0, this.$callerContext, this.$transform, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0029
            if (r1 == r4) goto L_0x0025
            if (r1 == r3) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            java.lang.Object r0 = r8.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x006a
        L_0x0015:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x001d:
            java.lang.Object r1 = r8.L$0
            oOOO0O0O.o000o0OO.DxDJysLV5r r1 = (oOOO0O0O.o000o0OO.C1607DxDJysLV5r) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x004f
        L_0x0025:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0037
        L_0x0029:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            androidx.datastore.core.R7N8DF4OVS r9 = r8.this$0
            r8.label = r4
            java.lang.Object r9 = androidx.datastore.core.R7N8DF4OVS.OooO0O0(r9, r4, r8)
            if (r9 != r0) goto L_0x0037
            return r0
        L_0x0037:
            r1 = r9
            oOOO0O0O.o000o0OO.DxDJysLV5r r1 = (oOOO0O0O.o000o0OO.C1607DxDJysLV5r) r1
            oOOO0O0O.oOo00OoO.SJowARcXwM r9 = r8.$callerContext
            androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1 r5 = new androidx.datastore.core.DataStoreImpl$transformAndWrite$2$newData$1
            kotlin.jvm.functions.Function2<java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r6 = r8.$transform
            r7 = 0
            r5.<init>(r6, r1, r7)
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r9, r5, r8)
            if (r9 != r0) goto L_0x004f
            return r0
        L_0x004f:
            r1.Wja3o2vx62()
            java.lang.Object r1 = r1.eyd3OXAZgV()
            boolean r1 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r9)
            if (r1 != 0) goto L_0x006b
            androidx.datastore.core.R7N8DF4OVS r1 = r8.this$0
            r8.L$0 = r9
            r8.label = r2
            java.lang.Object r1 = r1.OooO0oo(r9, r4, r8)
            if (r1 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r0 = r9
        L_0x006a:
            r9 = r0
        L_0x006b:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$transformAndWrite$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((DataStoreImpl$transformAndWrite$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
