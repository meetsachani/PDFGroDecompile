package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.platform.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.o0000OOo.C1208OooOo0O;
import oOOO0O0O.o0000Oo0.C1222OooO0oO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidViewHolder$layoutNode$1$3 extends Lambda implements Function1<C1208OooOo0O, Unit> {
    final /* synthetic */ BsUTWEAMAI $layoutNode;
    final /* synthetic */ eyd3OXAZgV $this_run;
    final /* synthetic */ Ref$ObjectRef<View> $viewRemovedOnDetach;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidViewHolder$layoutNode$1$3(eyd3OXAZgV eyd3oxazgv, BsUTWEAMAI bsUTWEAMAI, Ref$ObjectRef<View> ref$ObjectRef) {
        super(1);
        this.$this_run = eyd3oxazgv;
        this.$layoutNode = bsUTWEAMAI;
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
            BsUTWEAMAI bsUTWEAMAI = this.$layoutNode;
            C8255OooO0o0.OooOOO0(eyd3oxazgv2, "view");
            C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
            eyd3oxazgv.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().put(eyd3oxazgv2, bsUTWEAMAI);
            eyd3oxazgv.getAndroidViewsHandler$ui_release().addView(eyd3oxazgv2);
            eyd3oxazgv.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(bsUTWEAMAI, eyd3oxazgv2);
            int i = C1550OoooOo0.HISPj7KHQ7;
            eyd3oxazgv2.setImportantForAccessibility(1);
            C1550OoooOo0.OooO0o0(eyd3oxazgv2, new C1222OooO0oO(bsUTWEAMAI, eyd3oxazgv, eyd3oxazgv));
        }
        T t = this.$viewRemovedOnDetach.element;
        if (t != null) {
            this.$this_run.setView$ui_release((View) t);
        }
    }
}
