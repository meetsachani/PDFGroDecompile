package androidx.compose.material;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2552OooOO0O;
import oOOO0O0O.o00Ooo.C2604R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BottomNavigationKt$BottomNavigation$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ float $elevation;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomNavigationKt$BottomNavigation$2(OooO0O0 oooO0O0, long j, long j2, float f, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$elevation = f;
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
        OooO0O0 oooO0O0 = this.$modifier;
        long j = this.$backgroundColor;
        long j2 = this.$contentColor;
        float f = this.$elevation;
        Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        int i3 = this.$$changed;
        int i4 = i3 | 1;
        int i5 = this.$$default;
        int i6 = OyIbF7L6XB.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(function3, "content");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(456489494);
        int i7 = i5 & 1;
        if (i7 != 0) {
            i2 = i3 | 7;
        } else if ((i4 & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0O0) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        if ((i4 & 112) == 0) {
            i2 |= ((i5 & 2) != 0 || !dxDJysLV5r.OooO0o(j)) ? 16 : 32;
        }
        if ((i4 & 896) == 0) {
            i2 |= ((i5 & 4) != 0 || !dxDJysLV5r.OooO0o(j2)) ? 128 : 256;
        }
        int i8 = i5 & 8;
        if (i8 != 0) {
            i2 |= 3072;
        } else if ((i4 & 7168) == 0) {
            i2 |= dxDJysLV5r.OooO0Oo(f) ? 2048 : 1024;
        }
        if ((16 & i5) != 0) {
            i2 |= 24576;
        } else if ((57344 & i4) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function3) ? 16384 : 8192;
        }
        if ((46811 & i2) != 9362 || !dxDJysLV5r.OoooO0()) {
            dxDJysLV5r.o00O0O();
            if (dxDJysLV5r.Oooo0oO()) {
                if (i7 != 0) {
                    oooO0O0 = OyIbF7L6XB.o0000OO0;
                }
                if ((2 & i5) != 0) {
                    j = OooO0OO.DxDJysLV5r((C2552OooOO0O) dxDJysLV5r.OooOOOO(OooO0OO.eyd3OXAZgV()));
                    i2 &= -113;
                }
                if ((4 & i5) != 0) {
                    j2 = OooO0OO.Wja3o2vx62(j, dxDJysLV5r);
                    i2 &= -897;
                }
                if (i8 != 0) {
                    f = C2604R7N8DF4OVS.HISPj7KHQ7();
                }
            } else {
                dxDJysLV5r.o0OoOo0();
                if ((2 & i5) != 0) {
                    i2 &= -113;
                }
                if ((4 & i5) != 0) {
                    i2 &= -897;
                }
            }
            dxDJysLV5r.OooOoO0();
            int i9 = i2 << 3;
            DxDJysLV5r.BsUTWEAMAI(oooO0O0, (C1113Oooo0o) null, j, j2, (C0886BsUTWEAMAI) null, f, HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, 678339930, new BottomNavigationKt$BottomNavigation$1(function3, i2)), dxDJysLV5r, (i2 & 14) | 1572864 | (i9 & 896) | (i9 & 7168) | ((i2 << 6) & 458752), 18);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        float f2 = f;
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new BottomNavigationKt$BottomNavigation$2(oooO0O0, j, j2, f2, function3, i4, i5));
        }
    }
}
