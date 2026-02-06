package androidx.compose.ui.platform;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Oo0.OooOo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ eyd3OXAZgV $owner;
    final /* synthetic */ OooOo $uriHandler;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidCompositionLocals_androidKt$ProvideAndroidCompositionLocals$3(eyd3OXAZgV eyd3oxazgv, OooOo oooOo, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$owner = eyd3oxazgv;
        this.$uriHandler = oooOo;
        this.$content = function2;
        this.$$dirty = i;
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
        OooO0O0.HISPj7KHQ7(this.$owner, this.$uriHandler, this.$content, cwbn6pumkk, ((this.$$dirty << 3) & 896) | 72);
    }
}
