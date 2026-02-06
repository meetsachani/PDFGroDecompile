package androidx.compose.ui.focus;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.Wja3o2vx62;
import androidx.compose.ui.platform.C0348OooO0Oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000O.OooO;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class FocusChangedModifierKt$onFocusChanged$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ Function1<OooO, Unit> $onFocusChanged;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FocusChangedModifierKt$onFocusChanged$2(Function1<? super OooO, Unit> function1) {
        super(3);
        this.$onFocusChanged = function1;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, -1741761824, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = BsUTWEAMAI.cWbN6pumKk((Object) null, C3031Oooo00o.o0000Oo);
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        final C3036Oooo0oO oooo0oO = (C3036Oooo0oO) cWbN6pumKk;
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        final Function1<OooO, Unit> function1 = this.$onFocusChanged;
        AnonymousClass1 r1 = new Function1<OooO, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((OooO) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(OooO oooO) {
                C8255OooO0o0.OooOOO0(oooO, "it");
                if (!C8255OooO0o0.OooO0o(oooo0oO.getValue(), oooO)) {
                    oooo0oO.setValue(oooO);
                    function1.invoke(oooO);
                }
            }
        };
        int i2 = Wja3o2vx62.HISPj7KHQ7;
        OooO0O0 HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7(oyIbF7L6XB, C0348OooO0Oo.eyd3OXAZgV() ? new FocusEventModifierKt$onFocusEvent$$inlined$debugInspectorInfo$1(r1) : C0348OooO0Oo.HISPj7KHQ7(), new FocusEventModifierKt$onFocusEvent$2(r1));
        dxDJysLV5r.OooOo(false);
        return HISPj7KHQ7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
