package org.koin.androidx.viewmodel.ext.android;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO.C9184HISPj7KHQ7;
import oOOO0O0O.oOOOO0Oo.C9245HISPj7KHQ7;
import oOOO0O0O.oOOOO0o0.C9249HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;

public final class ActivityStateVMKt$stateViewModel$1 extends Lambda implements Function0<ViewModel> {
    final /* synthetic */ Function0<C9245HISPj7KHQ7> $parameters;
    final /* synthetic */ C9249HISPj7KHQ7 $qualifier;
    final /* synthetic */ Function0<Bundle> $state;
    final /* synthetic */ ComponentActivity $this_stateViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ActivityStateVMKt$stateViewModel$1(ComponentActivity componentActivity, C9249HISPj7KHQ7 hISPj7KHQ7, Function0<Bundle> function0, Function0<? extends C9245HISPj7KHQ7> function02) {
        super(0);
        this.$this_stateViewModel = componentActivity;
        this.$qualifier = hISPj7KHQ7;
        this.$state = function0;
        this.$parameters = function02;
    }

    @NotNull
    public final ViewModel invoke() {
        ComponentActivity componentActivity = this.$this_stateViewModel;
        Function0<Bundle> function0 = this.$state;
        componentActivity.getViewModelStore();
        if (C9184HISPj7KHQ7.HISPj7KHQ7(function0.invoke(), componentActivity) == null) {
            C8255OooO0o0.OooOO0o(componentActivity.getDefaultViewModelCreationExtras(), "<get-defaultViewModelCreationExtras>(...)");
        }
        C6676OooO0o.o00ooo(componentActivity);
        C8255OooO0o0.OoooOoo();
        throw null;
    }
}
