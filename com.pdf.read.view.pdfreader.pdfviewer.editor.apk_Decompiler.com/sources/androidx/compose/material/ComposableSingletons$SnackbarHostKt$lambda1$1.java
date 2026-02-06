package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.material.ComposableSingletons$SnackbarHostKt$lambda-1$1  reason: invalid class name */
final class ComposableSingletons$SnackbarHostKt$lambda1$1 extends Lambda implements Function3<C2594Ooooo00, C3061cWbN6pumKk, Integer, Unit> {
    public static final ComposableSingletons$SnackbarHostKt$lambda1$1 INSTANCE = new ComposableSingletons$SnackbarHostKt$lambda1$1();

    public ComposableSingletons$SnackbarHostKt$lambda1$1() {
        super(3);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C2594Ooooo00) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C2594Ooooo00 ooooo00, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C2594Ooooo00 ooooo002 = ooooo00;
        C8255OooO0o0.OooOOO0(ooooo00, "it");
        if ((i & 14) == 0) {
            i2 = i | (((DxDJysLV5r) cwbn6pumkk).OooO0oO(ooooo00) ? 4 : 2);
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
        C0327Oooo0o.Wja3o2vx62(ooooo00, (OooO0O0) null, false, (C1113Oooo0o) null, 0, 0, 0, 0.0f, cwbn6pumkk, i2 & 14, 254);
    }
}
