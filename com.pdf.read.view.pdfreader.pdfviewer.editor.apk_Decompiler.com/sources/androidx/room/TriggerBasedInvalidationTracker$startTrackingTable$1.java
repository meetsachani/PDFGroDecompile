package androidx.room;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.TriggerBasedInvalidationTracker", f = "InvalidationTracker.kt", l = {323, 328}, m = "startTrackingTable")
final class TriggerBasedInvalidationTracker$startTrackingTable$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$startTrackingTable$1(OooO00o oooO00o, C9872eyd3OXAZgV<? super TriggerBasedInvalidationTracker$startTrackingTable$1> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = oooO00o;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return OooO00o.BsUTWEAMAI(this.this$0, (C2489Oooo0OO) null, 0, this);
    }
}
