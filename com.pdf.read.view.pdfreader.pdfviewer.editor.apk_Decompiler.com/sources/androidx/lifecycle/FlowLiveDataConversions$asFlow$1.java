package androidx.lifecycle;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {107, 112, 113, 115}, m = "invokeSuspend")
public final class FlowLiveDataConversions$asFlow$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ LiveData<T> $this_asFlow;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FlowLiveDataConversions$asFlow$1(LiveData<T> liveData, C9872eyd3OXAZgV<? super FlowLiveDataConversions$asFlow$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_asFlow = liveData;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(C8524OooO0o0 oooO0o0, Object obj) {
        ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(obj);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        FlowLiveDataConversions$asFlow$1 flowLiveDataConversions$asFlow$1 = new FlowLiveDataConversions$asFlow$1(this.$this_asFlow, eyd3oxazgv);
        flowLiveDataConversions$asFlow$1.L$0 = obj;
        return flowLiveDataConversions$asFlow$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0088 A[Catch:{ all -> 0x002c }, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L_0x003e
            if (r1 == r5) goto L_0x0036
            if (r1 == r4) goto L_0x002e
            if (r1 == r3) goto L_0x0024
            if (r1 == r2) goto L_0x001b
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x001b:
            java.lang.Object r0 = r9.L$0
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x00b0
        L_0x0024:
            java.lang.Object r1 = r9.L$0
            androidx.lifecycle.Observer r1 = (androidx.lifecycle.Observer) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x002c }
            goto L_0x0089
        L_0x002c:
            r10 = move-exception
            goto L_0x008f
        L_0x002e:
            java.lang.Object r1 = r9.L$0
            androidx.lifecycle.Observer r1 = (androidx.lifecycle.Observer) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x002c }
            goto L_0x007e
        L_0x0036:
            java.lang.Object r1 = r9.L$0
            androidx.lifecycle.Observer r1 = (androidx.lifecycle.Observer) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x0064
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r10 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r10
            androidx.lifecycle.HISPj7KHQ7 r1 = new androidx.lifecycle.HISPj7KHQ7
            r1.<init>(r10)
            int r10 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r10 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r10 = r10.OooO0O0()
            androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1 r7 = new androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1
            androidx.lifecycle.LiveData<T> r8 = r9.$this_asFlow
            r7.<init>(r8, r1, r6)
            r9.L$0 = r1
            r9.label = r5
            java.lang.Object r10 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r10, r7, r9)
            if (r10 != r0) goto L_0x0064
            return r0
        L_0x0064:
            int r10 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7     // Catch:{ all -> 0x002c }
            oOOO0O0O.oO0oOoO0.o00O0O r10 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7     // Catch:{ all -> 0x002c }
            oOOO0O0O.oO0oOoO0.o00O0O r10 = r10.OooO0O0()     // Catch:{ all -> 0x002c }
            androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2 r5 = new androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2     // Catch:{ all -> 0x002c }
            androidx.lifecycle.LiveData<T> r7 = r9.$this_asFlow     // Catch:{ all -> 0x002c }
            r5.<init>(r7, r1, r6)     // Catch:{ all -> 0x002c }
            r9.L$0 = r1     // Catch:{ all -> 0x002c }
            r9.label = r4     // Catch:{ all -> 0x002c }
            java.lang.Object r10 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r10, r5, r9)     // Catch:{ all -> 0x002c }
            if (r10 != r0) goto L_0x007e
            return r0
        L_0x007e:
            r9.L$0 = r1     // Catch:{ all -> 0x002c }
            r9.label = r3     // Catch:{ all -> 0x002c }
            kotlin.coroutines.intrinsics.CoroutineSingletons r10 = kotlinx.coroutines.HISPj7KHQ7.eyd3OXAZgV(r9)     // Catch:{ all -> 0x002c }
            if (r10 != r0) goto L_0x0089
            return r0
        L_0x0089:
            kotlin.KotlinNothingValueException r10 = new kotlin.KotlinNothingValueException     // Catch:{ all -> 0x002c }
            r10.<init>()     // Catch:{ all -> 0x002c }
            throw r10     // Catch:{ all -> 0x002c }
        L_0x008f:
            int r3 = oOOO0O0O.oO0oOoO0.C8374OooOooO.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r3 = oOOO0O0O.oO0oo00O.C8562OooO0oo.HISPj7KHQ7
            oOOO0O0O.oO0oOoO0.o00O0O r3 = r3.OooO0O0()
            oOOO0O0O.oO0oOoO0.o00Ooo r4 = oOOO0O0O.oO0oOoO0.o00Ooo.o0000OO0
            oOOO0O0O.oOo00OoO.SJowARcXwM r3 = r3.plus(r4)
            androidx.lifecycle.FlowLiveDataConversions$asFlow$1$3 r4 = new androidx.lifecycle.FlowLiveDataConversions$asFlow$1$3
            androidx.lifecycle.LiveData<T> r5 = r9.$this_asFlow
            r4.<init>(r5, r1, r6)
            r9.L$0 = r10
            r9.label = r2
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r3, r4, r9)
            if (r1 != r0) goto L_0x00af
            return r0
        L_0x00af:
            r0 = r10
        L_0x00b0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.FlowLiveDataConversions$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((FlowLiveDataConversions$asFlow$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
