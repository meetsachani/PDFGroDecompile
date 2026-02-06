package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import org.jetbrains.annotations.Nullable;

public final class DefaultTransformKt$defaultTransformers$2$result$channel$2$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8355OooOO0O $responseJobHolder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultTransformKt$defaultTransformers$2$result$channel$2$1(C8355OooOO0O oooOO0O) {
        super(1);
        this.$responseJobHolder = oooOO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        ((C8397Ooooo00) this.$responseJobHolder).Ooooooo();
    }
}
