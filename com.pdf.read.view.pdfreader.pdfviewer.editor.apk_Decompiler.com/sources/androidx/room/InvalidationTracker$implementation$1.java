package androidx.room;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final /* synthetic */ class InvalidationTracker$implementation$1 extends FunctionReferenceImpl implements Function1<Set<? extends Integer>, Unit> {
    public InvalidationTracker$implementation$1(Object obj) {
        super(1, obj, Wja3o2vx62.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Set<Integer>) (Set) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<Integer> set) {
        C8255OooO0o0.OooOOO0(set, "p0");
        Wja3o2vx62.cWbN6pumKk((Wja3o2vx62) this.receiver, set);
    }
}
