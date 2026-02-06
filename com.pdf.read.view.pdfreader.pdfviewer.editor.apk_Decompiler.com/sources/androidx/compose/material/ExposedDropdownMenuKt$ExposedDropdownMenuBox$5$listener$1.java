package androidx.compose.material;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class ExposedDropdownMenuKt$ExposedDropdownMenuBox$5$listener$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ C1211OooOoO0 $coordinates;
    final /* synthetic */ C3036Oooo0oO $menuHeight$delegate;
    final /* synthetic */ int $verticalMarginInPx;
    final /* synthetic */ View $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuKt$ExposedDropdownMenuBox$5$listener$1(View view, C1211OooOoO0 oooOoO0, int i, C3036Oooo0oO oooo0oO) {
        super(0);
        this.$view = view;
        this.$coordinates = oooOoO0;
        this.$verticalMarginInPx = i;
        this.$menuHeight$delegate = oooo0oO;
    }

    public final void invoke() {
        View rootView = this.$view.getRootView();
        C8255OooO0o0.OooOO0o(rootView, "view.rootView");
        int i = this.$verticalMarginInPx;
        final C3036Oooo0oO oooo0oO = this.$menuHeight$delegate;
        C8275HISPj7KHQ7.OooO0O0(rootView, (C1174OooO0Oo) this.$coordinates.HISPj7KHQ7(), i, new Function1<Integer, Unit>() {
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                oooo0oO.setValue(Integer.valueOf(i));
            }
        });
    }
}
