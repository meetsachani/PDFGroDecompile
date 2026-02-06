package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1116Oooo0oo;
import oOOO0O0O.o00000Oo.OooOO0O;
import oOOO0O0O.o00000Oo.SJowARcXwM;
import oOOO0O0O.o00000Oo.cWbN6pumKk;
import oOOO0O0O.o0000Ooo.C1282OooO0OO;
import oOOO0O0O.o0000Ooo.C1283OooO0Oo;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00Ooo.C2548OooO0o0;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class CheckboxKt$CheckboxImpl$1$1 extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    final /* synthetic */ o00000O $borderColor$delegate;
    final /* synthetic */ o00000O $boxColor$delegate;
    final /* synthetic */ C2548OooO0o0 $checkCache;
    final /* synthetic */ o00000O $checkCenterGravitationShiftFraction$delegate;
    final /* synthetic */ o00000O $checkColor$delegate;
    final /* synthetic */ o00000O $checkDrawFraction$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CheckboxKt$CheckboxImpl$1$1(C2548OooO0o0 oooO0o0, o00000O o00000o, o00000O o00000o2, o00000O o00000o3, o00000O o00000o4, o00000O o00000o5) {
        super(1);
        this.$checkCache = oooO0o0;
        this.$boxColor$delegate = o00000o;
        this.$borderColor$delegate = o00000o2;
        this.$checkColor$delegate = o00000o3;
        this.$checkDrawFraction$delegate = o00000o4;
        this.$checkCenterGravitationShiftFraction$delegate = o00000o5;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1286SJowARcXwM sJowARcXwM) {
        C1286SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        C8255OooO0o0.OooOOO0(sJowARcXwM2, "$this$Canvas");
        float floor = (float) Math.floor((double) sJowARcXwM2.Oooo(OooO0O0.StrokeWidth));
        long OooO0oo = ((OooOO0O) this.$boxColor$delegate.getValue()).OooO0oo();
        long OooO0oo2 = ((OooOO0O) this.$borderColor$delegate.getValue()).OooO0oo();
        float Oooo = sJowARcXwM2.Oooo(OooO0O0.RadiusSize);
        float f = floor / 2.0f;
        C1283OooO0Oo oooO0Oo = new C1283OooO0Oo(0, 0, floor, 0.0f, 30);
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM());
        boolean OooO00o = OooOO0O.OooO00o(OooO0oo, OooO0oo2);
        C1282OooO0OO oooO0OO = C1282OooO0OO.HISPj7KHQ7;
        if (OooO00o) {
            C1286SJowARcXwM.OooOo0O(sJowARcXwM, OooO0oo, 0, HISPj7KHQ7.SJowARcXwM(cWbN6pumKk, cWbN6pumKk), C9591OooOO0o.HISPj7KHQ7(Oooo, Oooo), oooO0OO, 226);
        } else {
            long BsUTWEAMAI = Wja3o2vx62.BsUTWEAMAI(floor, floor);
            float f2 = cWbN6pumKk - (((float) 2) * floor);
            long SJowARcXwM = HISPj7KHQ7.SJowARcXwM(f2, f2);
            float max = Math.max(0.0f, Oooo - floor);
            long j = SJowARcXwM;
            float f3 = f;
            C1286SJowARcXwM.OooOo0O(sJowARcXwM, OooO0oo, BsUTWEAMAI, j, C9591OooOO0o.HISPj7KHQ7(max, max), oooO0OO, 224);
            float f4 = cWbN6pumKk - floor;
            float f5 = Oooo - f3;
            C1286SJowARcXwM.OooOo0O(sJowARcXwM, OooO0oo2, Wja3o2vx62.BsUTWEAMAI(f3, f3), HISPj7KHQ7.SJowARcXwM(f4, f4), C9591OooOO0o.HISPj7KHQ7(f5, f5), oooO0Oo, 224);
        }
        long OooO0oo3 = ((OooOO0O) this.$checkColor$delegate.getValue()).OooO0oo();
        float floatValue = ((Number) this.$checkDrawFraction$delegate.getValue()).floatValue();
        float floatValue2 = ((Number) this.$checkCenterGravitationShiftFraction$delegate.getValue()).floatValue();
        C2548OooO0o0 oooO0o0 = this.$checkCache;
        C1283OooO0Oo oooO0Oo2 = new C1283OooO0Oo(C1116Oooo0oo.Square, 0, floor, 0.0f, 26);
        float cWbN6pumKk2 = R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM());
        float Oooo0 = C3595DxDJysLV5r.Oooo0(0.4f, 0.5f, floatValue2);
        float Oooo02 = C3595DxDJysLV5r.Oooo0(0.7f, 0.5f, floatValue2);
        float Oooo03 = C3595DxDJysLV5r.Oooo0(0.5f, 0.5f, floatValue2);
        float Oooo04 = C3595DxDJysLV5r.Oooo0(0.3f, 0.5f, floatValue2);
        ((cWbN6pumKk) oooO0o0.HISPj7KHQ7()).OooOO0();
        ((cWbN6pumKk) oooO0o0.HISPj7KHQ7()).OooO0OO(0.2f * cWbN6pumKk2, Oooo03 * cWbN6pumKk2);
        ((cWbN6pumKk) oooO0o0.HISPj7KHQ7()).OooO0O0(Oooo0 * cWbN6pumKk2, Oooo02 * cWbN6pumKk2);
        ((cWbN6pumKk) oooO0o0.HISPj7KHQ7()).OooO0O0(0.8f * cWbN6pumKk2, cWbN6pumKk2 * Oooo04);
        ((SJowARcXwM) oooO0o0.Wja3o2vx62()).eyd3OXAZgV(oooO0o0.HISPj7KHQ7());
        ((cWbN6pumKk) oooO0o0.eyd3OXAZgV()).OooOO0();
        ((SJowARcXwM) oooO0o0.Wja3o2vx62()).Wja3o2vx62(0.0f, ((SJowARcXwM) oooO0o0.Wja3o2vx62()).HISPj7KHQ7() * floatValue, oooO0o0.eyd3OXAZgV());
        C1286SJowARcXwM.OooOOOO(sJowARcXwM, oooO0o0.eyd3OXAZgV(), OooO0oo3, oooO0Oo2, 52);
    }
}
