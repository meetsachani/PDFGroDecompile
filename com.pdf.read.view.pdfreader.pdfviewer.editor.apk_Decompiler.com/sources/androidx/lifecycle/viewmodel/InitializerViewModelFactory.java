package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.internal.ViewModelProviders;
import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;

public final class InitializerViewModelFactory implements ViewModelProvider.Factory {
    private final ViewModelInitializer<?>[] initializers;

    public InitializerViewModelFactory(ViewModelInitializer<?>... viewModelInitializerArr) {
        C8255OooO0o0.OooOOO0(viewModelInitializerArr, "initializers");
        this.initializers = viewModelInitializerArr;
    }

    public <VM extends ViewModel> VM create(Class<VM> cls, CreationExtras creationExtras) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
        ViewModelProviders viewModelProviders = ViewModelProviders.INSTANCE;
        C8267cWbN6pumKk Wja3o2vx62 = C8256OooO0oO.Wja3o2vx62(cls);
        ViewModelInitializer<?>[] viewModelInitializerArr = this.initializers;
        return viewModelProviders.createViewModelFromInitializers$lifecycle_viewmodel_release(Wja3o2vx62, creationExtras, (ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length));
    }
}
