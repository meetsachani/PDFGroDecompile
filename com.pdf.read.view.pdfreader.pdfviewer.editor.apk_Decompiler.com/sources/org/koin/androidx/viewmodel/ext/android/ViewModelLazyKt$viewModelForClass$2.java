package org.koin.androidx.viewmodel.ext.android;

import androidx.fragment.app.Fragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

final class ViewModelLazyKt$viewModelForClass$2 extends Lambda implements Function0<Fragment> {
    final /* synthetic */ Fragment $this_viewModelForClass;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewModelLazyKt$viewModelForClass$2(Fragment fragment) {
        super(0);
        this.$this_viewModelForClass = fragment;
    }

    @NotNull
    public final Fragment invoke() {
        return this.$this_viewModelForClass;
    }
}
