package androidx.compose.material;

import android.view.View;
import androidx.compose.ui.node.R7N8DF4OVS;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class ExposedDropdownMenuKt$ExposedDropdownMenuBox$1 extends Lambda implements Function1<C1174OooO0Oo, Unit> {
    final /* synthetic */ C1211OooOoO0 $coordinates;
    final /* synthetic */ C3036Oooo0oO $menuHeight$delegate;
    final /* synthetic */ int $verticalMarginInPx;
    final /* synthetic */ View $view;
    final /* synthetic */ C3036Oooo0oO $width$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuKt$ExposedDropdownMenuBox$1(C1211OooOoO0 oooOoO0, View view, int i, C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2) {
        super(1);
        this.$coordinates = oooOoO0;
        this.$view = view;
        this.$verticalMarginInPx = i;
        this.$width$delegate = oooo0oO;
        this.$menuHeight$delegate = oooo0oO2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1174OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1174OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "it");
        this.$width$delegate.setValue(Integer.valueOf((int) (((R7N8DF4OVS) oooO0Oo).OooOO0O() >> 32)));
        this.$coordinates.Wja3o2vx62(oooO0Oo);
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
