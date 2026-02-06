package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O0.BsUTWEAMAI;
import oOOO0O0O.o00000O0.DxDJysLV5r;

final class DrawEntity$updateCache$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawEntity$updateCache$1(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final void invoke() {
        DxDJysLV5r OooO0O0 = this.this$0.cacheDrawModifier;
        if (OooO0O0 != null) {
            ((BsUTWEAMAI) OooO0O0).R7N8DF4OVS(this.this$0.buildCacheParams);
        }
        this.this$0.invalidateCache = false;
    }
}
