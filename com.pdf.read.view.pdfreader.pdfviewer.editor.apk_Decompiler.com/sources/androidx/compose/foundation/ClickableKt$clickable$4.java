package androidx.compose.foundation;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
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

final class ClickableKt$clickable$4 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0891OooO0oO $indication;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ String $onClickLabel;
    final /* synthetic */ C1292BsUTWEAMAI $role;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickableKt$clickable$4(Function0<Unit> function0, boolean z, C0933OooO0OO oooO0OO, C0891OooO0oO oooO0oO, String str, C1292BsUTWEAMAI bsUTWEAMAI) {
        super(3);
        this.$onClick = function0;
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
        this.$indication = oooO0oO;
        this.$onClickLabel = str;
        this.$role = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(92076020);
        C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(this.$onClick, dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        Object HISPj7KHQ7 = C3058R7N8DF4OVS.HISPj7KHQ7();
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        if (OooooOo == HISPj7KHQ7) {
            OooooOo = BsUTWEAMAI.cWbN6pumKk((Object) null, oooo00o);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
        dxDJysLV5r.o0ooOO0(1841981204);
        if (this.$enabled) {
            eyd3OXAZgV.Wja3o2vx62(this.$interactionSource, oooo0oO, dxDJysLV5r, 48);
        }
        dxDJysLV5r.OooOo(false);
        Function0 Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo2 = dxDJysLV5r.OooooOo();
        if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
            dxDJysLV5r.o000000(OooooOo2);
        }
        dxDJysLV5r.OooOo(false);
        C3036Oooo0oO oooo0oO2 = (C3036Oooo0oO) OooooOo2;
        OooO0O0 Wja3o2vx622 = androidx.compose.ui.input.pointer.BsUTWEAMAI.Wja3o2vx62(OyIbF7L6XB.o0000OO0, this.$interactionSource, Boolean.valueOf(this.$enabled), new ClickableKt$clickable$4$gesture$1(this.$enabled, this.$interactionSource, oooo0oO, BsUTWEAMAI.OyIbF7L6XB(new ClickableKt$clickable$4$delayPressInteraction$1(oooo0oO2, Wja3o2vx62), dxDJysLV5r), OyIbF7L6XB, (C9872eyd3OXAZgV<? super ClickableKt$clickable$4$gesture$1>) null));
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo3 = dxDJysLV5r.OooooOo();
        if (OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo3 = new C0903cWbN6pumKk(oooo0oO2, 0);
            dxDJysLV5r.o000000(OooooOo3);
        }
        dxDJysLV5r.OooOo(false);
        OooO0O0 oooO0O02 = (OooO0O0) OooooOo3;
        C8255OooO0o0.OooOOO0(oooO0O02, "other");
        OooO0O0 cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(oooO0O02, Wja3o2vx622, this.$interactionSource, this.$indication, this.$enabled, this.$onClickLabel, this.$role, (String) null, (Function0) null, this.$onClick);
        dxDJysLV5r.OooOo(false);
        return cWbN6pumKk;
    }
}
