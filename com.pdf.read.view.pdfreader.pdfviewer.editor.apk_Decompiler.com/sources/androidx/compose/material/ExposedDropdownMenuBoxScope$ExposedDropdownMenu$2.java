package androidx.compose.material;

import androidx.compose.material.internal.eyd3OXAZgV;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0853OooOo0;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1120OoooO0O;
import oOOO0O0O.o000Ooo.C1481BsUTWEAMAI;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Ooo.C2566OooOoO;
import oOOO0O0O.o00Ooo.C2569OooOoo;
import oOOO0O0O.o00Ooo.C2572OooOooo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ boolean $expanded;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onDismissRequest;
    final /* synthetic */ C2569OooOoo $tmp0_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2(C2569OooOoo oooOoo, boolean z, Function0<Unit> function0, OooO0O0 oooO0O0, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$tmp0_rcvr = oooOoo;
        this.$expanded = z;
        this.$onDismissRequest = function0;
        this.$modifier = oooO0O0;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        int i3;
        int i4;
        DxDJysLV5r dxDJysLV5r;
        OooO0O0 oooO0O0;
        C2569OooOoo oooOoo = this.$tmp0_rcvr;
        boolean z = this.$expanded;
        Function0<Unit> function0 = this.$onDismissRequest;
        OooO0O0 oooO0O02 = this.$modifier;
        Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        int i5 = this.$$changed;
        int i6 = i5 | 1;
        int i7 = this.$$default;
        C2572OooOooo oooOooo = (C2572OooOooo) oooOoo;
        oooOooo.getClass();
        C8255OooO0o0.OooOOO0(function0, "onDismissRequest");
        C8255OooO0o0.OooOOO0(function3, "content");
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOOo(-1165636223);
        if ((i7 & 1) != 0) {
            i2 = i5 | 7;
        } else if ((i6 & 14) == 0) {
            i2 = (dxDJysLV5r2.OooO0oo(z) ? 4 : 2) | i6;
        } else {
            i2 = i6;
        }
        if ((i7 & 2) != 0) {
            i2 |= 48;
        } else if ((i6 & 112) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(function0) ? 32 : 16;
        }
        int i8 = i7 & 4;
        if (i8 != 0) {
            i2 |= 384;
        } else if ((i6 & 896) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(oooO0O02) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i2 |= 3072;
        } else if ((i6 & 7168) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(function3) ? 2048 : 1024;
        }
        if ((i7 & 16) != 0) {
            i2 |= 24576;
        } else if ((57344 & i6) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(oooOooo) ? 16384 : 8192;
        }
        if ((46811 & i2) != 9362 || !dxDJysLV5r2.OoooO0()) {
            if (i8 != 0) {
                oooO0O02 = OyIbF7L6XB.o0000OO0;
            }
            dxDJysLV5r2.o0ooOO0(-492369756);
            Object OooooOo = dxDJysLV5r2.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new C0853OooOo0(Boolean.FALSE);
                dxDJysLV5r2.o000000(OooooOo);
            }
            dxDJysLV5r2.OooOo(false);
            C0853OooOo0 oooOo0 = (C0853OooOo0) OooooOo;
            oooOo0.BsUTWEAMAI(Boolean.valueOf(z));
            if (((Boolean) oooOo0.HISPj7KHQ7()).booleanValue() || ((Boolean) oooOo0.Wja3o2vx62()).booleanValue()) {
                dxDJysLV5r2.o0ooOO0(-492369756);
                Object OooooOo2 = dxDJysLV5r2.OooooOo();
                if (OooooOo2 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo2 = BsUTWEAMAI.cWbN6pumKk(new C1120OoooO0O(C1120OoooO0O.Center), C3031Oooo00o.o0000Oo);
                    dxDJysLV5r2.o000000(OooooOo2);
                }
                dxDJysLV5r2.OooOo(false);
                C3036Oooo0oO oooo0oO = (C3036Oooo0oO) OooooOo2;
                C1491Wja3o2vx62 wja3o2vx62 = (C1491Wja3o2vx62) dxDJysLV5r2.OooOOOO(androidx.compose.ui.platform.OooO0O0.BsUTWEAMAI());
                C0853OooOo0 oooOo02 = oooOo0;
                long HISPj7KHQ7 = C1481BsUTWEAMAI.Zero;
                dxDJysLV5r2.o0ooOO0(1157296644);
                boolean OooO0oO = dxDJysLV5r2.OooO0oO(oooo0oO);
                Object OooooOo3 = dxDJysLV5r2.OooooOo();
                if (OooO0oO || OooooOo3 == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                    OooooOo3 = new ExposedDropdownMenuBoxScope$ExposedDropdownMenu$popupPositionProvider$1$1(oooo0oO);
                    dxDJysLV5r2.o000000(OooooOo3);
                }
                dxDJysLV5r2.OooOo(false);
                dxDJysLV5r = dxDJysLV5r2;
                i3 = i7;
                i4 = i6;
                eyd3OXAZgV.HISPj7KHQ7(function0, new C2566OooOoO(HISPj7KHQ7, wja3o2vx62, (Function2) OooooOo3), HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, -406650841, new ExposedDropdownMenuBoxScope$ExposedDropdownMenu$1(oooOo02, oooo0oO, oooOooo, oooO0O02, function3, i2)), dxDJysLV5r2, ((i2 >> 3) & 14) | 384, 0);
            } else {
                dxDJysLV5r = dxDJysLV5r2;
                i3 = i7;
                i4 = i6;
            }
            oooO0O0 = oooO0O02;
        } else {
            dxDJysLV5r2.o0OoOo0();
            oooO0O0 = oooO0O02;
            dxDJysLV5r = dxDJysLV5r2;
            i3 = i7;
            i4 = i6;
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2(oooOooo, z, function0, oooO0O0, function3, i4, i3));
        }
    }
}
