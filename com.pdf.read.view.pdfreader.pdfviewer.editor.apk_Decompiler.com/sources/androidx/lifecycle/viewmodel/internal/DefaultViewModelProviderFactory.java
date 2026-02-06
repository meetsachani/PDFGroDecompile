package androidx.lifecycle.viewmodel.internal;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.reflect.KClass;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DefaultViewModelProviderFactory implements ViewModelProvider.Factory {
    public static final DefaultViewModelProviderFactory INSTANCE = new DefaultViewModelProviderFactory();

    private DefaultViewModelProviderFactory() {
    }

    public <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
        C8255OooO0o0.OooOOO0(kClass, "modelClass");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
        return JvmViewModelProviders.INSTANCE.createViewModel(OooO0O0.OooOO0o(kClass));
    }
}
