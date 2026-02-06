package androidx.compose.ui.layout;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.Wja3o2vx62;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.node.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LayoutKt$MultiMeasureLayout$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooOOO0 $measurePolicy;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutKt$MultiMeasureLayout$2(OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, OooOOO0 oooOOO0, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$content = function2;
        this.$measurePolicy = oooOOO0;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        OooO0O0 oooO0O0 = this.$modifier;
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        OooOOO0 oooOOO0 = this.$measurePolicy;
        int i3 = this.$$changed;
        int i4 = i3 | 1;
        int i5 = this.$$default;
        C8255OooO0o0.OooOOO0(function2, "content");
        C8255OooO0o0.OooOOO0(oooOOO0, "measurePolicy");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1949933075);
        int i6 = i5 & 1;
        if (i6 != 0) {
            i2 = i3 | 7;
        } else if ((i4 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0O0) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        if ((i5 & 2) != 0) {
            i2 |= 48;
        } else if ((i4 & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function2) ? 32 : 16;
        }
        if ((i5 & 4) != 0) {
            i2 |= 384;
        } else if ((i4 & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooOOO0) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            if (i6 != 0) {
                oooO0O0 = OyIbF7L6XB.o0000OO0;
            }
            OooO0O0 eyd3OXAZgV = Wja3o2vx62.eyd3OXAZgV(oooO0O0, dxDJysLV5r);
            C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
            LayoutDirection layoutDirection = (LayoutDirection) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO00o());
            o00O0O o00o0o = (o00O0O) dxDJysLV5r.OooOOOO(androidx.compose.ui.platform.OooO0O0.OooO0o0());
            Function0 SJowARcXwM = BsUTWEAMAI.Constructor;
            int i7 = ((i2 << 3) & 896) | 6;
            dxDJysLV5r.o0ooOO0(-692256719);
            if (dxDJysLV5r.Oooo00O() instanceof C2996DxDJysLV5r) {
                dxDJysLV5r.o0OOO0o();
                if (dxDJysLV5r.Oooo()) {
                    dxDJysLV5r.OooOOOo(SJowARcXwM);
                } else {
                    dxDJysLV5r.o00000();
                }
                dxDJysLV5r.OooOOoo();
                C1197HISPj7KHQ7.cWbN6pumKk.getClass();
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(eyd3OXAZgV, HISPj7KHQ7.BsUTWEAMAI(), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(oooOOO0, HISPj7KHQ7.DxDJysLV5r(), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(layoutDirection, HISPj7KHQ7.eyd3OXAZgV(), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.OooO00o(o00o0o, HISPj7KHQ7.R7N8DF4OVS(), dxDJysLV5r);
                androidx.compose.runtime.BsUTWEAMAI.R7N8DF4OVS(LayoutKt$MultiMeasureLayout$1$1.INSTANCE, dxDJysLV5r);
                dxDJysLV5r.OooOo0o();
                oOOO0O0O.o000ooo0.OooOOO0.OooOO0o((i7 >> 6) & 14, function2, dxDJysLV5r, true, false);
            } else {
                eyd3OXAZgV.OooOO0();
                throw null;
            }
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        OooO0O0 oooO0O02 = oooO0O0;
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LayoutKt$MultiMeasureLayout$2(oooO0O02, function2, oooOOO0, i4, i5));
        }
    }
}
