package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.Oooooo.C1013Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

final class LazyGridDslKt$rememberColumnWidthSums$1$1 extends Lambda implements Function2<C1491Wja3o2vx62, C1483HISPj7KHQ7, List<Integer>> {
    final /* synthetic */ C1013Wja3o2vx62 $columns;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$rememberColumnWidthSums$1$1(C0971OooOoO oooOoO, C1013Wja3o2vx62 wja3o2vx62, C0992R7N8DF4OVS r7n8df4ovs) {
        super(2);
        this.$contentPadding = oooOoO;
        this.$horizontalArrangement = r7n8df4ovs;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m99invoke0kLqBqw((C1491Wja3o2vx62) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final List<Integer> m99invoke0kLqBqw(C1491Wja3o2vx62 wja3o2vx62, long j) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$null");
        if (C1483HISPj7KHQ7.OyIbF7L6XB(j) != Integer.MAX_VALUE) {
            C0971OooOoO oooOoO = this.$contentPadding;
            LayoutDirection layoutDirection = LayoutDirection.Ltr;
            float OooOO0 = C8368OooOo0o.OooOO0(oooOoO, layoutDirection);
            C1483HISPj7KHQ7.OyIbF7L6XB(j);
            wja3o2vx62.OooOo00(C8368OooOo0o.OooO(this.$contentPadding, layoutDirection) + OooOO0);
            wja3o2vx62.OooOo00(this.$horizontalArrangement.HISPj7KHQ7());
            throw null;
        }
        throw new IllegalArgumentException("LazyVerticalGrid's width should be bound by parent.".toString());
    }
}
