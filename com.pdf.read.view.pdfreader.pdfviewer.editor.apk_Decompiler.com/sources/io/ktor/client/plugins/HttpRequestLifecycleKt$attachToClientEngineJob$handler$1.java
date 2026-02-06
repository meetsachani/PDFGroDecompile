package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.oO0O00o0.C7683OooOO0o;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import org.jetbrains.annotations.Nullable;

final class HttpRequestLifecycleKt$attachToClientEngineJob$handler$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8355OooOO0O $requestJob;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycleKt$attachToClientEngineJob$handler$1(C8355OooOO0O oooOO0O) {
        super(1);
        this.$requestJob = oooOO0O;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th != null) {
            HISPj7KHQ7 HISPj7KHQ7 = C7683OooOO0o.LOGGER;
            HISPj7KHQ7.trace("Cancelling request because engine Job failed with error: " + th);
            ((OyIbF7L6XB) this.$requestJob).Wja3o2vx62(eyd3OXAZgV.HISPj7KHQ7("Engine failed", th));
            return;
        }
        C7683OooOO0o.LOGGER.trace("Cancelling request because engine Job completed");
        ((C8397Ooooo00) this.$requestJob).Ooooooo();
    }
}
