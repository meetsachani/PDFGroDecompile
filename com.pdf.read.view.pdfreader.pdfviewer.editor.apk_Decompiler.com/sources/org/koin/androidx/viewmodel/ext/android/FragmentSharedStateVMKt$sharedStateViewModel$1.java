package org.koin.androidx.viewmodel.ext.android;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class FragmentSharedStateVMKt$sharedStateViewModel$1 extends Lambda implements Function0<FragmentActivity> {
    final /* synthetic */ Fragment $this_sharedStateViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentSharedStateVMKt$sharedStateViewModel$1(Fragment fragment) {
        super(0);
        this.$this_sharedStateViewModel = fragment;
    }

    @NotNull
    public final FragmentActivity invoke() {
        FragmentActivity requireActivity = this.$this_sharedStateViewModel.requireActivity();
        C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
        return requireActivity;
    }
}
