package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.R7N8DF4OVS;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class Arrangement$Absolute$spacedBy$2 extends Lambda implements Function2<Integer, LayoutDirection, Integer> {
    final /* synthetic */ eyd3OXAZgV $alignment;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Arrangement$Absolute$spacedBy$2(eyd3OXAZgV eyd3oxazgv) {
        super(2);
        this.$alignment = eyd3oxazgv;
    }

    public final Integer invoke(int i, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "<anonymous parameter 1>");
        return Integer.valueOf(((R7N8DF4OVS) this.$alignment).HISPj7KHQ7(0, i));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (LayoutDirection) obj2);
    }
}
