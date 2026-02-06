package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

final class LazyMeasuredLineProvider$childConstraints$1 extends Lambda implements Function2<Integer, Integer, C1483HISPj7KHQ7> {
    final /* synthetic */ int $crossAxisSpacing;
    final /* synthetic */ List<Integer> $slotSizesSums;
    final /* synthetic */ OyIbF7L6XB this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyMeasuredLineProvider$childConstraints$1(List<Integer> list, int i, OyIbF7L6XB oyIbF7L6XB) {
        super(2);
        this.$slotSizesSums = list;
        this.$crossAxisSpacing = i;
        this.this$0 = oyIbF7L6XB;
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C1483HISPj7KHQ7(m106invokeJhjzzOo(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }

    /* renamed from: invoke-JhjzzOo  reason: not valid java name */
    public final long m106invokeJhjzzOo(int i, int i2) {
        int intValue = ((i2 - 1) * this.$crossAxisSpacing) + (this.$slotSizesSums.get((i + i2) - 1).intValue() - (i == 0 ? 0 : this.$slotSizesSums.get(i - 1).intValue()));
        return this.this$0.isVertical ? C8259OooOO0O.OooOoO(intValue) : C8259OooOO0O.OooOoO0(intValue);
    }
}
