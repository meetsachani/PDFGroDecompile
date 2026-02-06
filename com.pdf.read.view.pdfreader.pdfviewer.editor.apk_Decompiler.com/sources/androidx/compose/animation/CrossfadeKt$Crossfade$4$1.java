package androidx.compose.animation;

import androidx.compose.animation.core.BsUTWEAMAI;
import androidx.compose.animation.core.SJowARcXwM;
import androidx.compose.animation.core.cWbN6pumKk;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.Ooooo00.Oooo000;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class CrossfadeKt$Crossfade$4$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ C0844OooOO0O $animationSpec;
    final /* synthetic */ Function3<Object, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Object $stateForContent;
    final /* synthetic */ cWbN6pumKk $this_Crossfade;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CrossfadeKt$Crossfade$4$1(cWbN6pumKk cwbn6pumkk, int i, C0844OooOO0O oooOO0O, Object obj, Function3<Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(2);
        this.$this_Crossfade = cwbn6pumkk;
        this.$$dirty = i;
        this.$animationSpec = oooOO0O;
        this.$stateForContent = obj;
        this.$content = function3;
    }

    /* access modifiers changed from: private */
    /* renamed from: invoke$lambda-1  reason: not valid java name */
    public static final float m7invoke$lambda1(o00000O o00000o) {
        return ((Number) o00000o.getValue()).floatValue();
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
        cWbN6pumKk cwbn6pumkk2 = this.$this_Crossfade;
        CrossfadeKt$Crossfade$4$1$alpha$2 crossfadeKt$Crossfade$4$1$alpha$2 = new CrossfadeKt$Crossfade$4$1$alpha$2(this.$animationSpec);
        Object obj = this.$stateForContent;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOO0(-1338768149);
        Oooo0 Wja3o2vx62 = SJowARcXwM.Wja3o2vx62();
        dxDJysLV5r2.o0ooOO0(-142660079);
        Object cWbN6pumKk = cwbn6pumkk2.cWbN6pumKk();
        dxDJysLV5r2.o0ooOO0(-438678252);
        float f = 0.0f;
        float f2 = C8255OooO0o0.OooO0o(cWbN6pumKk, obj) ? 1.0f : 0.0f;
        dxDJysLV5r2.OooOo(false);
        Float valueOf = Float.valueOf(f2);
        Object OooO0OO = cwbn6pumkk2.OooO0OO();
        dxDJysLV5r2.o0ooOO0(-438678252);
        if (C8255OooO0o0.OooO0o(OooO0OO, obj)) {
            f = 1.0f;
        }
        dxDJysLV5r2.OooOo(false);
        Oooo000 OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB(cwbn6pumkk2, valueOf, Float.valueOf(f), (C0844OooOO0O) crossfadeKt$Crossfade$4$1$alpha$2.invoke(cwbn6pumkk2.OooO0O0(), dxDJysLV5r2, 0), Wja3o2vx62, "FloatAnimation", dxDJysLV5r2);
        dxDJysLV5r2.OooOo(false);
        dxDJysLV5r2.OooOo(false);
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        dxDJysLV5r2.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r2.OooO0oO(OyIbF7L6XB);
        Object OooooOo = dxDJysLV5r2.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new CrossfadeKt$Crossfade$4$1$1$1(OyIbF7L6XB);
            dxDJysLV5r2.o000000(OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        OooO0O0 OooOOO0 = C8252OooO0OO.OooOOO0(oyIbF7L6XB, (Function1) OooooOo);
        Function3<Object, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        Object obj2 = this.$stateForContent;
        int i2 = this.$$dirty;
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r2, -1990474327, false, dxDJysLV5r2, 1376089335);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(OooOOO0);
        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r2.o0OOO0o();
            if (dxDJysLV5r2.Oooo()) {
                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r2.o00000();
            }
            androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, OooOOOO, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
            dxDJysLV5r2.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-1253629305);
            dxDJysLV5r2.o0ooOO0(-222715758);
            function3.invoke(obj2, dxDJysLV5r2, Integer.valueOf((i2 >> 9) & 112));
            dxDJysLV5r2.OooOo(false);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, false, true, false);
            dxDJysLV5r2.OooOo(false);
            return;
        }
        eyd3OXAZgV.OooOO0();
        throw null;
    }
}
