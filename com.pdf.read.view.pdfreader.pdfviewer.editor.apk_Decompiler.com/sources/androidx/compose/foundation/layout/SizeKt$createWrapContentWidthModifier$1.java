package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.BsUTWEAMAI;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class SizeKt$createWrapContentWidthModifier$1 extends Lambda implements Function2<C1488OyIbF7L6XB, LayoutDirection, C1492cWbN6pumKk> {
    final /* synthetic */ C1080Wja3o2vx62 $align;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SizeKt$createWrapContentWidthModifier$1(C1080Wja3o2vx62 wja3o2vx62) {
        super(2);
        this.$align = wja3o2vx62;
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C1492cWbN6pumKk(m93invoke5SAbXVA(((C1488OyIbF7L6XB) obj).DxDJysLV5r(), (LayoutDirection) obj2));
    }

    /* renamed from: invoke-5SAbXVA  reason: not valid java name */
    public final long m93invoke5SAbXVA(long j, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        return Wja3o2vx62.HISPj7KHQ7(((BsUTWEAMAI) this.$align).HISPj7KHQ7(0, (int) (j >> 32), layoutDirection), 0);
    }
}
