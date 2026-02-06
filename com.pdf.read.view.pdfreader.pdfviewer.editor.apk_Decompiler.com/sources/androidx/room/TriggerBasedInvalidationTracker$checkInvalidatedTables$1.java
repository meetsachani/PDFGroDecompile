package androidx.room;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OoOO0.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {440, 448}, m = "checkInvalidatedTables")
final class TriggerBasedInvalidationTracker$checkInvalidatedTables$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$checkInvalidatedTables$1(OooO00o oooO00o, C9872eyd3OXAZgV<? super TriggerBasedInvalidationTracker$checkInvalidatedTables$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = oooO00o;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OooO00o.HISPj7KHQ7(this.this$0, (OooOOOO) null, this);
    }
}
