package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class AbstractSavedStateViewModelFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
    private Bundle defaultArgs;
    private Lifecycle lifecycle;
    private R7N8DF4OVS savedStateRegistry;

    public AbstractSavedStateViewModelFactory() {
    }

    public <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
        String str = (String) creationExtras.get(ViewModelProvider.NewInstanceFactory.VIEW_MODEL_KEY);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        } else if (this.savedStateRegistry != null) {
            return create(str, cls);
        } else {
            return create(str, cls, SavedStateHandleSupport.createSavedStateHandle(creationExtras));
        }
    }

    public abstract <T extends ViewModel> T create(String str, Class<T> cls, SavedStateHandle savedStateHandle);

    public void onRequery(ViewModel viewModel) {
        C8255OooO0o0.OooOOO0(viewModel, "viewModel");
        R7N8DF4OVS r7n8df4ovs = this.savedStateRegistry;
        if (r7n8df4ovs != null) {
            C8255OooO0o0.OooOO0(r7n8df4ovs);
            Lifecycle lifecycle2 = this.lifecycle;
            C8255OooO0o0.OooOO0(lifecycle2);
            LegacySavedStateHandleController.attachHandleIfNeeded(viewModel, r7n8df4ovs, lifecycle2);
        }
    }

    public AbstractSavedStateViewModelFactory(SJowARcXwM sJowARcXwM, Bundle bundle) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "owner");
        this.savedStateRegistry = sJowARcXwM.getSavedStateRegistry();
        this.lifecycle = sJowARcXwM.getLifecycle();
        this.defaultArgs = bundle;
    }

    private final <T extends ViewModel> T create(String str, Class<T> cls) {
        R7N8DF4OVS r7n8df4ovs = this.savedStateRegistry;
        C8255OooO0o0.OooOO0(r7n8df4ovs);
        Lifecycle lifecycle2 = this.lifecycle;
        C8255OooO0o0.OooOO0(lifecycle2);
        SavedStateHandleController create = LegacySavedStateHandleController.create(r7n8df4ovs, lifecycle2, str, this.defaultArgs);
        T create2 = create(str, cls, create.getHandle());
        create2.addCloseable(LegacySavedStateHandleController.TAG_SAVED_STATE_HANDLE_CONTROLLER, create);
        return create2;
    }

    public <T extends ViewModel> T create(Class<T> cls) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        } else if (this.lifecycle != null) {
            return create(canonicalName, cls);
        } else {
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }
}
