package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.o000o0OO.C1620OooOOoo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$writeData$2", f = "DataStoreImpl.kt", l = {352, 353}, m = "invokeSuspend")
final class DataStoreImpl$writeData$2 extends SuspendLambda implements Function2<C1620OooOOoo, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Object $newData;
    final /* synthetic */ Ref$IntRef $newVersion;
    final /* synthetic */ boolean $updateCache;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$writeData$2(Ref$IntRef ref$IntRef, R7N8DF4OVS r7n8df4ovs, Object obj, boolean z, C9872eyd3OXAZgV<? super DataStoreImpl$writeData$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$newVersion = ref$IntRef;
        this.this$0 = r7n8df4ovs;
        this.$newData = obj;
        this.$updateCache = z;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DataStoreImpl$writeData$2 dataStoreImpl$writeData$2 = new DataStoreImpl$writeData$2(this.$newVersion, this.this$0, this.$newData, this.$updateCache, eyd3oxazgv);
        dataStoreImpl$writeData$2.L$0 = obj;
        return dataStoreImpl$writeData$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0024
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x005d
        L_0x0010:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0018:
            java.lang.Object r1 = r6.L$1
            kotlin.jvm.internal.Ref$IntRef r1 = (kotlin.jvm.internal.Ref$IntRef) r1
            java.lang.Object r3 = r6.L$0
            oOOO0O0O.o000o0OO.OooOOoo r3 = (oOOO0O0O.o000o0OO.C1620OooOOoo) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0043
        L_0x0024:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            oOOO0O0O.o000o0OO.OooOOoo r7 = (oOOO0O0O.o000o0OO.C1620OooOOoo) r7
            kotlin.jvm.internal.Ref$IntRef r1 = r6.$newVersion
            androidx.datastore.core.R7N8DF4OVS r4 = r6.this$0
            oOOO0O0O.o000o0OO.OooO0o r4 = r4.OooO0Oo()
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r3
            java.lang.Object r3 = r4.Wja3o2vx62(r6)
            if (r3 != r0) goto L_0x0040
            return r0
        L_0x0040:
            r5 = r3
            r3 = r7
            r7 = r5
        L_0x0043:
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            r1.element = r7
            java.lang.Object r7 = r6.$newData
            r1 = 0
            r6.L$0 = r1
            r6.L$1 = r1
            r6.label = r2
            androidx.datastore.core.okio.DxDJysLV5r r3 = (androidx.datastore.core.okio.DxDJysLV5r) r3
            java.lang.Object r7 = r3.R7N8DF4OVS(r7, r6)
            if (r7 != r0) goto L_0x005d
            return r0
        L_0x005d:
            boolean r7 = r6.$updateCache
            if (r7 == 0) goto L_0x007d
            androidx.datastore.core.R7N8DF4OVS r7 = r6.this$0
            oOOO0O0O.o000o0OO.SJowARcXwM r7 = r7.inMemoryCache
            oOOO0O0O.o000o0OO.DxDJysLV5r r0 = new oOOO0O0O.o000o0OO.DxDJysLV5r
            java.lang.Object r1 = r6.$newData
            if (r1 == 0) goto L_0x0072
            int r2 = r1.hashCode()
            goto L_0x0073
        L_0x0072:
            r2 = 0
        L_0x0073:
            kotlin.jvm.internal.Ref$IntRef r3 = r6.$newVersion
            int r3 = r3.element
            r0.<init>(r1, r2, r3)
            r7.eyd3OXAZgV(r0)
        L_0x007d:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$writeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C1620OooOOoo oooOOoo, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DataStoreImpl$writeData$2) create(oooOOoo, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
