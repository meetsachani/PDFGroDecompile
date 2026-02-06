package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1 extends Lambda implements Function1<Object, Integer> {
    final /* synthetic */ C1023OooO0Oo $itemProvider;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1(C1023OooO0Oo oooO0Oo) {
        super(1);
        this.$itemProvider = oooO0Oo;
    }

    public final Integer invoke(Object obj) {
        C8255OooO0o0.OooOOO0(obj, "needle");
        LazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1$key$1 lazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1$key$1 = new LazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1$key$1(this.$itemProvider);
        int eyd3OXAZgV = ((DxDJysLV5r) this.$itemProvider).eyd3OXAZgV();
        int i = 0;
        while (true) {
            if (i >= eyd3OXAZgV) {
                i = -1;
                break;
            } else if (C8255OooO0o0.OooO0o(lazySemanticsKt$lazyListSemantics$1$indexForKeyMapping$1$key$1.invoke(Integer.valueOf(i)), obj)) {
                break;
            } else {
                i++;
            }
        }
        return Integer.valueOf(i);
    }
}
