package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", l = {233, 233, 237}, m = "invokeSuspend")
final class TriggerBasedInvalidationTracker$createFlow$1 extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ String[] $resolvedTableNames;
    final /* synthetic */ int[] $tableIds;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(OooO00o oooO00o, int[] iArr, boolean z, String[] strArr, C9872eyd3OXAZgV<? super TriggerBasedInvalidationTracker$createFlow$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO00o;
        this.$tableIds = iArr;
        this.$emitInitialState = z;
        this.$resolvedTableNames = strArr;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.this$0, this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, eyd3oxazgv);
        triggerBasedInvalidationTracker$createFlow$1.L$0 = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x0092 A[Catch:{ all -> 0x001d }, RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0030
            if (r1 == r5) goto L_0x0028
            if (r1 == r4) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0018:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x001d }
            goto L_0x0093
        L_0x001d:
            r12 = move-exception
            goto L_0x0099
        L_0x0020:
            java.lang.Object r1 = r11.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x006e
        L_0x0028:
            java.lang.Object r1 = r11.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r1 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x005a
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r12 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r12
            androidx.room.OooO00o r1 = r11.this$0
            oOOO0O0O.o00OoOO0.OooOOO0 r1 = r1.observedTableStates
            int[] r6 = r11.$tableIds
            boolean r1 = r1.eyd3OXAZgV(r6)
            if (r1 == 0) goto L_0x0070
            androidx.room.OooO00o r1 = r11.this$0
            androidx.room.BsUTWEAMAI r1 = r1.database
            r11.L$0 = r12
            r11.label = r5
            r5 = 0
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = oOOO0O0O.o0OoooOo.C5505OooOOO0.o00Ooo(r1, r5, r11)
            if (r1 != r0) goto L_0x0057
            return r0
        L_0x0057:
            r10 = r1
            r1 = r12
            r12 = r10
        L_0x005a:
            oOOO0O0O.oOo00OoO.SJowARcXwM r12 = (oOOO0O0O.oOo00OoO.C9869SJowARcXwM) r12
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1 r5 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1
            androidx.room.OooO00o r6 = r11.this$0
            r5.<init>(r6, r2)
            r11.L$0 = r1
            r11.label = r4
            java.lang.Object r12 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r12, r5, r11)
            if (r12 != r0) goto L_0x006e
            return r0
        L_0x006e:
            r7 = r1
            goto L_0x0071
        L_0x0070:
            r7 = r12
        L_0x0071:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ all -> 0x001d }
            r5.<init>()     // Catch:{ all -> 0x001d }
            androidx.room.OooO00o r12 = r11.this$0     // Catch:{ all -> 0x001d }
            androidx.room.DxDJysLV5r r12 = r12.observedTableVersions     // Catch:{ all -> 0x001d }
            androidx.room.SJowARcXwM r1 = new androidx.room.SJowARcXwM     // Catch:{ all -> 0x001d }
            boolean r6 = r11.$emitInitialState     // Catch:{ all -> 0x001d }
            java.lang.String[] r8 = r11.$resolvedTableNames     // Catch:{ all -> 0x001d }
            int[] r9 = r11.$tableIds     // Catch:{ all -> 0x001d }
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9)     // Catch:{ all -> 0x001d }
            r11.L$0 = r2     // Catch:{ all -> 0x001d }
            r11.label = r3     // Catch:{ all -> 0x001d }
            kotlin.coroutines.intrinsics.CoroutineSingletons r12 = r12.HISPj7KHQ7(r1, r11)     // Catch:{ all -> 0x001d }
            if (r12 != r0) goto L_0x0093
            return r0
        L_0x0093:
            kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch:{ all -> 0x001d }
            r12.<init>()     // Catch:{ all -> 0x001d }
            throw r12     // Catch:{ all -> 0x001d }
        L_0x0099:
            androidx.room.OooO00o r0 = r11.this$0
            oOOO0O0O.o00OoOO0.OooOOO0 r0 = r0.observedTableStates
            int[] r1 = r11.$tableIds
            r0.DxDJysLV5r(r1)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TriggerBasedInvalidationTracker$createFlow$1) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
