package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo0.OooO00o;

final class SelectionManager$6 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager$6(BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        if (this.this$0.selectionRegistrar.Wja3o2vx62().containsKey(Long.valueOf(j))) {
            this.this$0.OooOO0O();
            this.this$0.OooOo0O((OooO00o) null);
        }
    }
}
