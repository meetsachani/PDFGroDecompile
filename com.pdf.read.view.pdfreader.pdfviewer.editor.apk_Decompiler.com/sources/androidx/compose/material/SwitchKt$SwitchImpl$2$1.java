package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o00000Oo.C1116Oooo0oo;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SwitchKt$SwitchImpl$2$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ o00000O $trackColor$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwitchKt$SwitchImpl$2$1(o00000O o00000o) {
        super(1);
        this.$trackColor$delegate = o00000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$Canvas");
        o00000O o00000o = this.$trackColor$delegate;
        int i = C0332OoooO0.HISPj7KHQ7;
        long OooO0oo = ((OooOO0O) o00000o.getValue()).OooO0oo();
        float Oooo = sJowARcXwM.Oooo(C0332OoooO0.DxDJysLV5r());
        float Oooo2 = sJowARcXwM.Oooo(C0332OoooO0.eyd3OXAZgV());
        float f = Oooo2 / ((float) 2);
        C1286SJowARcXwM.OoooOo0(sJowARcXwM, OooO0oo, Wja3o2vx62.BsUTWEAMAI(f, eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO())), Wja3o2vx62.BsUTWEAMAI(Oooo - f, eyd3OXAZgV.cWbN6pumKk(sJowARcXwM.OoooOOO())), Oooo2, C1116Oooo0oo.Round, 480);
    }
}
