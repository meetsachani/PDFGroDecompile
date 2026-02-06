package androidx.compose.animation;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.Ooooo00.C0853OooOo0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AnimatedVisibilityKt$AnimatedVisibility$17 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0825OyIbF7L6XB $enter;
    final /* synthetic */ C0807OooO0O0 $exit;
    final /* synthetic */ boolean $initiallyVisible;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ boolean $visible;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$17(boolean z, OooO0O0 oooO0O0, C0825OyIbF7L6XB oyIbF7L6XB, C0807OooO0O0 oooO0O02, boolean z2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$visible = z;
        this.$modifier = oooO0O0;
        this.$enter = oyIbF7L6XB;
        this.$exit = oooO0O02;
        this.$initiallyVisible = z2;
        this.$content = function2;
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
        DxDJysLV5r dxDJysLV5r;
        int i4;
        OooO0O0 oooO0O0;
        boolean z = this.$visible;
        OooO0O0 oooO0O02 = this.$modifier;
        C0825OyIbF7L6XB oyIbF7L6XB = this.$enter;
        C0807OooO0O0 oooO0O03 = this.$exit;
        boolean z2 = this.$initiallyVisible;
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        int i5 = this.$$changed;
        int i6 = i5 | 1;
        int i7 = this.$$default;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "enter");
        C8255OooO0o0.OooOOO0(oooO0O03, "exit");
        C8255OooO0o0.OooOOO0(function2, "content");
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOOo(1121582420);
        if ((i7 & 1) != 0) {
            i2 = i5 | 7;
        } else if ((i6 & 14) == 0) {
            i2 = (dxDJysLV5r2.OooO0oo(z) ? 4 : 2) | i6;
        } else {
            i2 = i6;
        }
        int i8 = i7 & 2;
        if (i8 != 0) {
            i2 |= 48;
        } else if ((i6 & 112) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(oooO0O02) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i2 |= 384;
        } else if ((i6 & 896) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(oyIbF7L6XB) ? 256 : 128;
        }
        if ((i7 & 8) != 0) {
            i2 |= 3072;
        } else if ((i6 & 7168) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(oooO0O03) ? 2048 : 1024;
        }
        if ((i7 & 16) != 0) {
            i2 |= 24576;
        } else if ((57344 & i6) == 0) {
            i2 |= dxDJysLV5r2.OooO0oo(z2) ? 16384 : 8192;
        }
        if ((i7 & 32) != 0) {
            i2 |= 196608;
        } else if ((458752 & i6) == 0) {
            i2 |= dxDJysLV5r2.OooO0oO(function2) ? 131072 : 65536;
        }
        if ((374491 & i2) != 74898 || !dxDJysLV5r2.OoooO0()) {
            if (i8 != 0) {
                oooO0O02 = OyIbF7L6XB.o0000OO0;
            }
            dxDJysLV5r2.o0ooOO0(-492369756);
            Object OooooOo = dxDJysLV5r2.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new C0853OooOo0(Boolean.valueOf(z2));
                dxDJysLV5r2.o000000(OooooOo);
            }
            dxDJysLV5r2.OooOo(false);
            C0853OooOo0 oooOo0 = (C0853OooOo0) OooooOo;
            oooOo0.BsUTWEAMAI(Boolean.valueOf(z));
            dxDJysLV5r = dxDJysLV5r2;
            i3 = i7;
            i4 = i6;
            HISPj7KHQ7.DxDJysLV5r(oooOo0, oooO0O02, oyIbF7L6XB, oooO0O03, (String) null, HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r2, 1996320812, new AnimatedVisibilityKt$AnimatedVisibility$16(function2, i2)), dxDJysLV5r2, (i2 & 112) | 196608 | (i2 & 896) | (i2 & 7168), 16);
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
            OooOoo0.OooOoO0(new AnimatedVisibilityKt$AnimatedVisibility$17(z, oooO0O0, oyIbF7L6XB, oooO0O03, z2, function2, i4, i3));
        }
    }
}
