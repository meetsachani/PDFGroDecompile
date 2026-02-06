package androidx.navigation;

import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 extends AbstractSavedStateViewModelFactory {
    public final ViewModel create(String str, Class cls, SavedStateHandle savedStateHandle) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(savedStateHandle, "handle");
        return new NavBackStackEntry$SavedStateViewModel(savedStateHandle);
    }
}
