package oOOO0O0O.o0OOOoOo;

import oOOO0O0O.o0OOOo.C4042HISPj7KHQ7;
import oOOO0O0O.o0OOOo.C4043OooO00o;
import oOOO0O0O.o0OOOo.C4046SJowARcXwM;
import oOOO0O0O.o0OOOo.C4048cWbN6pumKk;
import oOOO0O0O.o0OOOo.C4049eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOOoOo.OooOOo  reason: case insensitive filesystem */
public final class C4100OooOOo implements C4046SJowARcXwM {
    private final String name;
    private final C4049eyd3OXAZgV payloadEncoding;
    private final C4048cWbN6pumKk transformer;
    private final C4099OooOOOo transportContext;
    private final C4102OooOOoo transportInternal;

    public C4100OooOOo(C4099OooOOOo oooOOOo, String str, C4049eyd3OXAZgV eyd3oxazgv, C4048cWbN6pumKk cwbn6pumkk, C4102OooOOoo oooOOoo) {
        this.transportContext = oooOOOo;
        this.name = str;
        this.payloadEncoding = eyd3oxazgv;
        this.transformer = cwbn6pumkk;
        this.transportInternal = oooOOoo;
    }

    public final C4099OooOOOo HISPj7KHQ7() {
        return this.transportContext;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0OOOoOo.OooO0O0, java.lang.Object] */
    public final void Wja3o2vx62(C4042HISPj7KHQ7 hISPj7KHQ7, C4043OooO00o oooO00o) {
        C4102OooOOoo oooOOoo = this.transportInternal;
        ? obj = new Object();
        obj.BsUTWEAMAI(this.transportContext);
        obj.eyd3OXAZgV(hISPj7KHQ7);
        obj.R7N8DF4OVS(this.name);
        obj.DxDJysLV5r(this.transformer);
        obj.Wja3o2vx62(this.payloadEncoding);
        ((OooOo00) oooOOoo).BsUTWEAMAI(obj.HISPj7KHQ7(), oooO00o);
    }
}
