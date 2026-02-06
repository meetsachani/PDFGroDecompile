package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class AndroidAlertDialog_androidKt$AlertDialog$1$1$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $confirmButton;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $dismissButton;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidAlertDialog_androidKt$AlertDialog$1$1$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22) {
        super(2);
        this.$dismissButton = function2;
        this.$$dirty = i;
        this.$confirmButton = function22;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$dismissButton;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(-1046483318);
        if (function2 != null) {
            function2.invoke(dxDJysLV5r2, Integer.valueOf((this.$$dirty >> 9) & 14));
            Unit unit = Unit.INSTANCE;
        }
        dxDJysLV5r2.OooOo(false);
        this.$confirmButton.invoke(dxDJysLV5r2, Integer.valueOf((this.$$dirty >> 3) & 14));
    }
}
