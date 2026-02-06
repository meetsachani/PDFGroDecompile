package io.ktor.client.plugins.websocket;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import org.jetbrains.annotations.Nullable;

public final class BuildersKt$webSocketSession$2$1$1 extends Lambda implements Function1<Throwable, Unit> {
    final /* synthetic */ C8345OooO $sessionCompleted;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BuildersKt$webSocketSession$2$1$1(C8345OooO oooO) {
        super(1);
        this.$sessionCompleted = oooO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@Nullable Throwable th) {
        if (th != null) {
            ((C8354OooOO0) this.$sessionCompleted).Ooooooo(th);
            return;
        }
        ((C8354OooOO0) this.$sessionCompleted).OoooOOO(Unit.INSTANCE);
    }
}
