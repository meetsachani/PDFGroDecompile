package org.koin.androidx.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import oOOO0O0O.oOOO0oo.C9234HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.HISPj7KHQ7;

final class GetViewModelKt$lazyResolveViewModel$1 extends Lambda implements Function0<ViewModel> {
    final /* synthetic */ Function0<CreationExtras> $extras;
    final /* synthetic */ String $key;
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ HISPj7KHQ7 $scope;
    final /* synthetic */ Function0<ViewModelStore> $viewModelStore;
    final /* synthetic */ KClass<ViewModel> $vmClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GetViewModelKt$lazyResolveViewModel$1(KClass<ViewModel> kClass, Function0<? extends ViewModelStore> function0, String str, Function0<? extends CreationExtras> function02, C9249HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, Function0<? extends C9245HISPj7KHQ7> function03) {
        super(0);
        this.$vmClass = kClass;
        this.$viewModelStore = function0;
        this.$key = str;
        this.$extras = function02;
        this.$qualifier = hISPj7KHQ7;
        this.$scope = hISPj7KHQ72;
        this.$parameters = function03;
    }

    @NotNull
    public final ViewModel invoke() {
        return C9234HISPj7KHQ7.HISPj7KHQ7(this.$vmClass, this.$viewModelStore.invoke(), this.$key, this.$extras.invoke(), this.$qualifier, this.$scope, this.$parameters);
    }
}
