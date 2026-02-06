package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o000O00.DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidAlertDialog_androidKt$AlertDialog$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $buttons;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ DxDJysLV5r $properties;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $title;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidAlertDialog_androidKt$AlertDialog$4(Function0<Unit> function0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, C1113Oooo0o oooo0o, long j, long j2, DxDJysLV5r dxDJysLV5r, int i, int i2) {
        super(2);
        this.$onDismissRequest = function0;
        this.$buttons = function2;
        this.$modifier = oooO0O0;
        this.$title = function22;
        this.$text = function23;
        this.$shape = oooo0o;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$properties = dxDJysLV5r;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.HISPj7KHQ7(this.$onDismissRequest, this.$buttons, this.$modifier, this.$title, this.$text, this.$shape, this.$backgroundColor, this.$contentColor, this.$properties, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
