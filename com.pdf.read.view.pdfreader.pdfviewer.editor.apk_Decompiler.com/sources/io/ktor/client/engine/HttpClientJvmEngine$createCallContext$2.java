package io.ktor.client.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import org.jetbrains.annotations.Nullable;

final class HttpClientJvmEngine$createCallContext$2 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8378Oooo000 $onParentCancelCleanupHandle;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientJvmEngine$createCallContext$2(C8378Oooo000 oooo000) {
        super(1);
        this.$onParentCancelCleanupHandle = oooo000;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        C8378Oooo000 oooo000 = this.$onParentCancelCleanupHandle;
        if (oooo000 != null) {
            oooo000.dispose();
        }
    }
}
