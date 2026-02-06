package io.ktor.utils.io;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0oo0.C7736Wja3o2vx62;
import org.jetbrains.annotations.Nullable;

final class CoroutinesKt$launchChannel$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C7736Wja3o2vx62 $channel;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoroutinesKt$launchChannel$1(C7736Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.$channel = wja3o2vx62;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$channel.BsUTWEAMAI(th);
    }
}
