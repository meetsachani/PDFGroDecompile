package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.internal.ViewModelProviders;
import com.ironsource.d9;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ViewModelProviderImpl {
    private final CreationExtras extras;
    private final ViewModelProvider.Factory factory;
    private final ViewModelStore store;

    public ViewModelProviderImpl(ViewModelStore viewModelStore, ViewModelProvider.Factory factory2, CreationExtras creationExtras) {
        C8255OooO0o0.OooOOO0(viewModelStore, d9.h.U);
        C8255OooO0o0.OooOOO0(factory2, "factory");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
        this.store = viewModelStore;
        this.factory = factory2;
        this.extras = creationExtras;
    }

    public static /* synthetic */ ViewModel getViewModel$lifecycle_viewmodel_release$default(ViewModelProviderImpl viewModelProviderImpl, KClass kClass, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = ViewModelProviders.INSTANCE.getDefaultKey$lifecycle_viewmodel_release(kClass);
        }
        return viewModelProviderImpl.getViewModel$lifecycle_viewmodel_release(kClass, str);
    }

    public final <T extends ViewModel> T getViewModel$lifecycle_viewmodel_release(KClass<T> kClass, String str) {
        C8255OooO0o0.OooOOO0(kClass, "modelClass");
        C8255OooO0o0.OooOOO0(str, "key");
        T t = this.store.get(str);
        if (kClass.isInstance(t)) {
            ViewModelProvider.Factory factory2 = this.factory;
            if (factory2 instanceof ViewModelProvider.OnRequeryFactory) {
                C8255OooO0o0.OooOO0(t);
                ((ViewModelProvider.OnRequeryFactory) factory2).onRequery(t);
            }
            C8255OooO0o0.OooOO0O(t, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
            return t;
        }
        MutableCreationExtras mutableCreationExtras = new MutableCreationExtras(this.extras);
        mutableCreationExtras.set(ViewModelProviders.ViewModelKey.INSTANCE, str);
        T createViewModel = ViewModelProviderImpl_androidKt.createViewModel(this.factory, kClass, mutableCreationExtras);
        this.store.put(str, createViewModel);
        return createViewModel;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ViewModelProviderImpl(ViewModelStoreOwner viewModelStoreOwner, ViewModelProvider.Factory factory2, CreationExtras creationExtras) {
        this(viewModelStoreOwner.getViewModelStore(), factory2, creationExtras);
        C8255OooO0o0.OooOOO0(viewModelStoreOwner, "owner");
        C8255OooO0o0.OooOOO0(factory2, "factory");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
    }
}
