package androidx.compose.ui.platform;

import android.graphics.Matrix;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000Oo0.C1240Oooo00O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class RenderNodeLayer$Companion$getMatrix$1 extends Lambda implements Function2<C1240Oooo00O, Matrix, Unit> {
    public static final RenderNodeLayer$Companion$getMatrix$1 INSTANCE = new RenderNodeLayer$Companion$getMatrix$1();

    public RenderNodeLayer$Companion$getMatrix$1() {
        super(2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C1240Oooo00O) obj, (Matrix) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(C1240Oooo00O oooo00O, Matrix matrix) {
        C8255OooO0o0.OooOOO0(oooo00O, "rn");
        C8255OooO0o0.OooOOO0(matrix, "matrix");
        oooo00O.OooOO0(matrix);
    }
}
