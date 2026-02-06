package io.ktor.websocket;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class WebSocketDeflateExtension$Config$compressIf$1 extends Lambda implements Function1<OooO0O0, Boolean> {
    final /* synthetic */ Function1<OooO0O0, Boolean> $block;
    final /* synthetic */ Function1<OooO0O0, Boolean> $old;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSocketDeflateExtension$Config$compressIf$1(Function1<? super OooO0O0, Boolean> function1, Function1<? super OooO0O0, Boolean> function12) {
        super(1);
        this.$block = function1;
        this.$old = function12;
    }

    @NotNull
    public final Boolean invoke(@NotNull OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "it");
        return Boolean.valueOf(this.$block.invoke(oooO0O0).booleanValue() && this.$old.invoke(oooO0O0).booleanValue());
    }
}
