package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O00o0.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

final class DefaultRequestKt$defaultRequest$1 extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    final /* synthetic */ Function1<eyd3OXAZgV, Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultRequestKt$defaultRequest$1(Function1<? super eyd3OXAZgV, Unit> function1) {
        super(1);
        this.$block = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$install");
        this.$block.invoke(eyd3oxazgv);
    }
}
