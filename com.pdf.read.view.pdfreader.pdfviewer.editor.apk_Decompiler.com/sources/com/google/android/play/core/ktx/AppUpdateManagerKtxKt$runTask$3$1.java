package com.google.android.play.core.ktx;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

final class AppUpdateManagerKtxKt$runTask$3$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ Function0<Unit> $onCanceled;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AppUpdateManagerKtxKt$runTask$3$1(Function0<Unit> function0) {
        super(1);
        this.$onCanceled = function0;
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$onCanceled.invoke();
    }
}
