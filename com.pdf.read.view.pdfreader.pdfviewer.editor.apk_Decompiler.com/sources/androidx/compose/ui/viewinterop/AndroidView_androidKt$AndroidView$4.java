package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidView_androidKt$AndroidView$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1<Context, View> $factory;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<View, Unit> $update;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidView_androidKt$AndroidView$4(Function1<? super Context, View> function1, OooO0O0 oooO0O0, Function1<View, Unit> function12, int i, int i2) {
        super(2);
        this.$factory = function1;
        this.$modifier = oooO0O0;
        this.$update = function12;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.HISPj7KHQ7(this.$factory, this.$modifier, this.$update, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
