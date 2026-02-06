package androidx.compose.animation;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.animation.core.SJowARcXwM;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.OoooOoo.C0814OooOO0;
import oOOO0O0O.OoooOoo.C0818OooOOO0;
import oOOO0O0O.Ooooo00.C0832DxDJysLV5r;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OyIbF7L6XB extends C0814OooOO0 {
    private C0818OooOOO0 animData;
    private final C0832DxDJysLV5r animSpec;
    private Function2<? super C1488OyIbF7L6XB, ? super C1488OyIbF7L6XB, Unit> listener;
    private final C8365OooOo0 scope;

    public OyIbF7L6XB(C0832DxDJysLV5r dxDJysLV5r, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "animSpec");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        this.animSpec = dxDJysLV5r;
        this.scope = oooOo0;
    }

    public final OooOOO HISPj7KHQ7(C1179OooOOOo oooOOOo, C1178OooOO0o oooOO0o, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        C8255OooO0o0.OooOOO0(oooOO0o, "measurable");
        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j);
        long eyd3OXAZgV = C9591OooOO0o.eyd3OXAZgV(cWbN6pumKk.OooOoOO(), cWbN6pumKk.OooO0oO());
        C0818OooOOO0 oooOOO0 = this.animData;
        if (oooOOO0 == null) {
            oooOOO0 = new C0818OooOOO0(new HISPj7KHQ7(new C1488OyIbF7L6XB(eyd3OXAZgV), SJowARcXwM.OooO00o(), new C1488OyIbF7L6XB(C9591OooOO0o.eyd3OXAZgV(1, 1))), eyd3OXAZgV);
        } else if (!C1488OyIbF7L6XB.Wja3o2vx62(eyd3OXAZgV, ((C1488OyIbF7L6XB) oooOOO0.HISPj7KHQ7().SJowARcXwM()).DxDJysLV5r())) {
            oooOOO0.eyd3OXAZgV(((C1488OyIbF7L6XB) oooOOO0.HISPj7KHQ7().OooO00o()).DxDJysLV5r());
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(this.scope, (C9869SJowARcXwM) null, (CoroutineStart) null, new SizeAnimationModifier$animateTo$data$1$1(oooOOO0, eyd3OXAZgV, this, (C9872eyd3OXAZgV<? super SizeAnimationModifier$animateTo$data$1$1>) null), 3);
        }
        this.animData = oooOOO0;
        long DxDJysLV5r = ((C1488OyIbF7L6XB) oooOOO0.HISPj7KHQ7().OooO00o()).DxDJysLV5r();
        return oooOOOo.OooOooo((int) (DxDJysLV5r >> 32), (int) (DxDJysLV5r & 4294967295L), kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new SizeAnimationModifier$measure$1(cWbN6pumKk));
    }

    public final void OooO0O0(Function2 function2) {
        this.listener = function2;
    }

    public final C0832DxDJysLV5r R7N8DF4OVS() {
        return this.animSpec;
    }

    public final Function2 SJowARcXwM() {
        return this.listener;
    }
}
