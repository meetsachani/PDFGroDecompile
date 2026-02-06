package androidx.compose.foundation.relocation;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0851OooOOo0;
import oOOO0O0O.Ooooooo.C1061BsUTWEAMAI;
import oOOO0O0O.Ooooooo.C1062DxDJysLV5r;
import oOOO0O0O.Ooooooo.C1063HISPj7KHQ7;
import oOOO0O0O.Ooooooo.C1065Wja3o2vx62;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BringIntoViewRequesterKt$bringIntoViewRequester$2 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, OooO0O0> {
    final /* synthetic */ C1062DxDJysLV5r $bringIntoViewRequester;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BringIntoViewRequesterKt$bringIntoViewRequester$2(C1062DxDJysLV5r dxDJysLV5r) {
        super(3);
        this.$bringIntoViewRequester = dxDJysLV5r;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
    }

    public final OooO0O0 invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$composed");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-992853993);
        C1063HISPj7KHQ7 OooOoO0 = oOOO0O0O.o0000O0.DxDJysLV5r.OooOoO0(dxDJysLV5r);
        dxDJysLV5r.o0ooOO0(1157296644);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(OooOoO0);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            C8255OooO0o0.OooOOO0(OooOoO0, "defaultParent");
            OooooOo = new C1065Wja3o2vx62(OooOoO0);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        final C1061BsUTWEAMAI bsUTWEAMAI = (C1061BsUTWEAMAI) OooooOo;
        final C1062DxDJysLV5r dxDJysLV5r2 = this.$bringIntoViewRequester;
        if (dxDJysLV5r2 instanceof Wja3o2vx62) {
            C3017OooOo.Wja3o2vx62(dxDJysLV5r2, new Function1<C3018OooOo0, C3019OooOo00>() {
                public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
                    C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
                    ((Wja3o2vx62) dxDJysLV5r2).Wja3o2vx62().Wja3o2vx62(bsUTWEAMAI);
                    return new C0851OooOOo0(5, dxDJysLV5r2, bsUTWEAMAI);
                }
            }, dxDJysLV5r);
        }
        dxDJysLV5r.OooOo(false);
        return bsUTWEAMAI;
    }
}
