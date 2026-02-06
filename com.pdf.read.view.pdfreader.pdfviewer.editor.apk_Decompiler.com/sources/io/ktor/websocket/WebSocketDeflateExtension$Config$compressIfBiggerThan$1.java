package io.ktor.websocket;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OO0O.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class WebSocketDeflateExtension$Config$compressIfBiggerThan$1 extends Lambda implements Function1<OooO0O0, Boolean> {
    final /* synthetic */ int $bytes;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSocketDeflateExtension$Config$compressIfBiggerThan$1(int i) {
        super(1);
        this.$bytes = i;
    }

    @NotNull
    public final Boolean invoke(@NotNull OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "frame");
        return Boolean.valueOf(oooO0O0.HISPj7KHQ7().length > this.$bytes);
    }
}
