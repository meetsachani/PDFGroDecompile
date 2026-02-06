package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TabRowKt$ScrollableTabRow$1 extends Lambda implements Function3<List<? extends C2614o0OoOo0>, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $selectedTabIndex;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TabRowKt$ScrollableTabRow$1(int i) {
        super(3);
        this.$selectedTabIndex = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((List<C2614o0OoOo0>) (List) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<C2614o0OoOo0> list, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(list, "tabPositions");
        C0335OoooOO0.HISPj7KHQ7.Wja3o2vx62(0.0f, 3072, 6, 0, C0335OoooOO0.BsUTWEAMAI(list.get(this.$selectedTabIndex)), cwbn6pumkk);
    }
}
