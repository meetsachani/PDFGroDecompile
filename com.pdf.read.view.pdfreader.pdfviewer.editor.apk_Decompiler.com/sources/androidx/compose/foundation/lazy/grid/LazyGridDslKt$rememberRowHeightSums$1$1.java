package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.Oooooo.C1013Wja3o2vx62;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyGridDslKt$rememberRowHeightSums$1$1 extends Lambda implements Function2<C1491Wja3o2vx62, C1483HISPj7KHQ7, List<Integer>> {
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C1013Wja3o2vx62 $rows;
    final /* synthetic */ C0950OooO0OO $verticalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$rememberRowHeightSums$1$1(C0971OooOoO oooOoO, C1013Wja3o2vx62 wja3o2vx62, C0950OooO0OO oooO0OO) {
        super(2);
        this.$contentPadding = oooOoO;
        this.$verticalArrangement = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m100invoke0kLqBqw((C1491Wja3o2vx62) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final List<Integer> m100invoke0kLqBqw(C1491Wja3o2vx62 wja3o2vx62, long j) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$null");
        if (C1483HISPj7KHQ7.SJowARcXwM(j) != Integer.MAX_VALUE) {
            float DxDJysLV5r = ((C0973OooOoOO) this.$contentPadding).DxDJysLV5r();
            C1483HISPj7KHQ7.SJowARcXwM(j);
            wja3o2vx62.OooOo00(((C0973OooOoOO) this.$contentPadding).HISPj7KHQ7() + DxDJysLV5r);
            wja3o2vx62.OooOo00(this.$verticalArrangement.HISPj7KHQ7());
            throw null;
        }
        throw new IllegalArgumentException("LazyHorizontalGrid's height should be bound by parent.".toString());
    }
}
