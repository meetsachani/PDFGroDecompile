package coil.compose;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0ooOO.C3467BsUTWEAMAI;
import oOOO0O0O.o0ooOO.C3468DxDJysLV5r;
import oOOO0O0O.o0ooOO.C3469HISPj7KHQ7;
import oOOO0O0O.o0ooOO.C3473Wja3o2vx62;
import oOOO0O0O.o0ooOO.C3475eyd3OXAZgV;
import oOOO0O0O.o0ooOO.OooO00o;
import oOOO0O0O.o0ooOO.OooO0O0;

final class SubcomposeAsyncImageKt$contentOf$1 extends Lambda implements Function3<OooO0O0, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function4<OooO0O0, C3473Wja3o2vx62, C3061cWbN6pumKk, Integer, Unit> $error;
    final /* synthetic */ Function4<OooO0O0, C3475eyd3OXAZgV, C3061cWbN6pumKk, Integer, Unit> $loading;
    final /* synthetic */ Function4<OooO0O0, C3468DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> $success;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubcomposeAsyncImageKt$contentOf$1(Function4<? super OooO0O0, ? super C3475eyd3OXAZgV, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, Function4<? super OooO0O0, ? super C3468DxDJysLV5r, ? super C3061cWbN6pumKk, ? super Integer, Unit> function42, Function4<? super OooO0O0, ? super C3473Wja3o2vx62, ? super C3061cWbN6pumKk, ? super Integer, Unit> function43) {
        super(3);
        this.$loading = function4;
        this.$success = function42;
        this.$error = function43;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((OooO0O0) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        if ((i & 14) == 0) {
            i2 = (((DxDJysLV5r) cwbn6pumkk).OooO0oO(oooO0O0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 91) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        OooO00o oooO00o = (OooO00o) oooO0O0;
        C3467BsUTWEAMAI OooO0o = oooO00o.cWbN6pumKk().OooO0o();
        boolean z = true;
        if (OooO0o instanceof C3475eyd3OXAZgV) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r2.o0ooOO0(-418307549);
            Function4<OooO0O0, C3475eyd3OXAZgV, C3061cWbN6pumKk, Integer, Unit> function4 = this.$loading;
            if (function4 != null) {
                function4.invoke(oooO00o, OooO0o, dxDJysLV5r2, Integer.valueOf((i2 & 14) | 64));
                Unit unit = Unit.INSTANCE;
                z = false;
            }
            dxDJysLV5r2.OooOo(false);
        } else if (OooO0o instanceof C3468DxDJysLV5r) {
            DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r3.o0ooOO0(-418307455);
            Function4<OooO0O0, C3468DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> function42 = this.$success;
            if (function42 != null) {
                function42.invoke(oooO00o, OooO0o, dxDJysLV5r3, Integer.valueOf((i2 & 14) | 64));
                Unit unit2 = Unit.INSTANCE;
                z = false;
            }
            dxDJysLV5r3.OooOo(false);
        } else if (OooO0o instanceof C3473Wja3o2vx62) {
            DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r4.o0ooOO0(-418307363);
            Function4<OooO0O0, C3473Wja3o2vx62, C3061cWbN6pumKk, Integer, Unit> function43 = this.$error;
            if (function43 != null) {
                function43.invoke(oooO00o, OooO0o, dxDJysLV5r4, Integer.valueOf((i2 & 14) | 64));
                Unit unit3 = Unit.INSTANCE;
                z = false;
            }
            dxDJysLV5r4.OooOo(false);
        } else if (OooO0o instanceof C3469HISPj7KHQ7) {
            DxDJysLV5r dxDJysLV5r5 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r5.o0ooOO0(-418307275);
            dxDJysLV5r5.OooOo(false);
        } else {
            DxDJysLV5r dxDJysLV5r6 = (DxDJysLV5r) cwbn6pumkk;
            dxDJysLV5r6.o0ooOO0(-418307215);
            dxDJysLV5r6.OooOo(false);
        }
        if (z) {
            Wja3o2vx62.cWbN6pumKk(oooO00o, (oOOO0O0O.o000000o.OooO0O0) null, (HISPj7KHQ7) null, (String) null, (oOOO0O0O.o000000o.DxDJysLV5r) null, (R7N8DF4OVS) null, 0.0f, (C1093OooOO0o) null, cwbn6pumkk, i2 & 14, 127);
        }
    }
}
