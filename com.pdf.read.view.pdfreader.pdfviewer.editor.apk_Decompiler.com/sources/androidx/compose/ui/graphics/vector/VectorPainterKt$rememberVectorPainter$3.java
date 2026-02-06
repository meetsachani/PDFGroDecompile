package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.DxDJysLV5r;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000oo.C1137BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class VectorPainterKt$rememberVectorPainter$3 extends Lambda implements Function4<Float, Float, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ C1137BsUTWEAMAI $image;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VectorPainterKt$rememberVectorPainter$3(C1137BsUTWEAMAI bsUTWEAMAI) {
        super(4);
        this.$image = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue(), (C3061cWbN6pumKk) obj3, ((Number) obj4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f, float f2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        eyd3OXAZgV.eyd3OXAZgV(this.$image.BsUTWEAMAI(), (Map) null, cwbn6pumkk, 0, 2);
    }
}
