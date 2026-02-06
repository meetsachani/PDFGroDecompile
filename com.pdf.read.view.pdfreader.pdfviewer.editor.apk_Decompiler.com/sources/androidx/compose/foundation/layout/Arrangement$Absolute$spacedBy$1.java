package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.BsUTWEAMAI;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class Arrangement$Absolute$spacedBy$1 extends Lambda implements Function2<Integer, LayoutDirection, Integer> {
    final /* synthetic */ C1080Wja3o2vx62 $alignment;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Arrangement$Absolute$spacedBy$1(C1080Wja3o2vx62 wja3o2vx62) {
        super(2);
        this.$alignment = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), (LayoutDirection) obj2);
    }

    public final Integer invoke(int i, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return Integer.valueOf(((BsUTWEAMAI) this.$alignment).HISPj7KHQ7(0, i, layoutDirection));
    }
}
