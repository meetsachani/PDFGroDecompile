package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import org.jetbrains.annotations.Nullable;

final class HttpRequestLifecycleKt$attachToClientEngineJob$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8378Oooo000 $handler;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRequestLifecycleKt$attachToClientEngineJob$1(C8378Oooo000 oooo000) {
        super(1);
        this.$handler = oooo000;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        this.$handler.dispose();
    }
}
