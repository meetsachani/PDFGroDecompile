package io.ktor.client.plugins;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.jetbrains.annotations.Nullable;

public final class HttpTimeout$Plugin$install$1$1$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8395OoooOoO $killer;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpTimeout$Plugin$install$1$1$1(C8395OoooOoO ooooOoO) {
        super(1);
        this.$killer = ooooOoO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$killer.Wja3o2vx62((CancellationException) null);
    }
}
