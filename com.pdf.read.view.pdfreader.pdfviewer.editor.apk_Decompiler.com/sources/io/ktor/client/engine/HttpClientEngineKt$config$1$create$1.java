package io.ktor.client.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class HttpClientEngineKt$config$1$create$1 extends Lambda implements Function1<DxDJysLV5r, Unit> {
    final /* synthetic */ Function1<DxDJysLV5r, Unit> $block;
    final /* synthetic */ Function1<DxDJysLV5r, Unit> $nested;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpClientEngineKt$config$1$create$1(Function1<DxDJysLV5r, Unit> function1, Function1<DxDJysLV5r, Unit> function12) {
        super(1);
        this.$nested = function1;
        this.$block = function12;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DxDJysLV5r) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$this$create");
        this.$nested.invoke(dxDJysLV5r);
        this.$block.invoke(dxDJysLV5r);
    }
}
