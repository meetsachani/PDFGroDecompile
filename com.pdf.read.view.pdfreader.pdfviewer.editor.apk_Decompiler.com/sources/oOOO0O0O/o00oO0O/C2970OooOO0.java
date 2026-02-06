package oOOO0O0O.o00oO0O;

import com.google.firebase.messaging.Constants;
import kotlin.Unit;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3060Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.o00oO0o.o00O0O;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o00oO0O.OooOO0  reason: case insensitive filesystem */
public final class C2970OooOO0 extends C2982OooOo0o {
    public static final C2970OooOO0 HISPj7KHQ7 = new C2982OooOo0o(0, 3, 1);

    /* JADX INFO: finally extract failed */
    public final void HISPj7KHQ7(OooOo oooOo, C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o) {
        o00O0O o00o0o2 = (o00O0O) oooOo.Wja3o2vx62(1);
        C3060Wja3o2vx62 wja3o2vx62 = (C3060Wja3o2vx62) oooOo.Wja3o2vx62(0);
        C2989eyd3OXAZgV eyd3oxazgv = (C2989eyd3OXAZgV) oooOo.Wja3o2vx62(2);
        C3066o00o0O OooOOO0 = o00o0o2.OooOOO0();
        try {
            eyd3oxazgv.BsUTWEAMAI(dxDJysLV5r, OooOOO0, oooO0o);
            Unit unit = Unit.INSTANCE;
            OooOOO0.OooOO0o(true);
            o00o0o.OooOO0O();
            wja3o2vx62.getClass();
            o00o0o.Oooo(o00o0o2, o00o0o2.DxDJysLV5r(wja3o2vx62));
            o00o0o.OooOOo();
        } catch (Throwable th) {
            OooOOO0.OooOO0o(false);
            throw th;
        }
    }

    public final String R7N8DF4OVS(int i) {
        return C9591OooOO0o.OooO(i, 0) ? "anchor" : C9591OooOO0o.OooO(i, 1) ? Constants.MessagePayloadKeys.FROM : C9591OooOO0o.OooO(i, 2) ? "fixups" : super.R7N8DF4OVS(i);
    }
}
