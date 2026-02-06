package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.internal.ViewModelProviders;
import androidx.lifecycle.viewmodel.internal.ViewModelProviders_jvmKt;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

@ViewModelFactoryDsl
public final class InitializerViewModelFactoryBuilder {
    private final Map<KClass<?>, ViewModelInitializer<?>> initializers = new LinkedHashMap();

    public final <T extends ViewModel> void addInitializer(KClass<T> kClass, Function1<? super CreationExtras, ? extends T> function1) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        C8255OooO0o0.OooOOO0(function1, "initializer");
        if (!this.initializers.containsKey(kClass)) {
            this.initializers.put(kClass, new ViewModelInitializer(kClass, function1));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + ViewModelProviders_jvmKt.getCanonicalName(kClass) + '.').toString());
    }

    public final ViewModelProvider.Factory build() {
        return ViewModelProviders.INSTANCE.createInitializerFactory$lifecycle_viewmodel_release((Collection<? extends ViewModelInitializer<?>>) this.initializers.values());
    }
}
