package com.grow.commondata.utils;

import android.content.Intent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class ActivityKt$launchActivity$1 extends Lambda implements Function1<Intent, Unit> {
    public static final ActivityKt$launchActivity$1 INSTANCE = new ActivityKt$launchActivity$1();

    public ActivityKt$launchActivity$1() {
        super(1);
    }

    public final void invoke(@NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(intent, "$this$null");
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Intent) obj);
        return Unit.INSTANCE;
    }
}
