package androidx.compose.animation;

import androidx.compose.animation.core.SJowARcXwM;
import androidx.compose.animation.core.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0860OooOoo;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class EnterExitTransitionKt$slideInOut$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ String $labelPrefix;
    final /* synthetic */ o00000O $slideIn;
    final /* synthetic */ o00000O $slideOut;
    final /* synthetic */ cWbN6pumKk $transition;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EnterExitTransitionKt$slideInOut$1(cWbN6pumKk cwbn6pumkk, o00000O o00000o, o00000O o00000o2, String str) {
        super(3);
        this.$transition = cwbn6pumkk;
        this.$slideIn = o00000o;
        this.$slideOut = o00000o2;
        this.$labelPrefix = str;
    }

    /* renamed from: invoke$lambda-1  reason: not valid java name */
    private static final boolean m19invoke$lambda1(C3036Oooo0oO oooo0oO) {
        return ((Boolean) oooo0oO.getValue()).booleanValue();
    }

    /* renamed from: invoke$lambda-2  reason: not valid java name */
    private static final void m20invoke$lambda2(C3036Oooo0oO oooo0oO, boolean z) {
        oooo0oO.setValue(Boolean.valueOf(z));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(158379472);
        cWbN6pumKk cwbn6pumkk2 = this.$transition;
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(cwbn6pumkk2);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, C3031Oooo00o.o0000Oo);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo;
        if (this.$transition.cWbN6pumKk() == this.$transition.OooO0OO() && !this.$transition.OooO0o0()) {
            m20invoke$lambda2(oooo0oO, false);
        } else if (!(this.$slideIn.getValue() == null && this.$slideOut.getValue() == null)) {
            m20invoke$lambda2(oooo0oO, true);
        }
        if (m19invoke$lambda1(oooo0oO)) {
            cWbN6pumKk cwbn6pumkk3 = this.$transition;
            int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
            Oooo0 OyIbF7L6XB = SJowARcXwM.OyIbF7L6XB();
            String str = this.$labelPrefix;
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo2 = dxDJysLV5r.OooooOo();
            if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo2 = str + " slide";
                dxDJysLV5r.o000000(OooooOo2);
            }
            dxDJysLV5r.OooOo(false);
            C0860OooOoo SJowARcXwM = androidx.compose.animation.core.BsUTWEAMAI.SJowARcXwM(cwbn6pumkk3, OyIbF7L6XB, (String) OooooOo2, dxDJysLV5r, 0);
            cWbN6pumKk cwbn6pumkk4 = this.$transition;
            o00000O o00000o = this.$slideIn;
            o00000O o00000o2 = this.$slideOut;
            dxDJysLV5r.o0ooOO0(1157296644);
            boolean OooO0oO2 = dxDJysLV5r.OooO0oO(cwbn6pumkk4);
            Object OooooOo3 = dxDJysLV5r.OooooOo();
            if (OooO0oO2 || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo3 = new OooO00o(SJowARcXwM, o00000o, o00000o2);
                dxDJysLV5r.o000000(OooooOo3);
            }
            dxDJysLV5r.OooOo(false);
            oooO0O0 = oooO0O0.OoooO0O((OooO00o) OooooOo3);
        }
        dxDJysLV5r.OooOo(false);
        return oooO0O0;
    }
}
