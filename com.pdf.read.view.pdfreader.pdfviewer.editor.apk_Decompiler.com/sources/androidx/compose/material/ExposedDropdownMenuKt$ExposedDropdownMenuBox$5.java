package androidx.compose.material;

import android.view.View;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.o00Ooo.C2587OoooO0O;
import oOOO0O0O.o00oO0o.C3018OooOo0;
import oOOO0O0O.o00oO0o.C3019OooOo00;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ExposedDropdownMenuKt$ExposedDropdownMenuBox$5 extends Lambda implements Function1<C3018OooOo0, C3019OooOo00> {
    final /* synthetic */ C1211OooOoO0 $coordinates;
    final /* synthetic */ C3036Oooo0oO $menuHeight$delegate;
    final /* synthetic */ int $verticalMarginInPx;
    final /* synthetic */ View $view;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ExposedDropdownMenuKt$ExposedDropdownMenuBox$5(View view, C1211OooOoO0 oooOoO0, int i, C3036Oooo0oO oooo0oO) {
        super(1);
        this.$view = view;
        this.$coordinates = oooOoO0;
        this.$verticalMarginInPx = i;
        this.$menuHeight$delegate = oooo0oO;
    }

    public final C3019OooOo00 invoke(C3018OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "$this$DisposableEffect");
        View view = this.$view;
        return new HISPj7KHQ7(new C2587OoooO0O(view, new ExposedDropdownMenuKt$ExposedDropdownMenuBox$5$listener$1(view, this.$coordinates, this.$verticalMarginInPx, this.$menuHeight$delegate)), 16);
    }
}
