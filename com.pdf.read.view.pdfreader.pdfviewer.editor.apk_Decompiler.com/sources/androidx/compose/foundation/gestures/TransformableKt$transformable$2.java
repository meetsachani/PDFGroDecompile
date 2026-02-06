package androidx.compose.foundation.gestures;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0920OooOOO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

final class TransformableKt$transformable$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ boolean $lockRotationOnZoomPan;
    final /* synthetic */ C0920OooOOO $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformableKt$transformable$2(C0920OooOOO oooOOO, boolean z, boolean z2) {
        super(3);
        this.$lockRotationOnZoomPan = z;
        this.$enabled = z2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(1509335853);
        C3036Oooo0oO OyIbF7L6XB = BsUTWEAMAI.OyIbF7L6XB((Object) null, dxDJysLV5r);
        C3036Oooo0oO OyIbF7L6XB2 = BsUTWEAMAI.OyIbF7L6XB(Boolean.valueOf(this.$lockRotationOnZoomPan), dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new TransformableKt$transformable$2$block$1$1(OyIbF7L6XB2, OyIbF7L6XB, (C9872eyd3OXAZgV<? super TransformableKt$transformable$2$block$1$1>) null);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        Function2 function2 = (Function2) OooooOo;
        boolean z = this.$enabled;
        OooO0O0 oooO0O02 = OyIbF7L6XB.o0000OO0;
        if (z) {
            oooO0O02 = androidx.compose.ui.input.pointer.BsUTWEAMAI.eyd3OXAZgV(oooO0O02, Unit.INSTANCE, function2);
        }
        dxDJysLV5r.OooOo(false);
        return oooO0O02;
    }
}
