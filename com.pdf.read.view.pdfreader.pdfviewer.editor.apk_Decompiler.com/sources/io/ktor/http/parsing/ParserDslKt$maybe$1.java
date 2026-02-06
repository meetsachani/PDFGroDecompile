package io.ktor.http.parsing;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.ooOOOoOo.C9956BsUTWEAMAI;
import oOOO0O0O.ooOOOoOo.C9957DxDJysLV5r;
import oOOO0O0O.ooOOOoOo.C9967eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

final class ParserDslKt$maybe$1 extends Lambda implements Function0<C9967eyd3OXAZgV> {
    final /* synthetic */ Function1<C9957DxDJysLV5r, Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ParserDslKt$maybe$1(Function1<? super C9957DxDJysLV5r, Unit> function1) {
        super(0);
        this.$block = function1;
    }

    @NotNull
    public final C9967eyd3OXAZgV invoke() {
        C9957DxDJysLV5r dxDJysLV5r = new C9957DxDJysLV5r();
        this.$block.invoke(dxDJysLV5r);
        C9967eyd3OXAZgV HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "grammar");
        return new C9956BsUTWEAMAI(HISPj7KHQ7);
    }
}
