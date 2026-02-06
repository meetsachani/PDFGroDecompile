package androidx.compose.foundation.selection;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo0o.C0891OooO0oO;
import oOOO0O0O.Ooooo0o.C0903cWbN6pumKk;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000o0.C1292BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class ToggleableKt$toggleableImpl$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0891OooO0oO $indication;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ C1292BsUTWEAMAI $role;
    final /* synthetic */ ToggleableState $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ToggleableKt$toggleableImpl$1(Function0<Unit> function0, boolean z, C0933OooO0OO oooO0OO, C0891OooO0oO oooO0oO, C1292BsUTWEAMAI bsUTWEAMAI, ToggleableState toggleableState) {
        super(3);
        this.$onClick = function0;
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
        this.$indication = oooO0oO;
        this.$role = bsUTWEAMAI;
        this.$state = toggleableState;
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0 oooO0O02 = oooO0O0;
        C8255OooO0o0.OooOOO0(oooO0O02, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, 2121285826, -492369756);
        Object HISPj7KHQ7 = C3058R7N8DF4OVS.HISPj7KHQ7();
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        if (cWbN6pumKk == HISPj7KHQ7) {
            cWbN6pumKk = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) cWbN6pumKk;
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        OooO0O0 Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62(oyIbF7L6XB, true, new ToggleableKt$toggleableImpl$1$semantics$1(this.$role, this.$state, this.$enabled, this.$onClick));
        C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(this.$onClick, dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(-2134919160);
        if (this.$enabled) {
            androidx.compose.foundation.eyd3OXAZgV.Wja3o2vx62(this.$interactionSource, oooo0oO, dxDJysLV5r, 48);
        }
        dxDJysLV5r.OooOo(false);
        Function0 Wja3o2vx622 = androidx.compose.foundation.DxDJysLV5r.Wja3o2vx62(dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        C3036Oooo0oO oooo0oO2 = (C3036Oooo0oO) OooooOo;
        C3036Oooo0oO OyIbF7L6XB2 = BsUTWEAMAI.OyIbF7L6XB(new ToggleableKt$toggleableImpl$1$delayPressInteraction$1(oooo0oO2, Wja3o2vx622), dxDJysLV5r);
        C0933OooO0OO oooO0OO = this.$interactionSource;
        Boolean valueOf = Boolean.valueOf(this.$enabled);
        ToggleableKt$toggleableImpl$1$gestures$1 toggleableKt$toggleableImpl$1$gestures$1 = r7;
        ToggleableKt$toggleableImpl$1$gestures$1 toggleableKt$toggleableImpl$1$gestures$12 = new ToggleableKt$toggleableImpl$1$gestures$1(this.$enabled, this.$interactionSource, oooo0oO, OyIbF7L6XB2, OyIbF7L6XB, (C9872eyd3OXAZgV<? super ToggleableKt$toggleableImpl$1$gestures$1>) null);
        OooO0O0 Wja3o2vx623 = androidx.compose.ui.input.pointer.BsUTWEAMAI.Wja3o2vx62(oyIbF7L6XB, oooO0OO, valueOf, toggleableKt$toggleableImpl$1$gestures$1);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo2 = dxDJysLV5r.OooooOo();
        if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = new C0903cWbN6pumKk(oooo0oO2, 2);
            dxDJysLV5r.o000000(OooooOo2);
        }
        dxDJysLV5r.OooOo(false);
        OooO0O0 OoooO0O = androidx.compose.foundation.BsUTWEAMAI.eyd3OXAZgV(this.$interactionSource, androidx.compose.foundation.eyd3OXAZgV.OyIbF7L6XB(this.$interactionSource, androidx.compose.foundation.OyIbF7L6XB.Wja3o2vx62(oooO0O02.OoooO0O((OooO0O0) OooooOo2).OoooO0O(Wja3o2vx62), this.$interactionSource, this.$indication), this.$enabled), this.$enabled).OoooO0O(Wja3o2vx623);
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }
}
