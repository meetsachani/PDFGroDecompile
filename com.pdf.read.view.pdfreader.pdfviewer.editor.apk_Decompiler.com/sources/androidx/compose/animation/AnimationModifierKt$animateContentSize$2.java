package androidx.compose.animation;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.runtime.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class AnimationModifierKt$animateContentSize$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C0844OooOO0O $animationSpec;
    final /* synthetic */ Function2<C1488OyIbF7L6XB, C1488OyIbF7L6XB, Unit> $finishedListener;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimationModifierKt$animateContentSize$2(Function2<? super C1488OyIbF7L6XB, ? super C1488OyIbF7L6XB, Unit> function2, C0844OooOO0O oooOO0O) {
        super(3);
        this.$finishedListener = function2;
        this.$animationSpec = oooOO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-843180607);
        dxDJysLV5r.o0ooOO0(773894976);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = C2371HISPj7KHQ7.DxDJysLV5r(C3017OooOo.SJowARcXwM(EmptyCoroutineContext.INSTANCE, dxDJysLV5r), dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        C8365OooOo0 eyd3OXAZgV = ((R7N8DF4OVS) OooooOo).eyd3OXAZgV();
        dxDJysLV5r.OooOo(false);
        C0844OooOO0O oooOO0O = this.$animationSpec;
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(eyd3OXAZgV);
        Object OooooOo2 = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo2 = new OyIbF7L6XB(oooOO0O, eyd3OXAZgV);
            dxDJysLV5r.o000000(OooooOo2);
        }
        dxDJysLV5r.OooOo(false);
        OyIbF7L6XB oyIbF7L6XB = (OyIbF7L6XB) OooooOo2;
        oyIbF7L6XB.OooO0O0(this.$finishedListener);
        OooO0O0 OoooO0O = C8368OooOo0o.OooOo00(oooO0O0).OoooO0O(oyIbF7L6XB);
        dxDJysLV5r.OooOo(false);
        return OoooO0O;
    }
}
