package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.cWbN6pumKk;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.OooOoo  reason: case insensitive filesystem */
public final class C0860OooOoo {
    public final /* synthetic */ cWbN6pumKk HISPj7KHQ7;
    private C0861OooOoo0 data;
    private final String label;
    private final Oooo0 typeConverter;

    public C0860OooOoo(cWbN6pumKk cwbn6pumkk, Oooo0 oooo0, String str) {
        C8255OooO0o0.OooOOO0(oooo0, "typeConverter");
        C8255OooO0o0.OooOOO0(str, "label");
        this.HISPj7KHQ7 = cwbn6pumkk;
        this.typeConverter = oooo0;
        this.label = str;
    }

    public final C0861OooOoo0 HISPj7KHQ7(Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(function1, "transitionSpec");
        C0861OooOoo0 oooOoo0 = this.data;
        cWbN6pumKk cwbn6pumkk = this.HISPj7KHQ7;
        if (oooOoo0 == null) {
            oooOoo0 = new C0861OooOoo0(this, new Oooo000(cwbn6pumkk, function12.invoke(cwbn6pumkk.cWbN6pumKk()), C3607eyd3OXAZgV.OooOOoo(this.typeConverter, function12.invoke(cwbn6pumkk.cWbN6pumKk())), this.typeConverter, this.label), function1, function12);
            this.data = oooOoo0;
            cwbn6pumkk.DxDJysLV5r(oooOoo0.Wja3o2vx62());
        }
        oooOoo0.BsUTWEAMAI(function12);
        oooOoo0.R7N8DF4OVS(function1);
        oooOoo0.cWbN6pumKk(cwbn6pumkk.OooO0O0());
        return oooOoo0;
    }

    public final C0861OooOoo0 Wja3o2vx62() {
        return this.data;
    }

    public final void eyd3OXAZgV() {
        C0861OooOoo0 oooOoo0 = this.data;
        if (oooOoo0 != null) {
            Oooo000 Wja3o2vx62 = oooOoo0.Wja3o2vx62();
            Function1 eyd3OXAZgV = oooOoo0.eyd3OXAZgV();
            cWbN6pumKk cwbn6pumkk = this.HISPj7KHQ7;
            Wja3o2vx62.OyIbF7L6XB(eyd3OXAZgV.invoke(cwbn6pumkk.OooO0O0().Wja3o2vx62()), oooOoo0.eyd3OXAZgV().invoke(cwbn6pumkk.OooO0O0().HISPj7KHQ7()), (C0844OooOO0O) oooOoo0.DxDJysLV5r().invoke(cwbn6pumkk.OooO0O0()));
        }
    }
}
