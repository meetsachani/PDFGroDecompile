package androidx.compose.foundation.lazy.grid;

import androidx.compose.ui.semantics.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.C1296Wja3o2vx62;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.o0000o0.R7N8DF4OVS;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazySemanticsKt$lazyGridSemantics$1$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ R7N8DF4OVS $accessibilityScrollState;
    final /* synthetic */ C1296Wja3o2vx62 $collectionInfo;
    final /* synthetic */ Function1<Object, Integer> $indexForKeyMapping;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ Function2<Float, Float, Boolean> $scrollByAction;
    final /* synthetic */ Function1<Integer, Boolean> $scrollToIndexAction;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazySemanticsKt$lazyGridSemantics$1$1(Function1<Object, Integer> function1, boolean z, R7N8DF4OVS r7n8df4ovs, Function2<? super Float, ? super Float, Boolean> function2, Function1<? super Integer, Boolean> function12, C1296Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.$indexForKeyMapping = function1;
        this.$isVertical = z;
        this.$accessibilityScrollState = r7n8df4ovs;
        this.$scrollByAction = function2;
        this.$scrollToIndexAction = function12;
        this.$collectionInfo = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        Function1<Object, Integer> function1 = this.$indexForKeyMapping;
        KProperty[] kPropertyArr = OooO0OO.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(function1, "mapping");
        ((cWbN6pumKk) oooO0Oo).OooO0Oo(BsUTWEAMAI.OooO0O0(), function1);
        if (this.$isVertical) {
            OooO0OO.OooOOO(oooO0Oo, this.$accessibilityScrollState);
        } else {
            OooO0OO.OooO0Oo(oooO0Oo, this.$accessibilityScrollState);
        }
        Function2<Float, Float, Boolean> function2 = this.$scrollByAction;
        if (function2 != null) {
            OooO0OO.cWbN6pumKk(oooO0Oo, function2);
        }
        Function1<Integer, Boolean> function12 = this.$scrollToIndexAction;
        if (function12 != null) {
            OooO0OO.SJowARcXwM(oooO0Oo, function12);
        }
        OooO0OO.OyIbF7L6XB(oooO0Oo, this.$collectionInfo);
    }
}
