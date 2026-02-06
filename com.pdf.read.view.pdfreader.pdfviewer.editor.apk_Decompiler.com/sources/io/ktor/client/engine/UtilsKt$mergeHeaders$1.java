package io.ktor.client.engine;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0O0O.C7701OooO0oO;
import oOOO0O0O.oO0O0O.C7702OooO0oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

final class UtilsKt$mergeHeaders$1 extends Lambda implements Function1<C7702OooO0oo, Unit> {
    final /* synthetic */ C9935R7N8DF4OVS $content;
    final /* synthetic */ C7701OooO0oO $requestHeaders;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UtilsKt$mergeHeaders$1(C7701OooO0oO oooO0oO, C9935R7N8DF4OVS r7n8df4ovs) {
        super(1);
        this.$requestHeaders = oooO0oO;
        this.$content = r7n8df4ovs;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C7702OooO0oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(@NotNull C7702OooO0oo oooO0oo) {
        C8255OooO0o0.OooOOO0(oooO0oo, "$this$buildHeaders");
        oooO0oo.BsUTWEAMAI(this.$requestHeaders);
        oooO0oo.BsUTWEAMAI(this.$content.eyd3OXAZgV());
    }
}
