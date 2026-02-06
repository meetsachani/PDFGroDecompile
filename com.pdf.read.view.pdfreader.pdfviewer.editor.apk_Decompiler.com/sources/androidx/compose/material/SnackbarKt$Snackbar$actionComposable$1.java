package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o0000oOo.C1338OooO00o;
import oOOO0O0O.o0000oOo.C1342OooO0o;
import oOOO0O0O.o0000oOo.C1345OooO0oo;
import oOOO0O0O.o000O0o.SJowARcXwM;
import oOOO0O0O.o000O0o.cWbN6pumKk;
import oOOO0O0O.o00Ooo.C2545OooO0OO;
import oOOO0O0O.o00Ooo.C2553OooOO0o;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00Ooo.C2596OooooO0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o0O0O00.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SnackbarKt$Snackbar$actionComposable$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ long $actionColor;
    final /* synthetic */ String $actionLabel;
    final /* synthetic */ C2594Ooooo00 $snackbarData;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarKt$Snackbar$actionComposable$1(long j, int i, C2594Ooooo00 ooooo00, String str) {
        super(2);
        this.$actionColor = j;
        this.$$dirty = i;
        this.$snackbarData = ooooo00;
        this.$actionLabel = str;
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
        int i2 = C2545OooO0OO.HISPj7KHQ7;
        C2553OooOO0o cWbN6pumKk = C2545OooO0OO.cWbN6pumKk(this.$actionColor, cwbn6pumkk, 5);
        final C2594Ooooo00 ooooo00 = this.$snackbarData;
        AnonymousClass1 r2 = new Function0<Unit>() {
            public final void invoke() {
                ((C2596OooooO0) ooooo00).BsUTWEAMAI();
            }
        };
        final String str = this.$actionLabel;
        DxDJysLV5r.SJowARcXwM(r2, cWbN6pumKk, HISPj7KHQ7.Wja3o2vx62(cwbn6pumkk, -929149933, new Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                invoke((C0974OooOoo) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(C0974OooOoo oooOoo, C3061cWbN6pumKk cwbn6pumkk, int i) {
                C8255OooO0o0.OooOOO0(oooOoo, "$this$TextButton");
                if ((i & 81) == 16) {
                    DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
                    if (dxDJysLV5r.OoooO0()) {
                        dxDJysLV5r.o0OoOo0();
                        return;
                    }
                }
                C0341Ooooo00.eyd3OXAZgV(str, (OooO0O0) null, 0, 0, (C1342OooO0o) null, (C1345OooO0oo) null, (C1338OooO00o) null, 0, (SJowARcXwM) null, (cWbN6pumKk) null, 0, 0, false, 0, (Function1) null, (OooOOO) null, cwbn6pumkk, 0, 0, 65534);
            }
        }), cwbn6pumkk, 805306368, 382);
    }
}
