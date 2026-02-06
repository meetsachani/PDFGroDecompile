package androidx.navigation;

import android.os.Bundle;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class NavBackStackEntry$savedStateHandle$2 extends Lambda implements Function0<SavedStateHandle> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NavBackStackEntry$savedStateHandle$2(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final SavedStateHandle invoke() {
        if (!this.this$0.savedStateRegistryAttached) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        } else if (this.this$0.getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            eyd3OXAZgV eyd3oxazgv = this.this$0;
            eyd3OXAZgV eyd3oxazgv2 = this.this$0;
            C8255OooO0o0.OooOOO0(eyd3oxazgv2, "owner");
            return ((NavBackStackEntry$SavedStateViewModel) new ViewModelProvider((ViewModelStoreOwner) eyd3oxazgv, (ViewModelProvider.Factory) new AbstractSavedStateViewModelFactory(eyd3oxazgv2, (Bundle) null)).get(NavBackStackEntry$SavedStateViewModel.class)).Wja3o2vx62();
        } else {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's SavedStateHandle after the NavBackStackEntry is destroyed.".toString());
        }
    }
}
