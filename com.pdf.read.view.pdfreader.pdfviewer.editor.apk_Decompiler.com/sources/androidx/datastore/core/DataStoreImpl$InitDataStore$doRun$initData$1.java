package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000o0OO.C1607DxDJysLV5r;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1", f = "DataStoreImpl.kt", l = {437, 458, 546, 468}, m = "invokeSuspend")
final class DataStoreImpl$InitDataStore$doRun$initData$1 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super C1607DxDJysLV5r>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;
    final /* synthetic */ DxDJysLV5r this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$InitDataStore$doRun$initData$1(R7N8DF4OVS r7n8df4ovs, DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super DataStoreImpl$InitDataStore$doRun$initData$1> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
        this.this$1 = dxDJysLV5r;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DataStoreImpl$InitDataStore$doRun$initData$1(this.this$0, this.this$1, eyd3oxazgv);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f5  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x010c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x010d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x0061
            if (r1 == r5) goto L_0x004d
            if (r1 == r4) goto L_0x0035
            if (r1 == r3) goto L_0x0024
            if (r1 != r2) goto L_0x001c
            int r0 = r11.I$0
            java.lang.Object r1 = r11.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x010f
        L_0x001c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0024:
            java.lang.Object r1 = r11.L$2
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r1 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r1
            java.lang.Object r3 = r11.L$1
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref$ObjectRef) r3
            java.lang.Object r4 = r11.L$0
            kotlin.jvm.internal.Ref$BooleanRef r4 = (kotlin.jvm.internal.Ref$BooleanRef) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x00e5
        L_0x0035:
            java.lang.Object r1 = r11.L$4
            java.util.Iterator r1 = (java.util.Iterator) r1
            java.lang.Object r7 = r11.L$3
            androidx.datastore.core.eyd3OXAZgV r7 = (androidx.datastore.core.eyd3OXAZgV) r7
            java.lang.Object r8 = r11.L$2
            kotlin.jvm.internal.Ref$ObjectRef r8 = (kotlin.jvm.internal.Ref$ObjectRef) r8
            java.lang.Object r9 = r11.L$1
            kotlin.jvm.internal.Ref$BooleanRef r9 = (kotlin.jvm.internal.Ref$BooleanRef) r9
            java.lang.Object r10 = r11.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r10 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x00a7
        L_0x004d:
            java.lang.Object r1 = r11.L$3
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref$ObjectRef) r1
            java.lang.Object r7 = r11.L$2
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref$ObjectRef) r7
            java.lang.Object r8 = r11.L$1
            kotlin.jvm.internal.Ref$BooleanRef r8 = (kotlin.jvm.internal.Ref$BooleanRef) r8
            java.lang.Object r9 = r11.L$0
            oOOO0O0O.oO0oo0OO.HISPj7KHQ7 r9 = (oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0086
        L_0x0061:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            kotlinx.coroutines.sync.Wja3o2vx62 r9 = oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV.HISPj7KHQ7()
            kotlin.jvm.internal.Ref$BooleanRef r8 = new kotlin.jvm.internal.Ref$BooleanRef
            r8.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            androidx.datastore.core.R7N8DF4OVS r12 = r11.this$0
            r11.L$0 = r9
            r11.L$1 = r8
            r11.L$2 = r1
            r11.L$3 = r1
            r11.label = r5
            java.lang.Object r12 = androidx.datastore.core.R7N8DF4OVS.OooO0O0(r12, r5, r11)
            if (r12 != r0) goto L_0x0085
            return r0
        L_0x0085:
            r7 = r1
        L_0x0086:
            oOOO0O0O.o000o0OO.DxDJysLV5r r12 = (oOOO0O0O.o000o0OO.C1607DxDJysLV5r) r12
            java.lang.Object r12 = r12.eyd3OXAZgV()
            r1.element = r12
            androidx.datastore.core.eyd3OXAZgV r12 = new androidx.datastore.core.eyd3OXAZgV
            androidx.datastore.core.R7N8DF4OVS r1 = r11.this$0
            r12.<init>(r9, r8, r7, r1)
            androidx.datastore.core.DxDJysLV5r r1 = r11.this$1
            java.util.List r1 = r1.initTasks
            if (r1 == 0) goto L_0x00ca
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r12
        L_0x00a7:
            boolean r12 = r1.hasNext()
            if (r12 == 0) goto L_0x00c6
            java.lang.Object r12 = r1.next()
            kotlin.jvm.functions.Function2 r12 = (kotlin.jvm.functions.Function2) r12
            r11.L$0 = r10
            r11.L$1 = r9
            r11.L$2 = r8
            r11.L$3 = r7
            r11.L$4 = r1
            r11.label = r4
            java.lang.Object r12 = r12.invoke(r7, r11)
            if (r12 != r0) goto L_0x00a7
            return r0
        L_0x00c6:
            r7 = r8
            r4 = r9
            r1 = r10
            goto L_0x00cc
        L_0x00ca:
            r4 = r8
            r1 = r9
        L_0x00cc:
            androidx.datastore.core.DxDJysLV5r r12 = r11.this$1
            r12.initTasks = null
            r11.L$0 = r4
            r11.L$1 = r7
            r11.L$2 = r1
            r11.L$3 = r6
            r11.L$4 = r6
            r11.label = r3
            java.lang.Object r12 = r1.Wja3o2vx62(r6, r11)
            if (r12 != r0) goto L_0x00e4
            return r0
        L_0x00e4:
            r3 = r7
        L_0x00e5:
            r4.element = r5     // Catch:{ all -> 0x011b }
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x011b }
            r1.OyIbF7L6XB(r6)
            T r1 = r3.element
            if (r1 == 0) goto L_0x00f5
            int r12 = r1.hashCode()
            goto L_0x00f6
        L_0x00f5:
            r12 = 0
        L_0x00f6:
            androidx.datastore.core.R7N8DF4OVS r3 = r11.this$0
            oOOO0O0O.o000o0OO.OooO0o r3 = r3.OooO0Oo()
            r11.L$0 = r1
            r11.L$1 = r6
            r11.L$2 = r6
            r11.I$0 = r12
            r11.label = r2
            java.lang.Object r2 = r3.eyd3OXAZgV(r11)
            if (r2 != r0) goto L_0x010d
            return r0
        L_0x010d:
            r0 = r12
            r12 = r2
        L_0x010f:
            java.lang.Number r12 = (java.lang.Number) r12
            int r12 = r12.intValue()
            oOOO0O0O.o000o0OO.DxDJysLV5r r2 = new oOOO0O0O.o000o0OO.DxDJysLV5r
            r2.<init>(r1, r0, r12)
            return r2
        L_0x011b:
            r12 = move-exception
            r1.OyIbF7L6XB(r6)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C9872eyd3OXAZgV<? super C1607DxDJysLV5r> eyd3oxazgv) {
        return ((DataStoreImpl$InitDataStore$doRun$initData$1) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
