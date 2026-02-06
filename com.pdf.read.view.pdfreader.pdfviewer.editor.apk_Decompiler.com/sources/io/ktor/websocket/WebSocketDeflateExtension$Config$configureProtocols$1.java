package io.ktor.websocket;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class WebSocketDeflateExtension$Config$configureProtocols$1 extends Lambda implements Function1<List<OooO>, Unit> {
    final /* synthetic */ Function1<List<OooO>, Unit> $block;
    final /* synthetic */ Function1<List<OooO>, Unit> $old;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSocketDeflateExtension$Config$configureProtocols$1(Function1<? super List<OooO>, Unit> function1, Function1<? super List<OooO>, Unit> function12) {
        super(1);
        this.$old = function1;
        this.$block = function12;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((List<OooO>) (List) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull List<OooO> list) {
        C8255OooO0o0.OooOOO0(list, "it");
        this.$old.invoke(list);
        this.$block.invoke(list);
    }
}
