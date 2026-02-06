package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.cWbN6pumKk;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SizeKt$createWrapContentSizeModifier$1 extends Lambda implements Function2<C1488OyIbF7L6XB, LayoutDirection, C1492cWbN6pumKk> {
    final /* synthetic */ DxDJysLV5r $align;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SizeKt$createWrapContentSizeModifier$1(DxDJysLV5r dxDJysLV5r) {
        super(2);
        this.$align = dxDJysLV5r;
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C1492cWbN6pumKk(m92invoke5SAbXVA(((C1488OyIbF7L6XB) obj).DxDJysLV5r(), (LayoutDirection) obj2));
    }

    /* renamed from: invoke-5SAbXVA  reason: not valid java name */
    public final long m92invoke5SAbXVA(long j, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return ((cWbN6pumKk) this.$align).HISPj7KHQ7(C1488OyIbF7L6XB.Zero, j, layoutDirection);
    }
}
