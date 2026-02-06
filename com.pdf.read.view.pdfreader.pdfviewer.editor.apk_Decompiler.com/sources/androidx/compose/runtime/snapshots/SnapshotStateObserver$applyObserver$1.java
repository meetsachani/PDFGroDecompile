package androidx.compose.runtime.snapshots;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000.SJowARcXwM;

final class SnapshotStateObserver$applyObserver$1 extends Lambda implements Function2<Set<? extends Object>, SJowARcXwM, Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateObserver$applyObserver$1(BsUTWEAMAI bsUTWEAMAI) {
        super(2);
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((Set<? extends Object>) (Set) obj, (SJowARcXwM) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<? extends Object> set, SJowARcXwM sJowARcXwM) {
        BsUTWEAMAI.HISPj7KHQ7(this.this$0, set);
        if (BsUTWEAMAI.Wja3o2vx62(this.this$0)) {
            BsUTWEAMAI.cWbN6pumKk(this.this$0);
        }
    }
}
