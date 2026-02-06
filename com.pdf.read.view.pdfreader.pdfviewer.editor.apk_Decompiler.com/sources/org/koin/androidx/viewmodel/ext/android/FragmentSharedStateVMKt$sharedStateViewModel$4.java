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
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO.C9184HISPj7KHQ7;
import oOOO0O0O.oOOO0oo.C9234HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

final class FragmentSharedStateVMKt$sharedStateViewModel$4 extends Lambda implements Function0<ViewModel> {
    final /* synthetic */ KClass<ViewModel> $clazz;
    final /* synthetic */ Function0<ViewModelStoreOwner> $owner;
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ Function0<Bundle> $state;
    final /* synthetic */ Fragment $this_sharedStateViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentSharedStateVMKt$sharedStateViewModel$4(Fragment fragment, C9249HISPj7KHQ7 hISPj7KHQ7, Function0<Bundle> function0, Function0<? extends ViewModelStoreOwner> function02, KClass<ViewModel> kClass, Function0<? extends C9245HISPj7KHQ7> function03) {
        super(0);
        this.$this_sharedStateViewModel = fragment;
        this.$qualifier = hISPj7KHQ7;
        this.$state = function0;
        this.$owner = function02;
        this.$clazz = kClass;
        this.$parameters = function03;
    }

    @NotNull
    public final ViewModel invoke() {
        Fragment fragment = this.$this_sharedStateViewModel;
        C9249HISPj7KHQ7 hISPj7KHQ7 = this.$qualifier;
        Function0<Bundle> function0 = this.$state;
        Function0<ViewModelStoreOwner> function02 = this.$owner;
        KClass<ViewModel> kClass = this.$clazz;
        Function0<C9245HISPj7KHQ7> function03 = this.$parameters;
        C8255OooO0o0.OooOOO0(fragment, "<this>");
        C8255OooO0o0.OooOOO0(function0, "state");
        C8255OooO0o0.OooOOO0(function02, "owner");
        C8255OooO0o0.OooOOO0(kClass, "clazz");
        ViewModelStore viewModelStore = function02.invoke().getViewModelStore();
        CreationExtras HISPj7KHQ7 = C9184HISPj7KHQ7.HISPj7KHQ7(function0.invoke(), fragment);
        if (HISPj7KHQ7 == null) {
            HISPj7KHQ7 = fragment.getDefaultViewModelCreationExtras();
            C8255OooO0o0.OooOO0o(HISPj7KHQ7, "<get-defaultViewModelCreationExtras>(...)");
        }
        return C9234HISPj7KHQ7.HISPj7KHQ7(kClass, viewModelStore, (String) null, HISPj7KHQ7, hISPj7KHQ7, C6676OooO0o.o00ooo(fragment), function03);
    }
}
