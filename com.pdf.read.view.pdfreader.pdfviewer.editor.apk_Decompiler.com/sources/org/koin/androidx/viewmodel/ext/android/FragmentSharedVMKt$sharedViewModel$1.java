package org.koin.androidx.viewmodel.ext.android;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class FragmentSharedVMKt$sharedViewModel$1 extends Lambda implements Function0<FragmentActivity> {
    final /* synthetic */ Fragment $this_sharedViewModel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FragmentSharedVMKt$sharedViewModel$1(Fragment fragment) {
        super(0);
        this.$this_sharedViewModel = fragment;
    }

    @NotNull
    public final FragmentActivity invoke() {
        FragmentActivity requireActivity = this.$this_sharedViewModel.requireActivity();
        C8255OooO0o0.OooOO0o(requireActivity, "requireActivity(...)");
        return requireActivity;
    }
}
