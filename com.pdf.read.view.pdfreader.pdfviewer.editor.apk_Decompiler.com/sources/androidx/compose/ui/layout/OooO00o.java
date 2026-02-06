package androidx.compose.ui.layout;

import androidx.compose.ui.node.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.C1193Oooo00O;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;

public final class OooO00o {
    /* access modifiers changed from: private */
    public R7N8DF4OVS _state;
    private final Function2<BsUTWEAMAI, C3002OooO0Oo, Unit> setCompositionContext = new SubcomposeLayoutState$setCompositionContext$1(this);
    private final Function2<BsUTWEAMAI, Function2<? super C1192OooOooo, ? super C1483HISPj7KHQ7, ? extends OooOOO>, Unit> setMeasurePolicy = new SubcomposeLayoutState$setMeasurePolicy$1(this);
    private final Function2<BsUTWEAMAI, OooO00o, Unit> setRoot = new SubcomposeLayoutState$setRoot$1(this);
    /* access modifiers changed from: private */
    public final C1193Oooo00O slotReusePolicy;

    public OooO00o(C1193Oooo00O oooo00O) {
        this.slotReusePolicy = oooo00O;
    }

    public final Function2 BsUTWEAMAI() {
        return this.setRoot;
    }

    public final Function2 DxDJysLV5r() {
        return this.setMeasurePolicy;
    }

    public final R7N8DF4OVS R7N8DF4OVS() {
        R7N8DF4OVS r7n8df4ovs = this._state;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
    }

    public final Function2 eyd3OXAZgV() {
        return this.setCompositionContext;
    }
}
