package io.ktor.websocket;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import org.jetbrains.annotations.Nullable;

final class PingPongKt$pinger$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8355OooOO0O $actorJob;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingPongKt$pinger$2(C8355OooOO0O oooOO0O) {
        super(1);
        this.$actorJob = oooOO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        ((OyIbF7L6XB) this.$actorJob).Wja3o2vx62((CancellationException) null);
    }
}
