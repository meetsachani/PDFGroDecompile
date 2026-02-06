package androidx.fragment.app;

import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final class FragmentViewModelLazyKt$viewModels$6 extends Lambda implements Function0<ViewModelStore> {
    final /* synthetic */ C8218SJowARcXwM $owner$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$viewModels$6(C8218SJowARcXwM sJowARcXwM) {
        super(0);
        this.$owner$delegate = sJowARcXwM;
    }

    public final ViewModelStore invoke() {
        return ((ViewModelStoreOwner) this.$owner$delegate.getValue()).getViewModelStore();
    }
}
