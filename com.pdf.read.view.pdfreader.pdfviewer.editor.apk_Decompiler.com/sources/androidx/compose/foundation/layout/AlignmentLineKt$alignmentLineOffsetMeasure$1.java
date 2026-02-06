package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000OO.HISPj7KHQ7;
import oOOO0O0O.o0000OO.OooO00o;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AlignmentLineKt$alignmentLineOffsetMeasure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ HISPj7KHQ7 $alignmentLine;
    final /* synthetic */ float $before;
    final /* synthetic */ int $height;
    final /* synthetic */ int $paddingAfter;
    final /* synthetic */ int $paddingBefore;
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ int $width;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AlignmentLineKt$alignmentLineOffsetMeasure$1(HISPj7KHQ7 hISPj7KHQ7, float f, int i, int i2, int i3, C1186OooOoO oooOoO, int i4) {
        super(1);
        this.$alignmentLine = hISPj7KHQ7;
        this.$before = f;
        this.$paddingBefore = i;
        this.$width = i2;
        this.$paddingAfter = i3;
        this.$placeable = oooOoO;
        this.$height = i4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        int i;
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        int i2 = 0;
        if (this.$alignmentLine instanceof OooO00o) {
            i = 0;
        } else if (!C1482DxDJysLV5r.eyd3OXAZgV(this.$before, C1482DxDJysLV5r.Unspecified)) {
            i = this.$paddingBefore;
        } else {
            i = (this.$width - this.$paddingAfter) - this.$placeable.OooOoOO();
        }
        if (this.$alignmentLine instanceof OooO00o) {
            if (!C1482DxDJysLV5r.eyd3OXAZgV(this.$before, C1482DxDJysLV5r.Unspecified)) {
                i2 = this.$paddingBefore;
            } else {
                i2 = (this.$height - this.$paddingAfter) - this.$placeable.OooO0oO();
            }
        }
        C1187OooOoO0.OooO00o(oooOoO0, this.$placeable, i, i2);
    }
}
