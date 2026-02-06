package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1", f = "InvalidationTracker.kt", l = {301, 309}, m = "invokeSuspend")
final class TriggerBasedInvalidationTracker$syncTriggers$2$1 extends SuspendLambda implements Function2<C2489Oooo0OO, C9872eyd3OXAZgV<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1(OooO00o oooO00o, C9872eyd3OXAZgV<? super TriggerBasedInvalidationTracker$syncTriggers$2$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO00o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TriggerBasedInvalidationTracker$syncTriggers$2$1 triggerBasedInvalidationTracker$syncTriggers$2$1 = new TriggerBasedInvalidationTracker$syncTriggers$2$1(this.this$0, eyd3oxazgv);
        triggerBasedInvalidationTracker$syncTriggers$2$1.L$0 = obj;
        return triggerBasedInvalidationTracker$syncTriggers$2$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.o00OoOO0.Oooo0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x005f
        L_0x0010:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0018:
            java.lang.Object r1 = r7.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0033
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            r1 = r8
            oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r1.DxDJysLV5r(r7)
            if (r8 != r0) goto L_0x0033
            return r0
        L_0x0033:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x003e
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x003e:
            androidx.room.OooO00o r8 = r7.this$0
            oOOO0O0O.o00OoOO0.OooOOO0 r8 = r8.observedTableStates
            androidx.room.ObservedTableStates$ObserveOp[] r8 = r8.Wja3o2vx62()
            if (r8 == 0) goto L_0x005f
            androidx.room.Transactor$SQLiteTransactionType r3 = androidx.room.Transactor$SQLiteTransactionType.IMMEDIATE
            androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1 r4 = new androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1$1
            androidx.room.OooO00o r5 = r7.this$0
            r6 = 0
            r4.<init>(r8, r5, r1, r6)
            r7.L$0 = r6
            r7.label = r2
            java.lang.Object r8 = r1.HISPj7KHQ7(r3, r4, r7)
            if (r8 != r0) goto L_0x005f
            return r0
        L_0x005f:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$syncTriggers$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C2489Oooo0OO oooo0OO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1) create(oooo0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
