package androidx.compose.foundation;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.focus.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000O.C1081OooO0Oo;
import oOOO0O0O.o00000O.OooO0OO;
import oOOO0O0O.o0000oo.C1364HISPj7KHQ7;
import oOOO0O0O.o0000oo.C1365Wja3o2vx62;
import oOOO0O0O.o0000oo.C1366eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FocusableKt$focusableInNonTouchMode$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FocusableKt$focusableInNonTouchMode$2(boolean z, C0933OooO0OO oooO0OO) {
        super(3);
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-618949501);
        final C1365Wja3o2vx62 wja3o2vx62 = (C1365Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OyIbF7L6XB());
        OooO0O0 Wja3o2vx62 = BsUTWEAMAI.Wja3o2vx62(this.$interactionSource, R7N8DF4OVS.HISPj7KHQ7(OyIbF7L6XB.o0000OO0, new Function1<OooO0OO, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OooO0OO) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(OooO0OO oooO0OO) {
                C8255OooO0o0.OooOOO0(oooO0OO, "$this$focusProperties");
                ((C1081OooO0Oo) oooO0OO).OooO00o(!(((C1366eyd3OXAZgV) wja3o2vx62).HISPj7KHQ7() == C1364HISPj7KHQ7.Wja3o2vx62()));
            }
        }), this.$enabled);
        dxDJysLV5r.OooOo(false);
        return Wja3o2vx62;
    }
}
