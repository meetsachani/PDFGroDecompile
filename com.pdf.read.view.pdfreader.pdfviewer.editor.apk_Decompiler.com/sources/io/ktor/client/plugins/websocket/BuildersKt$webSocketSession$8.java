package io.ktor.client.plugins.websocket;

import io.ktor.client.request.Wja3o2vx62;
import io.ktor.http.cWbN6pumKk;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class BuildersKt$webSocketSession$8 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $block;
    final /* synthetic */ String $urlString;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BuildersKt$webSocketSession$8(String str, Function1<? super Wja3o2vx62, Unit> function1) {
        super(1);
        this.$urlString = str;
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$webSocketSession");
        cWbN6pumKk.eyd3OXAZgV(wja3o2vx62.OyIbF7L6XB(), this.$urlString);
        this.$block.invoke(wja3o2vx62);
    }
}
