package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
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

final class ViewModelLazyKt$viewModelForClass$1 extends Lambda implements Function0<ViewModel> {
    final /* synthetic */ KClass<ViewModel> $clazz;
    final /* synthetic */ String $key;
    final /* synthetic */ ViewModelStoreOwner $owner;
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ Function0<Bundle> $state;
    final /* synthetic */ ComponentActivity $this_viewModelForClass;
    final /* synthetic */ ViewModelStore $viewModelStore;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewModelLazyKt$viewModelForClass$1(Function0<Bundle> function0, ViewModelStoreOwner viewModelStoreOwner, ComponentActivity componentActivity, KClass<ViewModel> kClass, ViewModelStore viewModelStore, String str, C9249HISPj7KHQ7 hISPj7KHQ7, Function0<? extends C9245HISPj7KHQ7> function02) {
        super(0);
        this.$state = function0;
        this.$owner = viewModelStoreOwner;
        this.$this_viewModelForClass = componentActivity;
        this.$clazz = kClass;
        this.$viewModelStore = viewModelStore;
        this.$key = str;
        this.$qualifier = hISPj7KHQ7;
        this.$parameters = function02;
    }

    @NotNull
    public final ViewModel invoke() {
        CreationExtras creationExtras;
        Bundle invoke;
        Function0<Bundle> function0 = this.$state;
        if (function0 == null || (invoke = function0.invoke()) == null || (creationExtras = C9184HISPj7KHQ7.HISPj7KHQ7(invoke, this.$owner)) == null) {
            creationExtras = CreationExtras.Empty.INSTANCE;
        }
        return C9234HISPj7KHQ7.HISPj7KHQ7(this.$clazz, this.$viewModelStore, this.$key, creationExtras, this.$qualifier, C6676OooO0o.o00ooo(this.$this_viewModelForClass), this.$parameters);
    }
}
