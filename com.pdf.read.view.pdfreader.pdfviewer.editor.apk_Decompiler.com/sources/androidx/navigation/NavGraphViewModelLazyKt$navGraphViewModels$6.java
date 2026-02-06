package androidx.navigation;

import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;

public final class NavGraphViewModelLazyKt$navGraphViewModels$6 extends Lambda implements Function0<ViewModelProvider.Factory> {
    final /* synthetic */ C8218SJowARcXwM $backStackEntry$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavGraphViewModelLazyKt$navGraphViewModels$6(C8218SJowARcXwM sJowARcXwM) {
        super(0);
        this.$backStackEntry$delegate = sJowARcXwM;
    }

    public final ViewModelProvider.Factory invoke() {
        return ((eyd3OXAZgV) this.$backStackEntry$delegate.getValue()).getDefaultViewModelProviderFactory();
    }
}
