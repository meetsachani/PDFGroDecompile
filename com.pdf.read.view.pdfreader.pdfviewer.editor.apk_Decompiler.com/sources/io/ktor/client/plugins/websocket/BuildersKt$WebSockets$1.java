package io.ktor.client.plugins.websocket;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class BuildersKt$WebSockets$1 extends Lambda implements Function1<BsUTWEAMAI, Unit> {
    final /* synthetic */ Function1<BsUTWEAMAI, Unit> $config;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BuildersKt$WebSockets$1(Function1<? super BsUTWEAMAI, Unit> function1) {
        super(1);
        this.$config = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$install");
        this.$config.invoke(bsUTWEAMAI);
    }
}
