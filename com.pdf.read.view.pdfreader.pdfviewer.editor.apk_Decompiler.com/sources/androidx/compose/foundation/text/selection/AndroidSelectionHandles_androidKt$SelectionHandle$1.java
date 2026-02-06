package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AndroidSelectionHandles_androidKt$SelectionHandle$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ ResolvedTextDirection $direction;
    final /* synthetic */ boolean $handlesCrossed;
    final /* synthetic */ boolean $isStartHandle;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ long $position;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidSelectionHandles_androidKt$SelectionHandle$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooO0O0 oooO0O0, boolean z, long j, int i, ResolvedTextDirection resolvedTextDirection, boolean z2) {
        super(2);
        this.$content = function2;
        this.$modifier = oooO0O0;
        this.$isStartHandle = z;
        this.$position = j;
        this.$$dirty = i;
        this.$direction = resolvedTextDirection;
        this.$handlesCrossed = z2;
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
            dxDJysLV5r2.o0ooOO0(386443790);
            OooO0O0 oooO0O0 = this.$modifier;
            Boolean valueOf = Boolean.valueOf(this.$isStartHandle);
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.$position);
            boolean z = this.$isStartHandle;
            long j = this.$position;
            dxDJysLV5r2.o0ooOO0(511388516);
            boolean OooO0oO = dxDJysLV5r2.OooO0oO(valueOf) | dxDJysLV5r2.OooO0oO(eyd3oxazgv);
            Object OooooOo = dxDJysLV5r2.OooooOo();
            if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new AndroidSelectionHandles_androidKt$SelectionHandle$1$1$1(z, j);
                dxDJysLV5r2.o000000(OooooOo);
            }
            dxDJysLV5r2.OooOo(false);
            HISPj7KHQ7.HISPj7KHQ7(androidx.compose.ui.semantics.eyd3OXAZgV.Wja3o2vx62(oooO0O0, false, (Function1) OooooOo), this.$isStartHandle, this.$direction, this.$handlesCrossed, dxDJysLV5r2, this.$$dirty & 8176);
            dxDJysLV5r2.OooOo(false);
            return;
        }
        DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r3.o0ooOO0(386444465);
        this.$content.invoke(dxDJysLV5r3, Integer.valueOf((this.$$dirty >> 15) & 14));
        dxDJysLV5r3.OooOo(false);
    }
}
