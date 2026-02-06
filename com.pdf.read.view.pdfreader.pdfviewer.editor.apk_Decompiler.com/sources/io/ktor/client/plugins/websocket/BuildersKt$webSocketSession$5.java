package io.ktor.client.plugins.websocket;

import io.ktor.client.request.Wja3o2vx62;
import io.ktor.client.request.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class BuildersKt$webSocketSession$5 extends Lambda implements Function1<Wja3o2vx62, Unit> {
    final /* synthetic */ Function1<Wja3o2vx62, Unit> $block;
    final /* synthetic */ String $host;
    final /* synthetic */ OooOOO0 $method;
    final /* synthetic */ String $path;
    final /* synthetic */ Integer $port;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BuildersKt$webSocketSession$5(OooOOO0 oooOOO0, String str, Integer num, String str2, Function1<? super Wja3o2vx62, Unit> function1) {
        super(1);
        this.$method = oooOOO0;
        this.$host = str;
        this.$port = num;
        this.$path = str2;
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Wja3o2vx62) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "$this$webSocketSession");
        wja3o2vx62.OooO0o0(this.$method);
        eyd3OXAZgV.eyd3OXAZgV(wja3o2vx62, this.$host, this.$port, this.$path);
        this.$block.invoke(wja3o2vx62);
    }
}
