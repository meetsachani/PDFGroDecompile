package androidx.compose.foundation.text.selection;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo0.OooO00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectionManager$3 extends Lambda implements Function1<Long, Unit> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionManager$3(BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.this$0 = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        BsUTWEAMAI bsUTWEAMAI = this.this$0;
        Pair OooOOO0 = bsUTWEAMAI.OooOOO0(j, bsUTWEAMAI.OooO0oo());
        OooO00o oooO00o = (OooO00o) OooOOO0.component1();
        Map map = (Map) OooOOO0.component2();
        if (!C8255OooO0o0.OooO0o(oooO00o, this.this$0.OooO0oo())) {
            this.this$0.selectionRegistrar.OooO0oo(map);
            this.this$0.OooO0oO().invoke(oooO00o);
        }
        this.this$0.OooO0Oo().eyd3OXAZgV();
        this.this$0.OooOO0();
    }
}
