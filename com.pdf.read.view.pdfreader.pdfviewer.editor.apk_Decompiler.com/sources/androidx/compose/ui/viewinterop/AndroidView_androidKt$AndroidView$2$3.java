package androidx.compose.ui.viewinterop;

import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OOo.C1211OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AndroidView_androidKt$AndroidView$2$3 extends Lambda implements Function2<BsUTWEAMAI, LifecycleOwner, Unit> {
    final /* synthetic */ C1211OooOoO0 $viewFactoryHolderRef;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AndroidView_androidKt$AndroidView$2$3(C1211OooOoO0 oooOoO0) {
        super(2);
        this.$viewFactoryHolderRef = oooOoO0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((BsUTWEAMAI) obj, (LifecycleOwner) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(BsUTWEAMAI bsUTWEAMAI, LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$set");
        C8255OooO0o0.OooOOO0(lifecycleOwner, "it");
        Object HISPj7KHQ7 = this.$viewFactoryHolderRef.HISPj7KHQ7();
        C8255OooO0o0.OooOO0(HISPj7KHQ7);
        ((ViewFactoryHolder) HISPj7KHQ7).setLifecycleOwner(lifecycleOwner);
    }
}
