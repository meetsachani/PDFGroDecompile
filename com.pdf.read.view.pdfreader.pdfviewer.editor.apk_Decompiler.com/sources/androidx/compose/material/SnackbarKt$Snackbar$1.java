package androidx.compose.material;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o00Ooo.C2613o00o0O;
import oOOO0O0O.o00oO0o.C3046OoooOoO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

final class SnackbarKt$Snackbar$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $action;
    final /* synthetic */ boolean $actionOnNewLine;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarKt$Snackbar$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, int i, boolean z) {
        super(2);
        this.$action = function2;
        this.$content = function22;
        this.$$dirty = i;
        this.$actionOnNewLine = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$action;
        final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = this.$content;
        final int i2 = this.$$dirty;
        final boolean z = this.$actionOnNewLine;
        BsUTWEAMAI.Wja3o2vx62(new C3046OoooOoO[]{OooOO0.HISPj7KHQ7().eyd3OXAZgV(Float.valueOf(C8259OooOO0O.OooOooO(cwbn6pumkk)))}, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 1939362236, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
                if ((i & 11) == 2) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                OooOOO Wja3o2vx62 = ((C2613o00o0O) ((DxDJysLV5r) cwbn6pumkk).OooOOOO(C0345OooooOo.Wja3o2vx62())).Wja3o2vx62();
                final Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function2;
                final Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function22;
                final int i2 = i2;
                final boolean z = z;
                C0341Ooooo00.HISPj7KHQ7(Wja3o2vx62, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, 225114541, new Function2<C3061cWbN6pumKk, Integer, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
                        if ((i & 11) == 2) {
                            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                            if (dxDJysLV5r.OoooO0()) {
                                dxDJysLV5r.o0OoOo0();
                                return;
                            }
                        }
                        if (function2 == null) {
                            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
                            dxDJysLV5r2.o0ooOO0(59708346);
                            C0327Oooo0o.BsUTWEAMAI(function22, dxDJysLV5r2, (i2 >> 21) & 14);
                            dxDJysLV5r2.OooOo(false);
                        } else if (z) {
                            DxDJysLV5r dxDJysLV5r3 = (DxDJysLV5r) cwbn6pumkk;
                            dxDJysLV5r3.o0ooOO0(59708411);
                            Function2<C3061cWbN6pumKk, Integer, Unit> function2 = function22;
                            Function2<C3061cWbN6pumKk, Integer, Unit> function22 = function2;
                            int i2 = i2;
                            C0327Oooo0o.eyd3OXAZgV(function2, function22, dxDJysLV5r3, (i2 & 112) | ((i2 >> 21) & 14));
                            dxDJysLV5r3.OooOo(false);
                        } else {
                            DxDJysLV5r dxDJysLV5r4 = (DxDJysLV5r) cwbn6pumkk;
                            dxDJysLV5r4.o0ooOO0(59708478);
                            Function2<C3061cWbN6pumKk, Integer, Unit> function23 = function22;
                            Function2<C3061cWbN6pumKk, Integer, Unit> function24 = function2;
                            int i3 = i2;
                            C0327Oooo0o.DxDJysLV5r(function23, function24, dxDJysLV5r4, (i3 & 112) | ((i3 >> 21) & 14));
                            dxDJysLV5r4.OooOo(false);
                        }
                    }
                }), cwbn6pumkk, 48);
            }
        }), cwbn6pumkk, 56);
    }
}
