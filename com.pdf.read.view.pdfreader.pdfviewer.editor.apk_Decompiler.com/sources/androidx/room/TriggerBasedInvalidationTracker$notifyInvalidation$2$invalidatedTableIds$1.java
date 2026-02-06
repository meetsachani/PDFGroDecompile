package androidx.room;

import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1", f = "InvalidationTracker.kt", l = {413, 420}, m = "invokeSuspend")
final class TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 extends SuspendLambda implements Function2<C2489Oooo0OO, C9872eyd3OXAZgV<? super Set<? extends Integer>>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1(OooO00o oooO00o, C9872eyd3OXAZgV<? super TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooO00o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1 = new TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1(this.this$0, eyd3oxazgv);
        triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1.L$0 = obj;
        return triggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.o00OoOO0.Oooo0OO} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)     // Catch:{ SQLException -> 0x0056 }
            goto L_0x0053
        L_0x0010:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0018:
            java.lang.Object r1 = r6.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0033
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = r1.DxDJysLV5r(r6)
            if (r7 != r0) goto L_0x0033
            return r0
        L_0x0033:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L_0x003e
            kotlin.collections.EmptySet r7 = kotlin.collections.EmptySet.INSTANCE
            return r7
        L_0x003e:
            androidx.room.Transactor$SQLiteTransactionType r7 = androidx.room.Transactor$SQLiteTransactionType.IMMEDIATE     // Catch:{ SQLException -> 0x0056 }
            androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1 r3 = new androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1$1     // Catch:{ SQLException -> 0x0056 }
            androidx.room.OooO00o r4 = r6.this$0     // Catch:{ SQLException -> 0x0056 }
            r5 = 0
            r3.<init>(r4, r5)     // Catch:{ SQLException -> 0x0056 }
            r6.L$0 = r5     // Catch:{ SQLException -> 0x0056 }
            r6.label = r2     // Catch:{ SQLException -> 0x0056 }
            java.lang.Object r7 = r1.HISPj7KHQ7(r7, r3, r6)     // Catch:{ SQLException -> 0x0056 }
            if (r7 != r0) goto L_0x0053
            return r0
        L_0x0053:
            java.util.Set r7 = (java.util.Set) r7     // Catch:{ SQLException -> 0x0056 }
            goto L_0x0058
        L_0x0056:
            kotlin.collections.EmptySet r7 = kotlin.collections.EmptySet.INSTANCE
        L_0x0058:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C2489Oooo0OO oooo0OO, C9872eyd3OXAZgV<? super Set<Integer>> eyd3oxazgv) {
        return ((TriggerBasedInvalidationTracker$notifyInvalidation$2$invalidatedTableIds$1) create(oooo0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
