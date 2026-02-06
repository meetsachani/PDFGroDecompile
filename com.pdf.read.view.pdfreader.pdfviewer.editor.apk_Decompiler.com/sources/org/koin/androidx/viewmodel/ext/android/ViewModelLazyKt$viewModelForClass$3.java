package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KClass;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oOOO.C9184HISPj7KHQ7;
import oOOO0O0O.oOOO0oo.C9234HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class ViewModelLazyKt$viewModelForClass$3 extends Lambda implements Function0<ViewModel> {
    final /* synthetic */ KClass<ViewModel> $clazz;
    final /* synthetic */ String $key;
    final /* synthetic */ Function0<ViewModelStoreOwner> $owner;
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ Function0<Bundle> $state;
    final /* synthetic */ Fragment $this_viewModelForClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewModelLazyKt$viewModelForClass$3(Function0<? extends ViewModelStoreOwner> function0, Function0<Bundle> function02, Fragment fragment, KClass<ViewModel> kClass, String str, C9249HISPj7KHQ7 hISPj7KHQ7, Function0<? extends C9245HISPj7KHQ7> function03) {
        super(0);
        this.$owner = function0;
        this.$state = function02;
        this.$this_viewModelForClass = fragment;
        this.$clazz = kClass;
        this.$key = str;
        this.$qualifier = hISPj7KHQ7;
        this.$parameters = function03;
    }

    @NotNull
    public final ViewModel invoke() {
        CreationExtras creationExtras;
        Bundle invoke;
        ViewModelStoreOwner invoke2 = this.$owner.invoke();
        ViewModelStore viewModelStore = invoke2.getViewModelStore();
        Function0<Bundle> function0 = this.$state;
        if (function0 == null || (invoke = function0.invoke()) == null || (creationExtras = C9184HISPj7KHQ7.HISPj7KHQ7(invoke, invoke2)) == null) {
            creationExtras = CreationExtras.Empty.INSTANCE;
        }
        return C9234HISPj7KHQ7.HISPj7KHQ7(this.$clazz, viewModelStore, this.$key, creationExtras, this.$qualifier, C6676OooO0o.o00ooo(this.$this_viewModelForClass), this.$parameters);
    }
}
