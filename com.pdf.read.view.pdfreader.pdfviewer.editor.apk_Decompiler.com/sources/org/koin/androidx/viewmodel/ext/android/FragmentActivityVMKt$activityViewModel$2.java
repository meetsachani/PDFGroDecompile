package org.koin.androidx.viewmodel.ext.android;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class FragmentActivityVMKt$activityViewModel$2 extends Lambda implements Function0<ViewModel> {
    final /* synthetic */ Function0<CreationExtras> $extrasProducer;
    final /* synthetic */ Function0<ViewModelStoreOwner> $ownerProducer;
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ Fragment $this_activityViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentActivityVMKt$activityViewModel$2(Fragment fragment, C9249HISPj7KHQ7 hISPj7KHQ7, Function0<? extends ViewModelStoreOwner> function0, Function0<? extends CreationExtras> function02, Function0<? extends C9245HISPj7KHQ7> function03) {
        super(0);
        this.$this_activityViewModel = fragment;
        this.$qualifier = hISPj7KHQ7;
        this.$ownerProducer = function0;
        this.$extrasProducer = function02;
        this.$parameters = function03;
    }

    @NotNull
    public final ViewModel invoke() {
        Fragment fragment = this.$this_activityViewModel;
        Function0<ViewModelStoreOwner> function0 = this.$ownerProducer;
        Function0<CreationExtras> function02 = this.$extrasProducer;
        ViewModelStoreOwner invoke = function0.invoke();
        invoke.getViewModelStore();
        if (function02 == null || function02.invoke() == null) {
            ComponentActivity componentActivity = invoke instanceof ComponentActivity ? (ComponentActivity) invoke : null;
            if ((componentActivity != null ? componentActivity.getDefaultViewModelCreationExtras() : null) == null) {
                C8255OooO0o0.OooOO0o(fragment.getDefaultViewModelCreationExtras(), "<get-defaultViewModelCreationExtras>(...)");
            }
        }
        C6676OooO0o.o00ooo(fragment);
        C8255OooO0o0.OoooOoo();
        throw null;
    }
}
