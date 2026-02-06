package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.R7N8DF4OVS;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000OOo.C1442R7N8DF4OVS;
import oOOO0O0O.o00Oo0.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BasicTextKt$selectionIdSaver$1 extends Lambda implements Function2<C1442R7N8DF4OVS, Long, Long> {
    final /* synthetic */ OooO $selectionRegistrar;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BasicTextKt$selectionIdSaver$1(OooO oooO) {
        super(2);
        this.$selectionRegistrar = oooO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((C1442R7N8DF4OVS) obj, ((Number) obj2).longValue());
    }

    public final Long invoke(C1442R7N8DF4OVS r7n8df4ovs, long j) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "$this$Saver");
        if (R7N8DF4OVS.Wja3o2vx62(this.$selectionRegistrar, j)) {
            return Long.valueOf(j);
        }
        return null;
    }
}
