package androidx.lifecycle.viewmodel;

import androidx.lifecycle.ViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

public final class ViewModelInitializer<T extends ViewModel> {
    private final KClass<T> clazz;
    private final Function1<CreationExtras, T> initializer;

    public ViewModelInitializer(KClass<T> kClass, Function1<? super CreationExtras, ? extends T> function1) {
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        C8255OooO0o0.OooOOO0(function1, "initializer");
        this.clazz = kClass;
        this.initializer = function1;
    }

    public final KClass<T> getClazz$lifecycle_viewmodel_release() {
        return this.clazz;
    }

    public final Function1<CreationExtras, T> getInitializer$lifecycle_viewmodel_release() {
        return this.initializer;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ViewModelInitializer(Class<T> cls, Function1<? super CreationExtras, ? extends T> function1) {
        this(C8256OooO0oO.Wja3o2vx62(cls), function1);
        C8255OooO0o0.OooOOO0(cls, "clazz");
        C8255OooO0o0.OooOOO0(function1, "initializer");
    }
}
