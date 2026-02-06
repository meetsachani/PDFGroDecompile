package androidx.compose.ui.window;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidDialog_androidKt$DialogLayout$1$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ List<C1186OooOoO> $placeables;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidDialog_androidKt$DialogLayout$1$measure$1(List<? extends C1186OooOoO> list) {
        super(1);
        this.$placeables = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        List<C1186OooOoO> list = this.$placeables;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1187OooOoO0.OooO00o(oooOoO0, list.get(i), 0, 0);
        }
    }
}
