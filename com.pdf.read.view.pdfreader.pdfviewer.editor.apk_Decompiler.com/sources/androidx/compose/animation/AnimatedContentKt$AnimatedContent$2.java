package androidx.compose.animation;

import androidx.compose.animation.core.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.o000000o.C1079HISPj7KHQ7;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AnimatedContentKt$AnimatedContent$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function4<C0802BsUTWEAMAI, Object, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ DxDJysLV5r $contentAlignment;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Object $targetState;
    final /* synthetic */ Function1<C0803DxDJysLV5r, R7N8DF4OVS> $transitionSpec;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedContentKt$AnimatedContent$2(Object obj, OooO0O0 oooO0O0, Function1<? super C0803DxDJysLV5r, R7N8DF4OVS> function1, DxDJysLV5r dxDJysLV5r, Function4<? super C0802BsUTWEAMAI, Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, int i, int i2) {
        super(2);
        this.$targetState = obj;
        this.$modifier = oooO0O0;
        this.$transitionSpec = function1;
        this.$contentAlignment = dxDJysLV5r;
        this.$content = function4;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r;
        int i3;
        DxDJysLV5r dxDJysLV5r2;
        Object obj = this.$targetState;
        OooO0O0 oooO0O0 = this.$modifier;
        Function1 function1 = this.$transitionSpec;
        DxDJysLV5r dxDJysLV5r3 = this.$contentAlignment;
        Function4<C0802BsUTWEAMAI, Object, C3061cWbN6pumKk, Integer, Unit> function4 = this.$content;
        int i4 = this.$$changed;
        int i5 = i4 | 1;
        int i6 = this.$$default;
        C8255OooO0o0.OooOOO0(function4, "content");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r4 = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r4.o0ooOOo(2124549995);
        if ((i6 & 1) != 0) {
            i2 = i4 | 7;
        } else if ((i5 & 14) == 0) {
            i2 = (dxDJysLV5r4.OooO0oO(obj) ? 4 : 2) | i5;
        } else {
            i2 = i5;
        }
        int i7 = i6 & 2;
        if (i7 != 0) {
            i2 |= 48;
        } else if ((i5 & 112) == 0) {
            i2 |= dxDJysLV5r4.OooO0oO(oooO0O0) ? 32 : 16;
        }
        int i8 = i6 & 4;
        if (i8 != 0) {
            i2 |= 384;
        } else if ((i5 & 896) == 0) {
            i2 |= dxDJysLV5r4.OooO0oO(function1) ? 256 : 128;
        }
        int i9 = i6 & 8;
        if (i9 != 0) {
            i2 |= 3072;
        } else if ((i5 & 7168) == 0) {
            i2 |= dxDJysLV5r4.OooO0oO(dxDJysLV5r3) ? 2048 : 1024;
        }
        if ((i6 & 16) != 0) {
            i2 |= 24576;
        } else if ((57344 & i5) == 0) {
            i2 |= dxDJysLV5r4.OooO0oO(function4) ? 16384 : 8192;
        }
        if ((46811 & i2) != 9362 || !dxDJysLV5r4.OoooO0()) {
            if (i7 != 0) {
                oooO0O0 = OyIbF7L6XB.o0000OO0;
            }
            if (i8 != 0) {
                function1 = AnimatedContentKt$AnimatedContent$1.INSTANCE;
            }
            if (i9 != 0) {
                dxDJysLV5r3 = C1079HISPj7KHQ7.OooO0o();
            }
            dxDJysLV5r = dxDJysLV5r4;
            i3 = i6;
            HISPj7KHQ7.HISPj7KHQ7(BsUTWEAMAI.OooO0o0(obj, "AnimatedContent", dxDJysLV5r4, (i2 & 8) | 48 | (i2 & 14), 0), oooO0O0, function1, dxDJysLV5r3, (Function1) null, function4, dxDJysLV5r4, (i2 & 8176) | ((i2 << 3) & 458752), 8);
            dxDJysLV5r2 = dxDJysLV5r3;
        } else {
            dxDJysLV5r4.o0OoOo0();
            dxDJysLV5r2 = dxDJysLV5r3;
            dxDJysLV5r = dxDJysLV5r4;
            i3 = i6;
        }
        Function1 function12 = function1;
        OooO0O0 oooO0O02 = oooO0O0;
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new AnimatedContentKt$AnimatedContent$2(obj, oooO0O02, function12, dxDJysLV5r2, function4, i5, i3));
        }
    }
}
