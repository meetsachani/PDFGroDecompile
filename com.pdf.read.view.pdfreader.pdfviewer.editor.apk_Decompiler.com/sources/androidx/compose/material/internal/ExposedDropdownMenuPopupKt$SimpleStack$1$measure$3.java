package androidx.compose.material.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ExposedDropdownMenuPopupKt$SimpleStack$1$measure$3 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ List<C1186OooOoO> $placeables;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuPopupKt$SimpleStack$1$measure$3(List<? extends C1186OooOoO> list) {
        super(1);
        this.$placeables = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        int o00Oo0 = OooOO0O.o00Oo0(this.$placeables);
        if (o00Oo0 >= 0) {
            int i = 0;
            while (true) {
                C1187OooOoO0.OooO00o(oooOoO0, this.$placeables.get(i), 0, 0);
                if (i != o00Oo0) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }
}
