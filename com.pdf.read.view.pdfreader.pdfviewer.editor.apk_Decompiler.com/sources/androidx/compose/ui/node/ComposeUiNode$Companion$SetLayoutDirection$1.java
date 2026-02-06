package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1197HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ComposeUiNode$Companion$SetLayoutDirection$1 extends Lambda implements Function2<C1197HISPj7KHQ7, LayoutDirection, Unit> {
    public static final ComposeUiNode$Companion$SetLayoutDirection$1 INSTANCE = new ComposeUiNode$Companion$SetLayoutDirection$1();

    public ComposeUiNode$Companion$SetLayoutDirection$1() {
        super(2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C1197HISPj7KHQ7) obj, (LayoutDirection) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(C1197HISPj7KHQ7 hISPj7KHQ7, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$null");
        C8255OooO0o0.OooOOO0(layoutDirection, "it");
        ((BsUTWEAMAI) hISPj7KHQ7).o000000O(layoutDirection);
    }
}
