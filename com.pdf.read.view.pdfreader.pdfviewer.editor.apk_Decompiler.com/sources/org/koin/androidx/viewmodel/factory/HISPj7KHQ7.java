package org.koin.androidx.viewmodel.factory;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KClass;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 implements ViewModelProvider.Factory {
    @NotNull
    private final KClass<? extends ViewModel> kClass;
    @Nullable
    private final Function0<C9245HISPj7KHQ7> params;
    @Nullable
    private final C9249HISPj7KHQ7 qualifier;
    @NotNull
    private final org.koin.core.scope.HISPj7KHQ7 scope;

    public HISPj7KHQ7(KClass kClass2, org.koin.core.scope.HISPj7KHQ7 hISPj7KHQ7, C9249HISPj7KHQ7 hISPj7KHQ72, Function0 function0) {
        C8255OooO0o0.OooOOO0(kClass2, "kClass");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "scope");
        this.kClass = kClass2;
        this.scope = hISPj7KHQ7;
        this.qualifier = hISPj7KHQ72;
        this.params = function0;
    }

    public final ViewModel create(Class cls, CreationExtras creationExtras) {
        C8255OooO0o0.OooOOO0(cls, "modelClass");
        C8255OooO0o0.OooOOO0(creationExtras, "extras");
        org.koin.androidx.viewmodel.parameter.HISPj7KHQ7 hISPj7KHQ7 = new org.koin.androidx.viewmodel.parameter.HISPj7KHQ7(this.params, creationExtras);
        return (ViewModel) this.scope.DxDJysLV5r(new KoinViewModelFactory$create$1(hISPj7KHQ7), this.kClass, this.qualifier);
    }
}
