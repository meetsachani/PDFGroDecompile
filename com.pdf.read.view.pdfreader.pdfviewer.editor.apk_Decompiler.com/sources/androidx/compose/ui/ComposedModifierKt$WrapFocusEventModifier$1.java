package androidx.compose.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000O.DxDJysLV5r;
import oOOO0O0O.o00000O.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ComposedModifierKt$WrapFocusEventModifier$1 extends Lambda implements Function3<Wja3o2vx62, C3061cWbN6pumKk, Integer, DxDJysLV5r> {
    public static final ComposedModifierKt$WrapFocusEventModifier$1 INSTANCE = new ComposedModifierKt$WrapFocusEventModifier$1();

    public ComposedModifierKt$WrapFocusEventModifier$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C2371HISPj7KHQ7.OooOo00(obj);
        return invoke((Wja3o2vx62) null, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final DxDJysLV5r invoke(Wja3o2vx62 wja3o2vx62, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "mod");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-1790596922);
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(wja3o2vx62);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new DxDJysLV5r(new ComposedModifierKt$WrapFocusEventModifier$1$modifier$1$1(wja3o2vx62));
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        final DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) OooooOo;
        dxDJysLV5r.OooooO0(new Function0<Unit>() {
            public final void invoke() {
                dxDJysLV5r2.OooO0O0();
            }
        });
        dxDJysLV5r.OooOo(false);
        return dxDJysLV5r2;
    }
}
