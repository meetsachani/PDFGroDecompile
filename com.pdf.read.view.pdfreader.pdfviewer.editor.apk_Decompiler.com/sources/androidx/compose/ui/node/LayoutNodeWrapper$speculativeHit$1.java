package androidx.compose.ui.node;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1201OooO0oo;
import oOOO0O0O.o0000OOo.OooOO0O;
import oOOO0O0O.o0000OOo.R7N8DF4OVS;

final class LayoutNodeWrapper$speculativeHit$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ float $distanceFromEdge;
    final /* synthetic */ R7N8DF4OVS $hitTestResult;
    final /* synthetic */ OooOO0O $hitTestSource;
    final /* synthetic */ boolean $isInLayer;
    final /* synthetic */ boolean $isTouchEvent;
    final /* synthetic */ long $pointerPosition;
    final /* synthetic */ C1201OooO0oo $this_speculativeHit;
    final /* synthetic */ R7N8DF4OVS this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNodeWrapper$speculativeHit$1(R7N8DF4OVS r7n8df4ovs, C1201OooO0oo oooO0oo, OooOO0O oooOO0O, long j, R7N8DF4OVS r7n8df4ovs2, boolean z, boolean z2, float f) {
        super(0);
        this.this$0 = r7n8df4ovs;
        this.$this_speculativeHit = oooO0oo;
        this.$hitTestSource = oooOO0O;
        this.$pointerPosition = j;
        this.$hitTestResult = r7n8df4ovs2;
        this.$isTouchEvent = z;
        this.$isInLayer = z2;
        this.$distanceFromEdge = f;
    }

    public final void invoke() {
        R7N8DF4OVS r7n8df4ovs = this.this$0;
        C1201OooO0oo DxDJysLV5r = this.$this_speculativeHit.DxDJysLV5r();
        OooOO0O oooOO0O = this.$hitTestSource;
        long j = this.$pointerPosition;
        R7N8DF4OVS r7n8df4ovs2 = this.$hitTestResult;
        boolean z = this.$isTouchEvent;
        boolean z2 = this.$isInLayer;
        float f = this.$distanceFromEdge;
        int i = R7N8DF4OVS.o0000OO0;
        r7n8df4ovs.o0000Oo(DxDJysLV5r, oooOO0O, j, r7n8df4ovs2, z, z2, f);
    }
}
