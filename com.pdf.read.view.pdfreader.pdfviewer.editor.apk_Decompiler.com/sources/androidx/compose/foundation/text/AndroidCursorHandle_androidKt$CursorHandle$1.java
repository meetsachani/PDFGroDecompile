package androidx.compose.foundation.text;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidCursorHandle_androidKt$CursorHandle$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidCursorHandle_androidKt$CursorHandle$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooO0O0 oooO0O0, int i) {
        super(2);
        this.$content = function2;
        this.$modifier = oooO0O0;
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
        if (this.$content == null) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r2.o0ooOO0(1275643833);
            HISPj7KHQ7.Wja3o2vx62(this.$modifier, dxDJysLV5r2, (this.$$dirty >> 3) & 14);
            dxDJysLV5r2.OooOo(false);
            return;
        }
        DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r3.o0ooOO0(1275643903);
        this.$content.invoke(dxDJysLV5r3, Integer.valueOf((this.$$dirty >> 6) & 14));
        dxDJysLV5r3.OooOo(false);
    }
}
