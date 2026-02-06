package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;

final class AndroidViewHolder$layoutNode$1$4 extends Lambda implements Function1<C1208OooOo0O, Unit> {
    final /* synthetic */ eyd3OXAZgV $this_run;
    final /* synthetic */ Ref$ObjectRef<View> $viewRemovedOnDetach;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$layoutNode$1$4(eyd3OXAZgV eyd3oxazgv, Ref$ObjectRef<View> ref$ObjectRef) {
        super(1);
        this.$this_run = eyd3oxazgv;
        this.$viewRemovedOnDetach = ref$ObjectRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1208OooOo0O) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1208OooOo0O oooOo0O) {
        C8255OooO0o0.OooOOO0(oooOo0O, "owner");
        eyd3OXAZgV eyd3oxazgv = oooOo0O instanceof eyd3OXAZgV ? (eyd3OXAZgV) oooOo0O : null;
        if (eyd3oxazgv != null) {
            eyd3OXAZgV eyd3oxazgv2 = this.$this_run;
            C8255OooO0o0.OooOOO0(eyd3oxazgv2, "view");
            eyd3oxazgv.getAndroidViewsHandler$ui_release().removeView(eyd3oxazgv2);
            C8259OooOO0O.OooO0O0(eyd3oxazgv.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(eyd3oxazgv.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(eyd3oxazgv2));
            int i = C1550OoooOo0.HISPj7KHQ7;
            eyd3oxazgv2.setImportantForAccessibility(0);
        }
        this.$viewRemovedOnDetach.element = this.$this_run.getView();
        this.$this_run.setView$ui_release((View) null);
    }
}
