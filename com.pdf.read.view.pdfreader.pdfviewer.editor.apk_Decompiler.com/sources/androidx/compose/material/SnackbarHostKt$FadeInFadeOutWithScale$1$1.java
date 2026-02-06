package androidx.compose.material;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.semantics.eyd3OXAZgV;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.Ooooo00.C0843OooOO0;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.C1297eyd3OXAZgV;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2574Oooo0;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00Ooo.C2596OooooO0;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o0OoOo0;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class SnackbarHostKt$FadeInFadeOutWithScale$1$1 extends Lambda implements Function3<Function2<? super C3061cWbN6pumKk, ? super Integer, ? extends Unit>, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ C2594Ooooo00 $current;
    final /* synthetic */ C2594Ooooo00 $key;
    final /* synthetic */ List<C2594Ooooo00> $keys;
    final /* synthetic */ C2574Oooo0 $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$FadeInFadeOutWithScale$1$1(C2594Ooooo00 ooooo00, C2594Ooooo00 ooooo002, List<C2594Ooooo00> list, C2574Oooo0 oooo0) {
        super(3);
        this.$key = ooooo00;
        this.$current = ooooo002;
        this.$keys = list;
        this.$state = oooo0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Function2<? super C3061cWbN6pumKk, ? super Integer, Unit>) (Function2) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22 = function2;
        C8255OooO0o0.OooOOO0(function22, "children");
        if ((i & 14) == 0) {
            i2 = i | (((DxDJysLV5r) cwbn6pumkk).OooO0oO(function22) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        boolean OooO0o = C8255OooO0o0.OooO0o(this.$key, this.$current);
        int i3 = 75;
        int i4 = OooO0o ? 150 : 75;
        if (!OooO0o || OooOO0.o00000o0(this.$keys).size() == 1) {
            i3 = 0;
        }
        C0866Oooo00o Oooo00O = OooO0O0.Oooo00O(i4, i3, C0843OooOO0.Wja3o2vx62());
        SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1 snackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1 = new SnackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1(this.$key, this.$state);
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r2, 1016418159, -492369756);
        float f = 1.0f;
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = SJowARcXwM.Wja3o2vx62(!OooO0o ? 1.0f : 0.0f);
            dxDJysLV5r2.o000000(cWbN6pumKk);
        }
        dxDJysLV5r2.OooOo(false);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) cWbN6pumKk;
        SnackbarHostKt$animatedOpacity$2 snackbarHostKt$animatedOpacity$2 = r5;
        SnackbarHostKt$animatedOpacity$2 snackbarHostKt$animatedOpacity$22 = new SnackbarHostKt$animatedOpacity$2(hISPj7KHQ7, OooO0o, Oooo00O, snackbarHostKt$FadeInFadeOutWithScale$1$1$opacity$1, (C9872eyd3OXAZgV<? super SnackbarHostKt$animatedOpacity$2>) null);
        C3017OooOo.BsUTWEAMAI(Boolean.valueOf(OooO0o), snackbarHostKt$animatedOpacity$2, dxDJysLV5r2);
        C0831BsUTWEAMAI R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
        dxDJysLV5r2.OooOo(false);
        C0866Oooo00o Oooo00O2 = OooO0O0.Oooo00O(i4, i3, C0843OooOO0.HISPj7KHQ7());
        dxDJysLV5r2.o0ooOO0(2003504988);
        dxDJysLV5r2.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r2.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            if (OooO0o) {
                f = 0.8f;
            }
            OooooOo = SJowARcXwM.Wja3o2vx62(f);
            dxDJysLV5r2.o000000(OooooOo);
        }
        dxDJysLV5r2.OooOo(false);
        HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) OooooOo;
        C3017OooOo.BsUTWEAMAI(Boolean.valueOf(OooO0o), new SnackbarHostKt$animatedScale$1(hISPj7KHQ72, OooO0o, Oooo00O2, (C9872eyd3OXAZgV<? super SnackbarHostKt$animatedScale$1>) null), dxDJysLV5r2);
        C0831BsUTWEAMAI R7N8DF4OVS2 = hISPj7KHQ72.R7N8DF4OVS();
        dxDJysLV5r2.OooOo(false);
        oOOO0O0O.o000000o.OooO0O0 OooOOO = C8252OooO0OO.OooOOO(OyIbF7L6XB.o0000OO0, ((Number) R7N8DF4OVS2.getValue()).floatValue(), ((Number) R7N8DF4OVS2.getValue()).floatValue(), ((Number) R7N8DF4OVS.getValue()).floatValue(), 0.0f, 0.0f, (C1113Oooo0o) null, false, 65528);
        final C2594Ooooo00 ooooo00 = this.$key;
        oOOO0O0O.o000000o.OooO0O0 Wja3o2vx62 = eyd3OXAZgV.Wja3o2vx62(OooOOO, false, new Function1<C1295OooO0Oo, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C1295OooO0Oo) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(C1295OooO0Oo oooO0Oo) {
                C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
                OooO0OO.OooO0o(oooO0Oo, C1297eyd3OXAZgV.Polite);
                final C2594Ooooo00 ooooo00 = ooooo00;
                OooO0OO.eyd3OXAZgV(oooO0Oo, new Function0<Boolean>() {
                    public final Boolean invoke() {
                        ((C2596OooooO0) ooooo00).HISPj7KHQ7();
                        return Boolean.TRUE;
                    }
                });
            }
        });
        OooOOO0 OooOOOO = C2371HISPj7KHQ7.OooOOOO(dxDJysLV5r2, 733328855, false, dxDJysLV5r2, -1323940314);
        C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
        LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
        o00O0O o00o0o = (o00O0O) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
        C1197HISPj7KHQ7.cWbN6pumKk.getClass();
        Function0 HISPj7KHQ7 = androidx.compose.ui.node.HISPj7KHQ7.HISPj7KHQ7();
        androidx.compose.runtime.internal.HISPj7KHQ7 eyd3OXAZgV = androidx.compose.ui.layout.DxDJysLV5r.eyd3OXAZgV(Wja3o2vx62);
        if (dxDJysLV5r2.Oooo00O() instanceof C2996DxDJysLV5r) {
            dxDJysLV5r2.o0OOO0o();
            if (dxDJysLV5r2.Oooo()) {
                dxDJysLV5r2.OooOOOo(HISPj7KHQ7);
            } else {
                dxDJysLV5r2.o00000();
            }
            BsUTWEAMAI.OooO00o(layoutDirection, C2371HISPj7KHQ7.OooOOO(dxDJysLV5r2, dxDJysLV5r2, OooOOOO, dxDJysLV5r2, wja3o2vx62), dxDJysLV5r2);
            BsUTWEAMAI.OooO00o(o00o0o, androidx.compose.ui.node.HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r2);
            dxDJysLV5r2.OooOo0o();
            C2371HISPj7KHQ7.OooOOOo(0, eyd3OXAZgV, new o0OoOo0(dxDJysLV5r2), dxDJysLV5r2, 2058660585);
            dxDJysLV5r2.o0ooOO0(-2137368960);
            dxDJysLV5r2.o0ooOO0(-421978688);
            oOOO0O0O.o000ooo0.OooOOO0.OooOO0o(i2 & 14, function22, dxDJysLV5r2, false, false);
            C2371HISPj7KHQ7.OooOOoo(dxDJysLV5r2, false, true, false, false);
            return;
        }
        oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOO0();
        throw null;
    }
}
