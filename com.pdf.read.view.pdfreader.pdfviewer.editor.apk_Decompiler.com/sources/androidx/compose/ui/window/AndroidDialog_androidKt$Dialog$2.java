package androidx.compose.ui.window;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000O00.DxDJysLV5r;
import oOOO0O0O.o000O00.R7N8DF4OVS;

final class AndroidDialog_androidKt$Dialog$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ R7N8DF4OVS $dialog;
    final /* synthetic */ LayoutDirection $layoutDirection;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ DxDJysLV5r $properties;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidDialog_androidKt$Dialog$2(R7N8DF4OVS r7n8df4ovs, Function0<Unit> function0, DxDJysLV5r dxDJysLV5r, LayoutDirection layoutDirection) {
        super(0);
        this.$dialog = r7n8df4ovs;
        this.$onDismissRequest = function0;
        this.$properties = dxDJysLV5r;
        this.$layoutDirection = layoutDirection;
    }

    public final void invoke() {
        this.$dialog.DxDJysLV5r(this.$onDismissRequest, this.$properties, this.$layoutDirection);
    }
}
