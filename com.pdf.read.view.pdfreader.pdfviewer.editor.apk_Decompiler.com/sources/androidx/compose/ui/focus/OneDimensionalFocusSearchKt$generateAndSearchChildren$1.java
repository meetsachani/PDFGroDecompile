package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1038OyIbF7L6XB;
import oOOO0O0O.Oooooo0.C1039R7N8DF4OVS;
import oOOO0O0O.o0000OO.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class OneDimensionalFocusSearchKt$generateAndSearchChildren$1 extends Lambda implements Function1<Wja3o2vx62, Boolean> {
    final /* synthetic */ int $direction;
    final /* synthetic */ DxDJysLV5r $focusedItem;
    final /* synthetic */ Function1<DxDJysLV5r, Boolean> $onFound;
    final /* synthetic */ DxDJysLV5r $this_generateAndSearchChildren;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OneDimensionalFocusSearchKt$generateAndSearchChildren$1(DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, int i, Function1<? super DxDJysLV5r, Boolean> function1) {
        super(1);
        this.$this_generateAndSearchChildren = dxDJysLV5r;
        this.$focusedItem = dxDJysLV5r2;
        this.$direction = i;
        this.$onFound = function1;
    }

    public final Boolean invoke(Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$searchBeyondBounds");
        boolean BsUTWEAMAI = SJowARcXwM.BsUTWEAMAI(this.$this_generateAndSearchChildren, this.$focusedItem, this.$direction, this.$onFound);
        Boolean valueOf = Boolean.valueOf(BsUTWEAMAI);
        if (BsUTWEAMAI) {
            return valueOf;
        }
        C1038OyIbF7L6XB oyIbF7L6XB = (C1038OyIbF7L6XB) wja3o2vx62;
        if (!oyIbF7L6XB.HISPj7KHQ7.R7N8DF4OVS((C1039R7N8DF4OVS) oyIbF7L6XB.Wja3o2vx62.element, oyIbF7L6XB.eyd3OXAZgV)) {
            return valueOf;
        }
        return null;
    }
}
