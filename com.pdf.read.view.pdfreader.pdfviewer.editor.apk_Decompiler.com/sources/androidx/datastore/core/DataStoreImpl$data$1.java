package androidx.datastore.core;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
final class DataStoreImpl$data$1 extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$data$1(R7N8DF4OVS r7n8df4ovs, C9872eyd3OXAZgV<? super DataStoreImpl$data$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = r7n8df4ovs;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DataStoreImpl$data$1 dataStoreImpl$data$1 = new DataStoreImpl$data$1(this.this$0, eyd3oxazgv);
        dataStoreImpl$data$1.L$0 = obj;
        return dataStoreImpl$data$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00bf A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0030
            if (r1 == r4) goto L_0x0028
            if (r1 == r3) goto L_0x001c
            if (r1 != r2) goto L_0x0014
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00c0
        L_0x0014:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x001c:
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.o000o0OO.OooOOO0 r1 = (oOOO0O0O.o000o0OO.OooOOO0) r1
            java.lang.Object r3 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r3 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0063
        L_0x0028:
            java.lang.Object r1 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0047
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r9 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r9
            androidx.datastore.core.R7N8DF4OVS r1 = r8.this$0
            r8.L$0 = r9
            r8.label = r4
            java.lang.Object r1 = androidx.datastore.core.R7N8DF4OVS.OooO0OO(r1, r8)
            if (r1 != r0) goto L_0x0044
            return r0
        L_0x0044:
            r7 = r1
            r1 = r9
            r9 = r7
        L_0x0047:
            oOOO0O0O.o000o0OO.OooOOO0 r9 = (oOOO0O0O.o000o0OO.OooOOO0) r9
            boolean r4 = r9 instanceof oOOO0O0O.o000o0OO.C1607DxDJysLV5r
            if (r4 == 0) goto L_0x0066
            r4 = r9
            oOOO0O0O.o000o0OO.DxDJysLV5r r4 = (oOOO0O0O.o000o0OO.C1607DxDJysLV5r) r4
            java.lang.Object r4 = r4.eyd3OXAZgV()
            r8.L$0 = r1
            r8.L$1 = r9
            r8.label = r3
            java.lang.Object r3 = r1.emit(r4, r8)
            if (r3 != r0) goto L_0x0061
            return r0
        L_0x0061:
            r3 = r1
            r1 = r9
        L_0x0063:
            r9 = r1
            r1 = r3
            goto L_0x0075
        L_0x0066:
            boolean r3 = r9 instanceof oOOO0O0O.o000o0OO.C1617OooOOOo
            if (r3 != 0) goto L_0x00ca
            boolean r3 = r9 instanceof oOOO0O0O.o000o0OO.OooOO0
            if (r3 != 0) goto L_0x00c3
            boolean r3 = r9 instanceof oOOO0O0O.o000o0OO.C1612OooO0Oo
            if (r3 == 0) goto L_0x0075
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x0075:
            androidx.datastore.core.R7N8DF4OVS r3 = r8.this$0
            oOOO0O0O.o000o0OO.SJowARcXwM r3 = r3.inMemoryCache
            oOOO0O0O.oO0oOoo0.OoooOO0 r3 = r3.Wja3o2vx62()
            androidx.datastore.core.DataStoreImpl$data$1$1 r4 = new androidx.datastore.core.DataStoreImpl$data$1$1
            androidx.datastore.core.R7N8DF4OVS r5 = r8.this$0
            r6 = 0
            r4.<init>(r5, r6)
            kotlinx.coroutines.flow.OooO0O0 r5 = new kotlinx.coroutines.flow.OooO0O0
            r5.<init>(r4, r3)
            androidx.datastore.core.DataStoreImpl$data$1$2 r3 = new androidx.datastore.core.DataStoreImpl$data$1$2
            r3.<init>(r6)
            kotlinx.coroutines.flow.OooOO0 r4 = new kotlinx.coroutines.flow.OooOO0
            r4.<init>(r5, r3)
            androidx.datastore.core.DataStoreImpl$data$1$3 r3 = new androidx.datastore.core.DataStoreImpl$data$1$3
            r3.<init>(r9, r6)
            oOOO0O0O.oO0oOoo0.OooOOo0 r9 = new oOOO0O0O.oO0oOoo0.OooOOo0
            r5 = 0
            r9.<init>(r4, r3, r5)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB r3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.OyIbF7L6XB
            r4 = 5
            r3.<init>(r9, r4)
            androidx.datastore.core.DataStoreImpl$data$1$5 r9 = new androidx.datastore.core.DataStoreImpl$data$1$5
            androidx.datastore.core.R7N8DF4OVS r4 = r8.this$0
            r9.<init>(r4, r6)
            kotlinx.coroutines.flow.OooO00o r4 = new kotlinx.coroutines.flow.OooO00o
            r4.<init>(r3, r9)
            r8.L$0 = r6
            r8.L$1 = r6
            r8.label = r2
            java.lang.Object r9 = kotlinx.coroutines.flow.BsUTWEAMAI.SJowARcXwM(r4, r1, r8)
            if (r9 != r0) goto L_0x00c0
            return r0
        L_0x00c0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x00c3:
            oOOO0O0O.o000o0OO.OooOO0 r9 = (oOOO0O0O.o000o0OO.OooOO0) r9
            java.lang.Throwable r9 = r9.Wja3o2vx62()
            throw r9
        L_0x00ca:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.DataStoreImpl$data$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((DataStoreImpl$data$1) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
