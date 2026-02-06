package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.o00Ooo00.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController INSTANCE = new LegacySavedStateHandleController();
    public static final String TAG_SAVED_STATE_HANDLE_CONTROLLER = "androidx.lifecycle.savedstate.vm.tag";

    public static final class OnRecreation implements eyd3OXAZgV {
        public void onRecreated(SJowARcXwM sJowARcXwM) {
            C8255OooO0o0.OooOOO0(sJowARcXwM, "owner");
            if (sJowARcXwM instanceof ViewModelStoreOwner) {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) sJowARcXwM).getViewModelStore();
                R7N8DF4OVS savedStateRegistry = sJowARcXwM.getSavedStateRegistry();
                for (String str : viewModelStore.keys()) {
                    ViewModel viewModel = viewModelStore.get(str);
                    C8255OooO0o0.OooOO0(viewModel);
                    LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, savedStateRegistry, sJowARcXwM.getLifecycle());
                }
                if (!viewModelStore.keys().isEmpty()) {
                    savedStateRegistry.SJowARcXwM();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
        }
    }

    private LegacySavedStateHandleController() {
    }

    public static final void attachHandleIfNeeded(ViewModel viewModel, R7N8DF4OVS r7n8df4ovs, Lifecycle lifecycle) {
        C8255OooO0o0.OooOOO0(viewModel, "viewModel");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "registry");
        C8255OooO0o0.OooOOO0(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) viewModel.getCloseable(TAG_SAVED_STATE_HANDLE_CONTROLLER);
        if (savedStateHandleController != null && !savedStateHandleController.isAttached()) {
            savedStateHandleController.attachToLifecycle(r7n8df4ovs, lifecycle);
            INSTANCE.tryToAddRecreator(r7n8df4ovs, lifecycle);
        }
    }

    public static final SavedStateHandleController create(R7N8DF4OVS r7n8df4ovs, Lifecycle lifecycle, String str, Bundle bundle) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "registry");
        C8255OooO0o0.OooOOO0(lifecycle, "lifecycle");
        C8255OooO0o0.OooOO0(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, SavedStateHandle.Companion.createHandle(r7n8df4ovs.Wja3o2vx62(str), bundle));
        savedStateHandleController.attachToLifecycle(r7n8df4ovs, lifecycle);
        INSTANCE.tryToAddRecreator(r7n8df4ovs, lifecycle);
        return savedStateHandleController;
    }

    private final void tryToAddRecreator(R7N8DF4OVS r7n8df4ovs, Lifecycle lifecycle) {
        Lifecycle.State currentState = lifecycle.getCurrentState();
        if (currentState == Lifecycle.State.INITIALIZED || currentState.isAtLeast(Lifecycle.State.STARTED)) {
            r7n8df4ovs.SJowARcXwM();
        } else {
            lifecycle.addObserver(new LegacySavedStateHandleController$tryToAddRecreator$1(lifecycle, r7n8df4ovs));
        }
    }
}
