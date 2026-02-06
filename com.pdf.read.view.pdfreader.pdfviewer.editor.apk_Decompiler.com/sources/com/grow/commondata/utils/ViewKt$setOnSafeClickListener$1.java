package com.grow.commondata.utils;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class ViewKt$setOnSafeClickListener$1 extends Lambda implements Function1<View, Unit> {
    final /* synthetic */ Function1<View, Unit> $onSafeClick;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ViewKt$setOnSafeClickListener$1(Function1<? super View, Unit> function1) {
        super(1);
        this.$onSafeClick = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((View) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        this.$onSafeClick.invoke(view);
    }
}
