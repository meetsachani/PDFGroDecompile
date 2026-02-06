package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000o0OO.C1607DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2", f = "DataStoreImpl.kt", l = {370, 371}, m = "invokeSuspend")
final class DataStoreImpl$readDataOrHandleCorruption$2 extends SuspendLambda implements Function2<Boolean, C9872eyd3OXAZgV<? super C1607DxDJysLV5r>, Object> {
    final /* synthetic */ int $preLockVersion;
    Object L$0;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$2(R7N8DF4OVS r7n8df4ovs, int i, C9872eyd3OXAZgV<? super DataStoreImpl$readDataOrHandleCorruption$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
        this.$preLockVersion = i;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DataStoreImpl$readDataOrHandleCorruption$2 dataStoreImpl$readDataOrHandleCorruption$2 = new DataStoreImpl$readDataOrHandleCorruption$2(this.this$0, this.$preLockVersion, eyd3oxazgv);
        dataStoreImpl$readDataOrHandleCorruption$2.Z$0 = ((Boolean) obj).booleanValue();
        return dataStoreImpl$readDataOrHandleCorruption$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Boolean) obj).booleanValue(), (C9872eyd3OXAZgV<? super C1607DxDJysLV5r>) (C9872eyd3OXAZgV) obj2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x001a
            if (r1 != r2) goto L_0x0012
            java.lang.Object r0 = r5.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0047
        L_0x0012:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x001a:
            boolean r1 = r5.Z$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0032
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            boolean r1 = r5.Z$0
            androidx.datastore.core.R7N8DF4OVS r6 = r5.this$0
            r5.Z$0 = r1
            r5.label = r3
            java.lang.Object r6 = r6.OooO0oO(r5)
            if (r6 != r0) goto L_0x0032
            return r0
        L_0x0032:
            if (r1 == 0) goto L_0x004e
            androidx.datastore.core.R7N8DF4OVS r1 = r5.this$0
            oOOO0O0O.o000o0OO.OooO0o r1 = r1.OooO0Oo()
            r5.L$0 = r6
            r5.label = r2
            java.lang.Object r1 = r1.eyd3OXAZgV(r5)
            if (r1 != r0) goto L_0x0045
            return r0
        L_0x0045:
            r0 = r6
            r6 = r1
        L_0x0047:
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            goto L_0x0053
        L_0x004e:
            int r0 = r5.$preLockVersion
            r4 = r0
            r0 = r6
            r6 = r4
        L_0x0053:
            oOOO0O0O.o000o0OO.DxDJysLV5r r1 = new oOOO0O0O.o000o0OO.DxDJysLV5r
            if (r0 == 0) goto L_0x005c
            int r2 = r0.hashCode()
            goto L_0x005d
        L_0x005c:
            r2 = 0
        L_0x005d:
            r1.<init>(r0, r2, r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(boolean z, C9872eyd3OXAZgV<? super C1607DxDJysLV5r> eyd3oxazgv) {
        return ((DataStoreImpl$readDataOrHandleCorruption$2) create(Boolean.valueOf(z), eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
