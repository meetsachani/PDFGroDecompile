package androidx.lifecycle;

import android.os.Bundle;
import java.util.Map;
import kotlin.HISPj7KHQ7;
import oOOO0O0O.o00Ooo00.BsUTWEAMAI;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SavedStateHandlesProvider implements BsUTWEAMAI {
    private boolean restored;
    private Bundle restoredState;
    private final R7N8DF4OVS savedStateRegistry;
    private final C8218SJowARcXwM viewModel$delegate;

    public SavedStateHandlesProvider(R7N8DF4OVS r7n8df4ovs, ViewModelStoreOwner viewModelStoreOwner) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "savedStateRegistry");
        C8255OooO0o0.OooOOO0(viewModelStoreOwner, "viewModelStoreOwner");
        this.savedStateRegistry = r7n8df4ovs;
        this.viewModel$delegate = HISPj7KHQ7.Wja3o2vx62(new SavedStateHandlesProvider$viewModel$2(viewModelStoreOwner));
    }

    private final SavedStateHandlesVM getViewModel() {
        return (SavedStateHandlesVM) this.viewModel$delegate.getValue();
    }

    public final Bundle consumeRestoredStateForKey(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        performRestore();
        Bundle bundle = this.restoredState;
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.restoredState;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.restoredState;
        if (bundle4 != null && bundle4.isEmpty()) {
            this.restoredState = null;
        }
        return bundle2;
    }

    public final void performRestore() {
        if (!this.restored) {
            Bundle Wja3o2vx62 = this.savedStateRegistry.Wja3o2vx62("androidx.lifecycle.internal.SavedStateHandlesProvider");
            Bundle bundle = new Bundle();
            Bundle bundle2 = this.restoredState;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            if (Wja3o2vx62 != null) {
                bundle.putAll(Wja3o2vx62);
            }
            this.restoredState = bundle;
            this.restored = true;
            getViewModel();
        }
    }

    public Bundle saveState() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.restoredState;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry next : getViewModel().getHandles().entrySet()) {
            String str = (String) next.getKey();
            Bundle saveState = ((SavedStateHandle) next.getValue()).savedStateProvider().saveState();
            if (!C8255OooO0o0.OooO0o(saveState, Bundle.EMPTY)) {
                bundle.putBundle(str, saveState);
            }
        }
        this.restored = false;
        return bundle;
    }
}
