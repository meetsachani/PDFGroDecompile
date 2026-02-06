package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class AndroidTextToolbar$textActionModeCallback$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidTextToolbar$textActionModeCallback$1(R7N8DF4OVS r7n8df4ovs) {
        super(0);
        this.this$0 = r7n8df4ovs;
    }

    public final void invoke() {
        this.this$0.actionMode = null;
    }
}
